package com.expensemanager.app.controller;

import com.expensemanager.app.dto.NotificationPreferencesDTO;
import com.expensemanager.app.service.NotificationPreferencesService;
import com.expensemanager.app.vo.NotificationPreferencesQueryVO;
import com.expensemanager.app.vo.NotificationPreferencesUpdateVO;
import com.expensemanager.app.vo.NotificationPreferencesVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/notificationPreferences")
public class NotificationPreferencesController {

    @Autowired
    private NotificationPreferencesService notificationPreferencesService;

    @PostMapping
    public String save(@Valid @RequestBody NotificationPreferencesVO vO) {
        return notificationPreferencesService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        notificationPreferencesService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody NotificationPreferencesUpdateVO vO) {
        notificationPreferencesService.update(id, vO);
    }

    @GetMapping("/{id}")
    public NotificationPreferencesDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return notificationPreferencesService.getById(id);
    }

    @GetMapping
    public Page<NotificationPreferencesDTO> query(@Valid NotificationPreferencesQueryVO vO) {
        return notificationPreferencesService.query(vO);
    }
}
