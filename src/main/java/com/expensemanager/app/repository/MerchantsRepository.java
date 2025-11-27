package com.expensemanager.app.repository;

import com.expensemanager.app.model.Merchants;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MerchantsRepository extends JpaRepository<Merchants, Long>, JpaSpecificationExecutor<Merchants> {

}