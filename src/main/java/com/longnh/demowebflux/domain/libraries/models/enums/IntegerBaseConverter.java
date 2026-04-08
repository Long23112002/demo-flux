package com.longnh.demowebflux.domain.libraries.models.enums;

public abstract class IntegerBaseConverter<E extends Enum<E>> implements BaseConverter<E, Integer> {

  private final Class<E> enumClass;

  public IntegerBaseConverter(Class<E> enumClass) {
    this.enumClass = enumClass;
  }

  @Override
  public Integer convertToValue(E enumValue) {
    return enumValue == null ? null : enumValue.ordinal();
  }

  @Override
  public E convertToEnum(Integer value) {
    return value == null ? null : enumClass.getEnumConstants()[value];
  }
}
