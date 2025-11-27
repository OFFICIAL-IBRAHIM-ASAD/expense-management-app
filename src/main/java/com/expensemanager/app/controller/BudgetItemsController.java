package com.expensemanager.app.controller;

import com.expensemanager.app.dto.BudgetItemsDTO;
import com.expensemanager.app.service.BudgetItemsService;
import com.expensemanager.app.vo.BudgetItemsQueryVO;
import com.expensemanager.app.vo.BudgetItemsUpdateVO;
import com.expensemanager.app.vo.BudgetItemsVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/budgetItems")
public class BudgetItemsController {

    @Autowired
    private BudgetItemsService budgetItemsService;

    @PostMapping
    public String save(@Valid @RequestBody BudgetItemsVO vO) {
        return budgetItemsService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        budgetItemsService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody BudgetItemsUpdateVO vO) {
        budgetItemsService.update(id, vO);
    }

    @GetMapping("/{id}")
    public BudgetItemsDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return budgetItemsService.getById(id);
    }

    @GetMapping
    public Page<BudgetItemsDTO> query(@Valid BudgetItemsQueryVO vO) {
        return budgetItemsService.query(vO);
    }
}
