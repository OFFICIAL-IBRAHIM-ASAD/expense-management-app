package com.expensemanager.app.service;

import com.expensemanager.app.dto.AccountsDTO;
import com.expensemanager.app.model.Accounts;
import com.expensemanager.app.repository.AccountsRepository;
import com.expensemanager.app.vo.AccountsQueryVO;
import com.expensemanager.app.vo.AccountsUpdateVO;
import com.expensemanager.app.vo.AccountsVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class AccountsService {

    @Autowired
    private AccountsRepository accountsRepository;

    public Long save(AccountsVO vO) {
        Accounts bean = new Accounts();
        BeanUtils.copyProperties(vO, bean);
        bean = accountsRepository.save(bean);
        return bean.getId();
    }

    public void delete(Long id) {
        accountsRepository.deleteById(id);
    }

    public void update(Long id, AccountsUpdateVO vO) {
        Accounts bean = requireOne(id);
        BeanUtils.copyProperties(vO, bean);
        accountsRepository.save(bean);
    }

    public AccountsDTO getById(Long id) {
        Accounts original = requireOne(id);
        return toDTO(original);
    }

    public Page<AccountsDTO> query(AccountsQueryVO vO) {
        throw new UnsupportedOperationException();
    }

    private AccountsDTO toDTO(Accounts original) {
        AccountsDTO bean = new AccountsDTO();
        BeanUtils.copyProperties(original, bean);
        return bean;
    }

    private Accounts requireOne(Long id) {
        return accountsRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Resource not found: " + id));
    }
}
