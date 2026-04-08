package com.longnh.demowebflux.domain.libraries.services.persistences;

public interface GetPersistence<E, ID> {

  BasePersistence<E, ID> getPersistence();
}
