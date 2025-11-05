package com.assignment.goldloan.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, cascade = {})
    private Customer customer;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(name = "application_gold",
        joinColumns = @JoinColumn(name = "application_id"),
        inverseJoinColumns = @JoinColumn(name = "gold_id"))
    private List<GoldItem> goldItems = new ArrayList<>();

    private Double loanAmountRequested;
    private Double loanAmountApproved;
    private String branch;

    @Enumerated(EnumType.STRING)
    private LoanStage stage = LoanStage.APPLIED;

    private Instant appliedAt = Instant.now();

    private String processedBy;
    private Instant processedAt;
}
