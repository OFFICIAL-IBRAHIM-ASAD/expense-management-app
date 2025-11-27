package com.expensemanager.app.repository;

import com.expensemanager.app.model.NotificationPreferences;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface NotificationPreferencesRepository extends JpaRepository<NotificationPreferences, Long>, JpaSpecificationExecutor<NotificationPreferences> {

}