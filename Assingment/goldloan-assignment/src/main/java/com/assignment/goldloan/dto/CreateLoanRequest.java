package com.assignment.goldloan.dto;

import lombok.*;
import jakarta.validation.constraints.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateLoanRequest {
    @NotNull
    private CustomerDto customer;

    @NotEmpty
    private List<GoldItemDto> goldItems;

    @NotNull
    @Min(1000)
    @Max(10000000)
    private Double loanAmountRequested;

    private String branch;
}
