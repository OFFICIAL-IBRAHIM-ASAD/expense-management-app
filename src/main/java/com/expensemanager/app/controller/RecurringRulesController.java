package com.expensemanager.app.controller;

import com.expensemanager.app.dto.RecurringRulesDTO;
import com.expensemanager.app.service.RecurringRulesService;
import com.expensemanager.app.vo.RecurringRulesQueryVO;
import com.expensemanager.app.vo.RecurringRulesUpdateVO;
import com.expensemanager.app.vo.RecurringRulesVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/recurringRules")
public class RecurringRulesController {

    @Autowired
    private RecurringRulesService recurringRulesService;

    @PostMapping
    public String save(@Valid @RequestBody RecurringRulesVO vO) {
        return recurringRulesService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        recurringRulesService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody RecurringRulesUpdateVO vO) {
        recurringRulesService.update(id, vO);
    }

    @GetMapping("/{id}")
    public RecurringRulesDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return recurringRulesService.getById(id);
    }

    @GetMapping
    public Page<RecurringRulesDTO> query(@Valid RecurringRulesQueryVO vO) {
        return recurringRulesService.query(vO);
    }
}
