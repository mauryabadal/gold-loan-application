package com.assignment.goldloan.dto;

import com.assignment.goldloan.model.LoanStage;
import lombok.*;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplicationDto {
    private Long id;
    private CustomerDto customer;
    private List<GoldItemDto> goldItems;
    private Double loanAmountRequested;
    private Double loanAmountApproved;
    private String branch;
    private LoanStage stage;
    private Instant appliedAt;
    private String processedBy;
    private Instant processedAt;
}
