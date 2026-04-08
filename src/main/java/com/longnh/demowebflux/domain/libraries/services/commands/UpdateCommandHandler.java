package com.longnh.demowebflux.domain.libraries.services.commands;

import com.longnh.demowebflux.domain.libraries.exception.ResponseException;
import com.longnh.demowebflux.domain.libraries.models.context.UserContext;
import com.longnh.demowebflux.domain.libraries.services.impl.GetEntity;
import com.longnh.demowebflux.domain.libraries.services.impl.MappingResponse;
import com.longnh.demowebflux.domain.libraries.services.persistences.GetPersistence;
import com.longnh.demowebflux.domain.libraries.services.persistences.SavePersistence;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import reactor.core.publisher.Mono;

public interface UpdateCommandHandler<C, E, ID>
    extends GetEntity<E>, GetPersistence<E, ID>, MappingResponse<E>, SavePersistence<E, ID> {

  default Mono<?> update(UserContext context, C command, ID id) {

    return getPersistence()
        .findById(id)
        .switchIfEmpty(
            Mono.defer(
                () -> {
                  return Mono.error(
                      new ResponseException(
                          HttpStatus.NOT_FOUND,
                          "object-not-found",
                          new Object[] {
                            getEntity().getSimpleName().toLowerCase()
                          })); // hoặc Mono.error(...)
                }))
        .flatMap(entity -> validateUpdate(context, command, entity))
        .flatMap(entity -> mappingUpdateEntity(context, command, entity))
        .flatMap(entity -> save(context, entity))
        .flatMap(entity -> mappingResponse(context, entity));
  }

  default Mono<E> validateUpdate(UserContext context, C command, E entity) {
    return Mono.just(entity);
  }

  default Mono<E> mappingUpdateEntity(UserContext context, C command, E entity) {

    BeanUtils.copyProperties(command, entity);

    return Mono.just(entity);
  }
}
