package com.expensemanager.app.controller;

import com.expensemanager.app.dto.BudgetsDTO;
import com.expensemanager.app.service.BudgetsService;
import com.expensemanager.app.vo.BudgetsQueryVO;
import com.expensemanager.app.vo.BudgetsUpdateVO;
import com.expensemanager.app.vo.BudgetsVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/budgets")
public class BudgetsController {

    @Autowired
    private BudgetsService budgetsService;

    @PostMapping
    public String save(@Valid @RequestBody BudgetsVO vO) {
        return budgetsService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        budgetsService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody BudgetsUpdateVO vO) {
        budgetsService.update(id, vO);
    }

    @GetMapping("/{id}")
    public BudgetsDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return budgetsService.getById(id);
    }

    @GetMapping
    public Page<BudgetsDTO> query(@Valid BudgetsQueryVO vO) {
        return budgetsService.query(vO);
    }
}
