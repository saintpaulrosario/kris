package com.saint.kris.repository;

import com.saint.kris.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserAccountRepository extends JpaRepository<UserAccount, UUID> {
    Optional<UserAccount> findByPrincipal(String principal);

   Optional<UserAccount> findByAlias(String principal);
}
