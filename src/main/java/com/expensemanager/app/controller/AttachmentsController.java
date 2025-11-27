package com.expensemanager.app.controller;

import com.expensemanager.app.dto.AttachmentsDTO;
import com.expensemanager.app.service.AttachmentsService;
import com.expensemanager.app.vo.AttachmentsQueryVO;
import com.expensemanager.app.vo.AttachmentsUpdateVO;
import com.expensemanager.app.vo.AttachmentsVO;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/attachments")
public class AttachmentsController {

    @Autowired
    private AttachmentsService attachmentsService;

    @PostMapping
    public String save(@Valid @RequestBody AttachmentsVO vO) {
        return attachmentsService.save(vO).toString();
    }

    @DeleteMapping("/{id}")
    public void delete(@Valid @NotNull @PathVariable("id") Long id) {
        attachmentsService.delete(id);
    }

    @PutMapping("/{id}")
    public void update(@Valid @NotNull @PathVariable("id") Long id,
                       @Valid @RequestBody AttachmentsUpdateVO vO) {
        attachmentsService.update(id, vO);
    }

    @GetMapping("/{id}")
    public AttachmentsDTO getById(@Valid @NotNull @PathVariable("id") Long id) {
        return attachmentsService.getById(id);
    }

    @GetMapping
    public Page<AttachmentsDTO> query(@Valid AttachmentsQueryVO vO) {
        return attachmentsService.query(vO);
    }
}
