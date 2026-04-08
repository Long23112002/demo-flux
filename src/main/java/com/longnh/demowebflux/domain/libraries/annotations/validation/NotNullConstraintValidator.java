package com.longnh.demowebflux.domain.libraries.annotations.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NotNullConstraintValidator implements ConstraintValidator<NotNullValidator, Object> {

  @Override
  public void initialize(NotNullValidator constraintAnnotation) {}

  @Override
  public boolean isValid(Object value, ConstraintValidatorContext context) {

    return value != null;
  }
}
