package com.longnh.demowebflux.domain.libraries.annotations.validation;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

@Target({FIELD})
@Retention(RUNTIME)
@Constraint(validatedBy = NotNullConstraintValidator.class)
public @interface NotNullValidator {

  String message() default "validation-not-null";

  Class<?>[] groups() default {};

  Class<? extends Payload>[] payload() default {};
}
