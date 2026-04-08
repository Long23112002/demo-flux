package com.longnh.demowebflux.domain.password.policy;

public class PasswordPolicy {
  public boolean validate(String password) {
    return password != null && !password.isEmpty();
  }
}
