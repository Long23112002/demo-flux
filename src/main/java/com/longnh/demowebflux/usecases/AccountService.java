package com.longnh.demowebflux.usecases;

import com.longnh.demowebflux.domain.account.models.Account;
import com.longnh.demowebflux.domain.libraries.services.commands.CrudCommandHandler;
import com.longnh.demowebflux.domain.libraries.services.persistences.BasePersistence;
import com.longnh.demowebflux.usecases.account.commands.CreateAccountCommand;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AccountService implements CrudCommandHandler<CreateAccountCommand, Account, UUID> {

  private final BasePersistence<Account, UUID> persistence;

  @Override
  public Class<Account> getEntity() {
    return Account.class;
  }

  @Override
  public BasePersistence<Account, UUID> getPersistence() {
    return persistence;
  }
}
