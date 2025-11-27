package com.expensemanager.app.service;

import com.expensemanager.app.dto.BudgetsDTO;
import com.expensemanager.app.model.Budgets;
import com.expensemanager.app.repository.BudgetsRepository;
import com.expensemanager.app.vo.BudgetsQueryVO;
import com.expensemanager.app.vo.BudgetsUpdateVO;
import com.expensemanager.app.vo.BudgetsVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class BudgetsService {

    @Autowired
    private BudgetsRepository budgetsRepository;

    public Long save(BudgetsVO vO) {
        Budgets bean = new Budgets();
        BeanUtils.copyProperties(vO, bean);
        bean = budgetsRepository.save(bean);
        return bean.getId();
    }

    public void delete(Long id) {
        budgetsRepository.deleteById(id);
    }

    public void update(Long id, BudgetsUpdateVO vO) {
        Budgets bean = requireOne(id);
        BeanUtils.copyProperties(vO, bean);
        budgetsRepository.save(bean);
    }

    public BudgetsDTO getById(Long id) {
        Budgets original = requireOne(id);
        return toDTO(original);
    }

    public Page<BudgetsDTO> query(BudgetsQueryVO vO) {
        throw new UnsupportedOperationException();
    }

    private BudgetsDTO toDTO(Budgets original) {
        BudgetsDTO bean = new BudgetsDTO();
        BeanUtils.copyProperties(original, bean);
        return bean;
    }

    private Budgets requireOne(Long id) {
        return budgetsRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Resource not found: " + id));
    }
}
