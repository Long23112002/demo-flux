package com.longnh.demowebflux.domain.account.values.objects;

import lombok.Getter;

public class Email {
  @Getter private final String value;

  public Email(String value) {
    this.value = value;
  }

  public boolean isValid() {
    return value != null && !value.isEmpty();
  }
}
