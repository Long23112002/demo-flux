package com.longnh.demowebflux.domain.libraries.exception;

public interface BaseErrorMessage {
  String val();

  String getName();

  int getStatus();
}
