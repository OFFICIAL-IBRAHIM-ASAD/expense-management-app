package com.expensemanager.app.repository;

import com.expensemanager.app.model.RecurringRules;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RecurringRulesRepository extends JpaRepository<RecurringRules, Long>, JpaSpecificationExecutor<RecurringRules> {

}