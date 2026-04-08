package com.longnh.demowebflux.domain.libraries.services.queries;

import com.longnh.demowebflux.domain.libraries.exception.ResponseException;
import com.longnh.demowebflux.domain.libraries.models.context.UserContext;
import com.longnh.demowebflux.domain.libraries.services.impl.GetEntity;
import com.longnh.demowebflux.domain.libraries.services.impl.MappingResponse;
import com.longnh.demowebflux.domain.libraries.services.persistences.GetPersistence;
import org.springframework.http.HttpStatus;
import reactor.core.publisher.Mono;

public interface GetQueryHandler<E, ID>
    extends GetEntity<E>, GetPersistence<E, ID>, MappingResponse<E> {

  default Mono<?> get(UserContext context, ID id) {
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
        .flatMap(entity -> mappingResponse(context, entity));
  }
}
