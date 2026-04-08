package com.longnh.demowebflux.domain.account.persistences;

import com.longnh.demowebflux.domain.account.models.Account;
import com.longnh.demowebflux.domain.libraries.services.persistences.BasePersistence;
import java.util.UUID;
import reactor.core.publisher.Mono;

public interface AccountPersistence extends BasePersistence<Account, UUID> {

  Mono<Boolean> existsByEmail(String email);
}
