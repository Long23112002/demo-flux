package com.longnh.demowebflux.domain.libraries.annotations.validation;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

@Target({FIELD})
@Retention(RUNTIME)
@Constraint(validatedBy = LengthConstraintValidator.class)
public @interface LengthValidator {
  int min() default 0;

  int max() default Integer.MAX_VALUE;

  String message() default "validation-length";

  Class<?>[] groups() default {};

  Class<? extends Payload>[] payload() default {};
}
