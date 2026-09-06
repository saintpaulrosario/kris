package com.saint.kris.service;

import com.saint.kris.entity.UserAccount;
import com.saint.kris.model.UserAccountModel;
import com.saint.kris.repository.UserAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserAccountService {
    private final UserAccountRepository repository;

    public UserAccount create(UserAccountModel model) {
        UserAccount account = repository.findByAlias(model.getAlias()).orElse(null);
        if(!ObjectUtils.isEmpty(account)){
            throw new RuntimeException("alias already taken");
        }
        account = UserAccount.builder()
                .email(model.getEmail())
                .alias(model.getAlias())
                .name(model.getName())
                .phone(model.getPhone())
                .principal(model.getPrincipal())
                .build();

        return repository.save(account);
    }

    public Optional<UserAccount> fetchByPrincipal(String principal) {
        return null;
    }
}
