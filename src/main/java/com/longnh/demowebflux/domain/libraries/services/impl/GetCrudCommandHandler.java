package com.longnh.demowebflux.domain.libraries.services.impl;

import com.longnh.demowebflux.domain.libraries.services.commands.CrudCommandHandler;

public interface GetCrudCommandHandler<C, E, ID> {

  CrudCommandHandler<C, E, ID> getCrudCommandHandler();
}
