package com.longnh.demowebflux.domain.libraries.services.commands;

import com.longnh.demowebflux.domain.libraries.exception.ResponseException;
import com.longnh.demowebflux.domain.libraries.models.context.UserContext;
import com.longnh.demowebflux.domain.libraries.models.entities.AuditingEntity;
import com.longnh.demowebflux.domain.libraries.services.impl.GetEntity;
import com.longnh.demowebflux.domain.libraries.services.persistences.GetPersistence;
import org.springframework.http.HttpStatus;
import reactor.core.publisher.Mono;

public interface DeleteCommandHandler<C, E, ID> extends GetEntity<E>, GetPersistence<E, ID> {

  default Mono<?> delete(UserContext context, C command, ID id) {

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
        .flatMap(entity -> validateDelete(context, command, entity))
        .flatMap(entity -> delete(context, entity));
  }

  default Mono<E> delete(UserContext context, E entity) {
    // Kiểm tra nếu entity là AuditingEntity
    if (context != null && entity instanceof AuditingEntity auditing) {
      if (auditing.getCreatedBy() == null) {
        auditing.setCreatedBy(context.email());
      }
      auditing.setUpdatedBy(context.email());
    }

    return getPersistence().delete(entity).then(Mono.just(entity));
  }

  default Mono<E> validateDelete(UserContext context, C command, E entity) {
    return Mono.just(entity);
  }
}
