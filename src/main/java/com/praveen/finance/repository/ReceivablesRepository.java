package com.praveen.finance.repository;

import com.praveen.finance.model.Receivables;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReceivablesRepository extends JpaRepository<Receivables, Integer> {
}
