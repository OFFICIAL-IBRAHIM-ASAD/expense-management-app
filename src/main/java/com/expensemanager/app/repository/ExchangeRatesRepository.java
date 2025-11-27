package com.expensemanager.app.repository;

import com.expensemanager.app.model.ExchangeRates;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ExchangeRatesRepository extends JpaRepository<ExchangeRates, Long>, JpaSpecificationExecutor<ExchangeRates> {

}