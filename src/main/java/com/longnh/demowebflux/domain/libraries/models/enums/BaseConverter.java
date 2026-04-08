package com.longnh.demowebflux.domain.libraries.models.enums;

public interface BaseConverter<E, V> {

  V convertToValue(E enumValue);

  E convertToEnum(V value);
}
