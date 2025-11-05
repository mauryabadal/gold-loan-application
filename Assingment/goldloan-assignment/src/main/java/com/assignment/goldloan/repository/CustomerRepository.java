package com.assignment.goldloan.repository;

import com.assignment.goldloan.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
