package com.expensemanager.app.controller;

import com.expensemanager.app.dto.TransactionTagsDTO;
import com.expensemanager.app.service.TransactionTagsService;
import com.expensemanager.app.vo.TransactionTagsQueryVO;
import com.expensemanager.app.vo.TransactionTagsUpdateVO;
import com.expensemanager.app.vo.TransactionTagsVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/transactionTags")
public class TransactionTagsController {

    @Autowired
    private TransactionTagsService transactionTagsService;

    @PostMapping
    public String save(@Valid @RequestBody TransactionTagsVO vO) {
        return transactionTagsService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        transactionTagsService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody TransactionTagsUpdateVO vO) {
        transactionTagsService.update(id, vO);
    }

    @GetMapping("/{id}")
    public TransactionTagsDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return transactionTagsService.getById(id);
    }

    @GetMapping
    public Page<TransactionTagsDTO> query(@Valid TransactionTagsQueryVO vO) {
        return transactionTagsService.query(vO);
    }
}
