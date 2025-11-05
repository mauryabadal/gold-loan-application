package com.assignment.goldloan.repository;

import com.assignment.goldloan.model.GoldItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GoldItemRepository extends JpaRepository<GoldItem, Long> {
}
