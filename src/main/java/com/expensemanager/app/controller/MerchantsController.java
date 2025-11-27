package com.expensemanager.app.controller;

import com.expensemanager.app.dto.MerchantsDTO;
import com.expensemanager.app.service.MerchantsService;
import com.expensemanager.app.vo.MerchantsQueryVO;
import com.expensemanager.app.vo.MerchantsUpdateVO;
import com.expensemanager.app.vo.MerchantsVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/merchants")
public class MerchantsController {

    @Autowired
    private MerchantsService merchantsService;

    @PostMapping
    public String save(@Valid @RequestBody MerchantsVO vO) {
        return merchantsService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        merchantsService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody MerchantsUpdateVO vO) {
        merchantsService.update(id, vO);
    }

    @GetMapping("/{id}")
    public MerchantsDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return merchantsService.getById(id);
    }

    @GetMapping
    public Page<MerchantsDTO> query(@Valid MerchantsQueryVO vO) {
        return merchantsService.query(vO);
    }
}
