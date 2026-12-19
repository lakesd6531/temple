package com.temple.repository;

import com.temple.model.entity.Receipt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReceiptRepository extends JpaRepository<Receipt, Integer> {

    List<Receipt> findAllByOrderByDateDescOidDesc();

    long deleteByDateBetween(LocalDate startDate, LocalDate endDate);
}
