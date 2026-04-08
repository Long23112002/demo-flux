package com.longnh.demowebflux.adapters.apis;

import com.longnh.demowebflux.domain.account.models.Account;
import com.longnh.demowebflux.domain.libraries.services.apis.CrudApi;
import com.longnh.demowebflux.domain.libraries.services.commands.CrudCommandHandler;
import com.longnh.demowebflux.usecases.AccountService;
import com.longnh.demowebflux.usecases.account.commands.CreateAccountCommand;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/accounts")
@RequiredArgsConstructor
public class AccountApi implements CrudApi<CreateAccountCommand, Account, UUID> {

  private final AccountService accountService;

  @Override
  public CrudCommandHandler<CreateAccountCommand, Account, UUID> getCrudCommandHandler() {
    return accountService;
  }
}
