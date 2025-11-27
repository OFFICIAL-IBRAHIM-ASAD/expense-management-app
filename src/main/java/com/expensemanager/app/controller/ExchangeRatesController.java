package com.expensemanager.app.controller;

import com.expensemanager.app.dto.ExchangeRatesDTO;
import com.expensemanager.app.service.ExchangeRatesService;
import com.expensemanager.app.vo.ExchangeRatesQueryVO;
import com.expensemanager.app.vo.ExchangeRatesUpdateVO;
import com.expensemanager.app.vo.ExchangeRatesVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/exchangeRates")
public class ExchangeRatesController {

    @Autowired
    private ExchangeRatesService exchangeRatesService;

    @PostMapping
    public String save(@Valid @RequestBody ExchangeRatesVO vO) {
        return exchangeRatesService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        exchangeRatesService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody ExchangeRatesUpdateVO vO) {
        exchangeRatesService.update(id, vO);
    }

    @GetMapping("/{id}")
    public ExchangeRatesDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return exchangeRatesService.getById(id);
    }

    @GetMapping
    public Page<ExchangeRatesDTO> query(@Valid ExchangeRatesQueryVO vO) {
        return exchangeRatesService.query(vO);
    }
}
