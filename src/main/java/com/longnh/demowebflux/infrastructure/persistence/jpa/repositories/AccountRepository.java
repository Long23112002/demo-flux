package com.longnh.demowebflux.infrastructure.persistence.jpa.repositories;

import com.longnh.demowebflux.domain.account.models.Account;
import com.longnh.demowebflux.domain.account.persistences.AccountPersistence;
import java.util.UUID;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface AccountRepository
    extends ReactiveCrudRepository<Account, UUID>, AccountPersistence {}
