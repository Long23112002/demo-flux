package com.longnh.demowebflux.domain.libraries.annotations.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class LengthConstraintValidator implements ConstraintValidator<LengthValidator, String> {

  private int min;
  private int max;
  private String[] args;

  @Override
  public void initialize(LengthValidator constraintAnnotation) {
    min = constraintAnnotation.min();
    max = constraintAnnotation.max();
  }

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {

    if (value == null) {
      return true; // @NotNull xử lý riêng
    }

    int length = value.length();
    return length >= min && length <= max;
  }
}
