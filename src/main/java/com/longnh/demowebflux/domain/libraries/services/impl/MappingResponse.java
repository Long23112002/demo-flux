package com.longnh.demowebflux.domain.libraries.services.impl;

import com.longnh.demowebflux.domain.libraries.models.context.UserContext;
import reactor.core.publisher.Mono;

public interface MappingResponse<E> {

  default Mono<?> mappingResponse(UserContext context, E entity) {
    return Mono.just(entity);
  }
}
