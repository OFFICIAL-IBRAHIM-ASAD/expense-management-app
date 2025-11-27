package com.expensemanager.app.repository;

import com.expensemanager.app.model.TransactionTags;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface TransactionTagsRepository extends JpaRepository<TransactionTags, Long>, JpaSpecificationExecutor<TransactionTags> {

}