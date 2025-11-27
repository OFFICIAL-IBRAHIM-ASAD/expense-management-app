package com.expensemanager.app.controller;

import com.expensemanager.app.dto.PaymentMethodsDTO;
import com.expensemanager.app.service.PaymentMethodsService;
import com.expensemanager.app.vo.PaymentMethodsQueryVO;
import com.expensemanager.app.vo.PaymentMethodsUpdateVO;
import com.expensemanager.app.vo.PaymentMethodsVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/paymentMethods")
public class PaymentMethodsController {

    @Autowired
    private PaymentMethodsService paymentMethodsService;

    @PostMapping
    public String save(@Valid @RequestBody PaymentMethodsVO vO) {
        return paymentMethodsService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        paymentMethodsService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody PaymentMethodsUpdateVO vO) {
        paymentMethodsService.update(id, vO);
    }

    @GetMapping("/{id}")
    public PaymentMethodsDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return paymentMethodsService.getById(id);
    }

    @GetMapping
    public Page<PaymentMethodsDTO> query(@Valid PaymentMethodsQueryVO vO) {
        return paymentMethodsService.query(vO);
    }
}
