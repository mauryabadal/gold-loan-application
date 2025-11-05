package com.assignment.goldloan.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GoldItemDto {
    private Long id;
    private String description;
    private Double weightInGrams;
    private Double purity;
    private Double estimatedValue;
}
