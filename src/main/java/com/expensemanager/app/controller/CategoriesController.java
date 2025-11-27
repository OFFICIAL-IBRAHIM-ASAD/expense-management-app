package com.expensemanager.app.controller;

import com.expensemanager.app.dto.CategoriesDTO;
import com.expensemanager.app.service.CategoriesService;
import com.expensemanager.app.vo.CategoriesQueryVO;
import com.expensemanager.app.vo.CategoriesUpdateVO;
import com.expensemanager.app.vo.CategoriesVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/categories")
public class CategoriesController {

    @Autowired
    private CategoriesService categoriesService;

    @PostMapping
    public String save(@Valid @RequestBody CategoriesVO vO) {
        return categoriesService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        categoriesService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody CategoriesUpdateVO vO) {
        categoriesService.update(id, vO);
    }

    @GetMapping("/{id}")
    public CategoriesDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return categoriesService.getById(id);
    }

    @GetMapping
    public Page<CategoriesDTO> query(@Valid CategoriesQueryVO vO) {
        return categoriesService.query(vO);
    }
}
