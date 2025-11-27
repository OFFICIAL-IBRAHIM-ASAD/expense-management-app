package com.expensemanager.app.controller;

import com.expensemanager.app.dto.AccountsDTO;
import com.expensemanager.app.service.AccountsService;
import com.expensemanager.app.vo.AccountsQueryVO;
import com.expensemanager.app.vo.AccountsUpdateVO;
import com.expensemanager.app.vo.AccountsVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/accounts")
public class AccountsController {

    @Autowired
    private AccountsService accountsService;

    @PostMapping
    public String save(@Valid @RequestBody AccountsVO vO) {
        return accountsService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        accountsService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody AccountsUpdateVO vO) {
        accountsService.update(id, vO);
    }

    @GetMapping("/{id}")
    public AccountsDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return accountsService.getById(id);
    }

    @GetMapping
    public Page<AccountsDTO> query(@Valid AccountsQueryVO vO) {
        return accountsService.query(vO);
    }
}
