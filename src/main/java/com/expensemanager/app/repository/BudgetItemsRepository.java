package com.expensemanager.app.repository;

import com.expensemanager.app.model.BudgetItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface BudgetItemsRepository extends JpaRepository<BudgetItems, Long>, JpaSpecificationExecutor<BudgetItems> {

}