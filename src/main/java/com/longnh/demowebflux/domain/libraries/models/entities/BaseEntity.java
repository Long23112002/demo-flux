package com.longnh.demowebflux.domain.libraries.models.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.UUID;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;

@Getter
public class BaseEntity extends AuditingEntity implements Persistable<UUID> {

  @Id private UUID id;

  @Transient @JsonIgnore private Boolean isNew = null;

  @Override
  public boolean isNew() {
    if (isNew == null) {
      if (id == null) {
        id = UUID.randomUUID();
        isNew = true;
      } else {
        isNew = false;
      }
    }
    return isNew;
  }
}
