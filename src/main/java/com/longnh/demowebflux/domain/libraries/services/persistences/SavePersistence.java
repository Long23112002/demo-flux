package com.longnh.demowebflux.domain.libraries.services.persistences;

import com.longnh.demowebflux.domain.libraries.models.context.UserContext;
import com.longnh.demowebflux.domain.libraries.models.entities.AuditingEntity;
import reactor.core.publisher.Mono;

public interface SavePersistence<E, ID> extends GetPersistence<E, ID> {
  default Mono<E> save(UserContext context, E entity) {
    // Kiểm tra nếu entity là AuditingEntity
    if (context != null && entity instanceof AuditingEntity auditing) {
      if (auditing.getCreatedBy() == null) {
        auditing.setCreatedBy(context.email());
      }
      auditing.setUpdatedBy(context.email());
    }

    return getPersistence().save(entity);
  }
}
