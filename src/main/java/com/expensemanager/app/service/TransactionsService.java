package com.expensemanager.app.service;

import com.expensemanager.app.dto.TransactionsDTO;
import com.expensemanager.app.model.Transactions;
import com.expensemanager.app.repository.TransactionsRepository;
import com.expensemanager.app.vo.TransactionsQueryVO;
import com.expensemanager.app.vo.TransactionsUpdateVO;
import com.expensemanager.app.vo.TransactionsVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class TransactionsService {

    @Autowired
    private TransactionsRepository transactionsRepository;

    public Long save(TransactionsVO vO) {
        Transactions bean = new Transactions();
        BeanUtils.copyProperties(vO, bean);
        bean = transactionsRepository.save(bean);
        return bean.getId();
    }

    public void delete(Long id) {
        transactionsRepository.deleteById(id);
    }

    public void update(Long id, TransactionsUpdateVO vO) {
        Transactions bean = requireOne(id);
        BeanUtils.copyProperties(vO, bean);
        transactionsRepository.save(bean);
    }

    public TransactionsDTO getById(Long id) {
        Transactions original = requireOne(id);
        return toDTO(original);
    }

    public Page<TransactionsDTO> query(TransactionsQueryVO vO) {
        throw new UnsupportedOperationException();
    }

    private TransactionsDTO toDTO(Transactions original) {
        TransactionsDTO bean = new TransactionsDTO();
        BeanUtils.copyProperties(original, bean);
        return bean;
    }

    private Transactions requireOne(Long id) {
        return transactionsRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Resource not found: " + id));
    }
}
