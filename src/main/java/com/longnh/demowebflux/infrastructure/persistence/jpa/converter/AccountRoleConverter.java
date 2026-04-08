package com.longnh.demowebflux.infrastructure.persistence.jpa.converter;

import com.longnh.demowebflux.domain.account.values.enums.AccountRole;
import com.longnh.demowebflux.domain.libraries.models.enums.IntegerBaseConverter;
import org.springframework.stereotype.Component;

@Component
public class AccountRoleConverter extends IntegerBaseConverter<AccountRole> {

  public AccountRoleConverter() {
    super(AccountRole.class);
  }
}
