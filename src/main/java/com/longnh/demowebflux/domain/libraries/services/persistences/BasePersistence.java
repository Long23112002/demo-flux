package com.longnh.demowebflux.domain.libraries.services.persistences;

import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BasePersistence<E, ID> {

  <S extends E> Mono<S> save(S entity);

  <S extends E> Flux<S> saveAll(Iterable<S> entities);

  <S extends E> Flux<S> saveAll(Publisher<S> entityStream);

  Mono<E> findById(ID id);

  Mono<E> findById(Publisher<ID> id);

  Mono<Boolean> existsById(ID id);

  Mono<Boolean> existsById(Publisher<ID> id);

  Flux<E> findAll();

  Flux<E> findAllById(Iterable<ID> ids);

  Flux<E> findAllById(Publisher<ID> idStream);

  Mono<Long> count();

  Mono<Void> deleteById(ID id);

  Mono<Void> deleteById(Publisher<ID> id);

  Mono<Void> delete(E entity);

  Mono<Void> deleteAllById(Iterable<? extends ID> ids);

  Mono<Void> deleteAll(Iterable<? extends E> entities);

  Mono<Void> deleteAll(Publisher<? extends E> entityStream);

  Mono<Void> deleteAll();
}
