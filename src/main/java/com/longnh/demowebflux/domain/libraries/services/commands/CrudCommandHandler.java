package com.longnh.demowebflux.domain.libraries.services.commands;

import com.longnh.demowebflux.domain.libraries.services.queries.GetQueryHandler;

public interface CrudCommandHandler<C, E, ID>
    extends DeleteCommandHandler<C, E, ID>,
        CreateCommandHandler<C, E, ID>,
        UpdateCommandHandler<C, E, ID>,
        GetQueryHandler<E, ID> {}
