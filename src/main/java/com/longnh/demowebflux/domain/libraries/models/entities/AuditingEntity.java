package com.longnh.demowebflux.domain.libraries.models.entities;

import java.time.Instant;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

@Data
public class AuditingEntity {

  @CreatedDate private Instant createdAt;
  @LastModifiedDate private Instant updatedAt;
  private String createdBy;
  private String updatedBy;
}
