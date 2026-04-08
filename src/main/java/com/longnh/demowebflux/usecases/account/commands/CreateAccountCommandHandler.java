package com.longnh.demowebflux.usecases.account.commands;

import com.longnh.demowebflux.domain.account.models.Account;
import com.longnh.demowebflux.domain.account.persistences.AccountPersistence;
import com.longnh.demowebflux.domain.libraries.services.commands.CreateCommandHandler;
import com.longnh.demowebflux.domain.libraries.services.persistences.BasePersistence;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateAccountCommandHandler
    implements CreateCommandHandler<CreateAccountCommand, Account, UUID> {

  private final AccountPersistence persistence;

  @Override
  public BasePersistence<Account, UUID> getPersistence() {
    Set<Integer> set = new HashSet<>();

    int [] nums={1,2,3,4,5,6,7,8,9};
    for (int i=0;i<nums.length;i++) {
      if (!set.add(nums[i])) {
        return false;
      }
    }
    return true;
    return persistence;
  }

  @Override
  public Class<Account> getEntity() {
    return Account.class;
  }
}
