package com.assignment.goldloan.controller;

import com.assignment.goldloan.dto.*;
import com.assignment.goldloan.model.LoanStage;
import com.assignment.goldloan.service.LoanService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/loans")
@Validated
public class LoanController {
    private final LoanService service;

    public LoanController(LoanService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<LoanApplicationDto> create(@Valid @RequestBody CreateLoanRequest req) {
        return new ResponseEntity<>(service.createLoan(req), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<LoanApplicationDto>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanApplicationDto> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(service.getApplication(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LoanApplicationDto> update(@PathVariable Long id, @Valid @RequestBody CreateLoanRequest req) {
        return ResponseEntity.ok(service.updateApplication(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteApplication(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/stage")
    public ResponseEntity<LoanApplicationDto> changeStage(@PathVariable Long id,
                                                          @RequestParam LoanStage stage,
                                                          @RequestParam(required = false) Double approvedAmount,
                                                          @RequestParam(required = false) String processedBy) {
        return ResponseEntity.ok(service.advanceStage(id, stage, processedBy, approvedAmount));
    }

    @GetMapping("/metrics")
    public ResponseEntity<Map<String,Object>> metrics() {
        Map<String,Object> m = new HashMap<>();
        m.put("totalApplications", service.totalApplications());
        m.put("pendingVerifications", service.countByStage(LoanStage.APPLIED));
        m.put("pendingApprovals", service.countByStage(LoanStage.VERIFIED));
        return ResponseEntity.ok(m);
    }
}
