package com.longnh.demowebflux.domain.libraries.services.apis;

import com.longnh.demowebflux.domain.libraries.services.impl.GetCrudCommandHandler;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

public interface CrudApi<C, E, ID> extends GetCrudCommandHandler<C, E, ID> {

  @PostMapping
  default Mono<?> create(@RequestBody @Validated C command) {
    return getCrudCommandHandler().create(null, command);
  }

  @PutMapping(path = "/{id}")
  default Mono<?> update(@RequestBody @Validated C command, @PathVariable(name = "id") ID id) {
    return getCrudCommandHandler().update(null, command, id);
  }

  @DeleteMapping(path = "/{id}")
  default Mono<?> delete(@RequestBody @Validated C command, @PathVariable(name = "id") ID id) {
    return getCrudCommandHandler().delete(null, command, id);
  }

  @GetMapping(path = "/{id}")
  default Mono<?> get(@PathVariable(name = "id") ID id) {
    return getCrudCommandHandler().get(null, id);
  }
}
