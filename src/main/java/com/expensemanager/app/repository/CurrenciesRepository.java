package com.expensemanager.app.repository;

import com.expensemanager.app.model.Currencies;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CurrenciesRepository extends JpaRepository<Currencies, String>, JpaSpecificationExecutor<Currencies> {

}