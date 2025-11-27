package com.expensemanager.app.controller;

import com.expensemanager.app.dto.TransactionsDTO;
import com.expensemanager.app.service.TransactionsService;
import com.expensemanager.app.vo.TransactionsQueryVO;
import com.expensemanager.app.vo.TransactionsUpdateVO;
import com.expensemanager.app.vo.TransactionsVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/transactions")
public class TransactionsController {

    @Autowired
    private TransactionsService transactionsService;

    @PostMapping
    public String save(@Valid @RequestBody TransactionsVO vO) {
        return transactionsService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        transactionsService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody TransactionsUpdateVO vO) {
        transactionsService.update(id, vO);
    }

    @GetMapping("/{id}")
    public TransactionsDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return transactionsService.getById(id);
    }

    @GetMapping
    public Page<TransactionsDTO> query(@Valid TransactionsQueryVO vO) {
        return transactionsService.query(vO);
    }
}
