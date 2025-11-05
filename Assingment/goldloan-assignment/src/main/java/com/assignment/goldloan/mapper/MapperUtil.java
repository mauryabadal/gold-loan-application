package com.assignment.goldloan.mapper;

import com.assignment.goldloan.dto.*;
import com.assignment.goldloan.model.*;

import java.util.stream.Collectors;

public class MapperUtil {
    public static Customer toEntity(CustomerDto dto) {
        if (dto == null) return null;
        return Customer.builder()
                .id(dto.getId())
                .name(dto.getName())
                .mobile(dto.getMobile())
                .email(dto.getEmail())
                .address(dto.getAddress())
                .build();
    }

    public static CustomerDto toDto(Customer e) {
        if (e == null) return null;
        return CustomerDto.builder()
                .id(e.getId())
                .name(e.getName())
                .mobile(e.getMobile())
                .email(e.getEmail())
                .address(e.getAddress())
                .build();
    }

    public static GoldItem toEntity(GoldItemDto d) {
        if (d==null) return null;
        return GoldItem.builder()
                .id(d.getId())
                .description(d.getDescription())
                .weightInGrams(d.getWeightInGrams())
                .purity(d.getPurity())
                .estimatedValue(d.getEstimatedValue())
                .build();
    }

    public static GoldItemDto toDto(GoldItem e) {
        if (e==null) return null;
        return GoldItemDto.builder()
                .id(e.getId())
                .description(e.getDescription())
                .weightInGrams(e.getWeightInGrams())
                .purity(e.getPurity())
                .estimatedValue(e.getEstimatedValue())
                .build();
    }

    public static LoanApplicationDto toDto(LoanApplication e) {
        if (e==null) return null;
        return LoanApplicationDto.builder()
                .id(e.getId())
                .customer(toDto(e.getCustomer()))
                .goldItems(e.getGoldItems().stream().map(MapperUtil::toDto).collect(Collectors.toList()))
                .loanAmountRequested(e.getLoanAmountRequested())
                .loanAmountApproved(e.getLoanAmountApproved())
                .branch(e.getBranch())
                .stage(e.getStage())
                .appliedAt(e.getAppliedAt())
                .processedBy(e.getProcessedBy())
                .processedAt(e.getProcessedAt())
                .build();
    }
}
