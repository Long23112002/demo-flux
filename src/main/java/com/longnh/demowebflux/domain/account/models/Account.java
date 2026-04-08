package com.longnh.demowebflux.domain.account.models;

import com.longnh.demowebflux.domain.account.values.enums.AccountRole;
import com.longnh.demowebflux.domain.account.values.enums.AccountStatus;
import com.longnh.demowebflux.domain.libraries.models.entities.BaseEntity;
import com.longnh.demowebflux.domain.password.policy.PasswordPolicy;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.relational.core.mapping.Table;

@Getter
@Table("accounts")
public class Account extends BaseEntity {

  @Setter private String name;
  private String email;
  @Setter private String phoneNumber;

  @Setter private AccountRole role = AccountRole.USER;
  @Setter private AccountStatus status = AccountStatus.ACTIVE;

  private String password;

  public void changePassword(String password, PasswordPolicy passwordPolicy) {
    if (!passwordPolicy.validate(password)) {
      throw new IllegalArgumentException("Invalid password");
    }
    this.password = password;
  }
}
