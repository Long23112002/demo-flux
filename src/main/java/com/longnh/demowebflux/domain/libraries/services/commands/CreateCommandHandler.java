package com.longnh.demowebflux.domain.libraries.services.commands;

import com.longnh.demowebflux.domain.libraries.models.context.UserContext;
import com.longnh.demowebflux.domain.libraries.services.impl.GetEntity;
import com.longnh.demowebflux.domain.libraries.services.impl.MappingResponse;
import com.longnh.demowebflux.domain.libraries.services.persistences.GetPersistence;
import com.longnh.demowebflux.domain.libraries.services.persistences.SavePersistence;
import java.lang.reflect.InvocationTargetException;
import org.springframework.beans.BeanUtils;
import reactor.core.publisher.Mono;

public interface CreateCommandHandler<C, E, ID>
    extends GetEntity<E>, GetPersistence<E, ID>, MappingResponse<E>, SavePersistence<E, ID> {

  default Mono<?> create(UserContext context, C command) {
    E newEntity;
    try {
      newEntity = getEntity().getDeclaredConstructor().newInstance();

      return Mono.just(newEntity)
          .flatMap(entity -> validateCreate(context, command, entity))
          .flatMap(entity -> mappingCreateEntity(context, command, entity))
          .flatMap(entity -> save(context, entity))
          .flatMap(entity -> mappingResponse(context, entity));
    } catch (InstantiationException
        | InvocationTargetException
        | NoSuchMethodException
        | IllegalAccessException e) {
      return Mono.error(new RuntimeException(e));
    }
  }

  default Mono<E> validateCreate(UserContext context, C command, E entity) {
    return Mono.just(entity);
  }

  default Mono<E> mappingCreateEntity(UserContext context, C command, E entity) {

    BeanUtils.copyProperties(command, entity);

    return Mono.just(entity);
  }
}
