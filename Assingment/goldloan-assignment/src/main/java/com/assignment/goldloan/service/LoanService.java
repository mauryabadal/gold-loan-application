package com.assignment.goldloan.service;

import com.assignment.goldloan.dto.*;
import com.assignment.goldloan.mapper.MapperUtil;
import com.assignment.goldloan.model.*;
import com.assignment.goldloan.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LoanService {
    private final LoanApplicationRepository loanRepo;
    private final CustomerRepository customerRepo;
    private final GoldItemRepository goldRepo;

    public LoanService(LoanApplicationRepository loanRepo, CustomerRepository customerRepo, GoldItemRepository goldRepo) {
        this.loanRepo = loanRepo;
        this.customerRepo = customerRepo;
        this.goldRepo = goldRepo;
    }

    @Transactional
    public LoanApplicationDto createLoan(CreateLoanRequest req) {
        double collateral = req.getGoldItems().stream()
                .mapToDouble(g -> g.getEstimatedValue()!=null ? g.getEstimatedValue() : (g.getWeightInGrams()*50))
                .sum();
        double maxLoan = collateral * 0.75;
        if (req.getLoanAmountRequested() > maxLoan) {
            throw new IllegalArgumentException("Requested amount exceeds 75% of collateral value. Max allowed: " + maxLoan);
        }

        Customer customer = MapperUtil.toEntity(req.getCustomer());
        customer = customerRepo.save(customer);

        List<GoldItem> items = req.getGoldItems().stream().map(MapperUtil::toEntity).collect(Collectors.toList());
        items = goldRepo.saveAll(items);

        LoanApplication app = LoanApplication.builder()
                .customer(customer)
                .goldItems(items)
                .loanAmountRequested(req.getLoanAmountRequested())
                .branch(req.getBranch())
                .stage(LoanStage.APPLIED)
                .appliedAt(Instant.now())
                .build();

        app = loanRepo.save(app);
        return MapperUtil.toDto(app);
    }

    public LoanApplicationDto getApplication(Long id) {
        LoanApplication a = loanRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("LoanApplication not found: " + id));
        return MapperUtil.toDto(a);
    }

    public List<LoanApplicationDto> listAll() {
        return loanRepo.findAll().stream().map(MapperUtil::toDto).collect(Collectors.toList());
    }

    @Transactional
    public LoanApplicationDto updateApplication(Long id, CreateLoanRequest req) {
        LoanApplication existing = loanRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("LoanApplication not found: " + id));
        if (existing.getStage() != LoanStage.APPLIED) {
            throw new IllegalStateException("Only applications in APPLIED stage can be updated.");
        }
        Customer customer = existing.getCustomer();
        customer.setName(req.getCustomer().getName());
        customer.setEmail(req.getCustomer().getEmail());
        customer.setMobile(req.getCustomer().getMobile());
        customer.setAddress(req.getCustomer().getAddress());
        customerRepo.save(customer);

        goldRepo.deleteAll(existing.getGoldItems());
        List<GoldItem> items = req.getGoldItems().stream().map(MapperUtil::toEntity).collect(Collectors.toList());
        items = goldRepo.saveAll(items);
        existing.setGoldItems(items);
        existing.setLoanAmountRequested(req.getLoanAmountRequested());
        existing.setBranch(req.getBranch());
        existing = loanRepo.save(existing);
        return MapperUtil.toDto(existing);
    }

    public void deleteApplication(Long id) {
        LoanApplication existing = loanRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("LoanApplication not found: " + id));
        if (existing.getStage() == LoanStage.APPROVED) {
            throw new IllegalStateException("Cannot delete approved application");
        }
        loanRepo.delete(existing);
    }

    @Transactional
    public LoanApplicationDto advanceStage(Long id, LoanStage newStage, String processedBy, Double approvedAmount) {
        LoanApplication app = loanRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("LoanApplication not found: " + id));
        if (app.getStage() == LoanStage.APPLIED && newStage == LoanStage.VERIFIED) {
            app.setStage(LoanStage.VERIFIED);
        } else if (app.getStage() == LoanStage.VERIFIED && (newStage == LoanStage.APPROVED || newStage == LoanStage.REJECTED)) {
            app.setStage(newStage);
            if (newStage == LoanStage.APPROVED) {
                app.setLoanAmountApproved(approvedAmount != null ? approvedAmount : app.getLoanAmountRequested());
            }
        } else {
            throw new IllegalStateException("Invalid stage transition from " + app.getStage() + " to " + newStage);
        }
        app.setProcessedBy(processedBy);
        app.setProcessedAt(Instant.now());
        app = loanRepo.save(app);
        return MapperUtil.toDto(app);
    }

    public long countByStage(LoanStage stage) {
        return loanRepo.countByStage(stage);
    }

    public long totalApplications() {
        return loanRepo.count();
    }
}
