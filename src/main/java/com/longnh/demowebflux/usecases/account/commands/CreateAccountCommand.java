package com.longnh.demowebflux.usecases.account.commands;

import com.longnh.demowebflux.domain.account.values.enums.AccountRole;
import com.longnh.demowebflux.domain.account.values.enums.AccountStatus;
import com.longnh.demowebflux.domain.libraries.annotations.validation.LengthValidator;
import com.longnh.demowebflux.domain.libraries.annotations.validation.NotNullValidator;
import lombok.Data;

@Data
public class CreateAccountCommand {

  @LengthValidator(min = 3, max = 4)
  @NotNullValidator
  private String name;

  private String userName;
  private String email;
  private String phoneNumber;

  private AccountRole role = AccountRole.USER;
  private AccountStatus status = AccountStatus.ACTIVE;

  private String password;
}
