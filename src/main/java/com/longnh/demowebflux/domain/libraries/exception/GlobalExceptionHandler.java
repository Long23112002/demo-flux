package com.longnh.demowebflux.domain.libraries.exception;

import static org.springframework.http.HttpStatus.*;

import java.time.Instant;
import java.util.Arrays;
import java.util.Locale;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

  private final MessageSource messageSource;

  @ExceptionHandler(ResponseStatusException.class)
  public Mono<ResponseEntity<ExceptionResponse>> ResponseStatusException(
      ResponseStatusException ex, ServerWebExchange exchange) {

    HttpStatusCode status = ex.getStatusCode();

    return Mono.just(
        switch (status) {

          // ===== 4xx CLIENT ERRORS =====
          case BAD_REQUEST -> buildResponseEntity(exchange, BAD_REQUEST, "bad-request");

          case UNAUTHORIZED -> buildResponseEntity(exchange, UNAUTHORIZED, "unauthorized");

          case FORBIDDEN -> buildResponseEntity(exchange, FORBIDDEN, "forbidden");

          case NOT_FOUND -> buildResponseEntity(exchange, NOT_FOUND, "no-resource-found");

          case METHOD_NOT_ALLOWED ->
              buildResponseEntity(exchange, METHOD_NOT_ALLOWED, "method-not-allowed");

          case NOT_ACCEPTABLE -> buildResponseEntity(exchange, NOT_ACCEPTABLE, "not-acceptable");

          case UNSUPPORTED_MEDIA_TYPE ->
              buildResponseEntity(exchange, UNSUPPORTED_MEDIA_TYPE, "unsupported-media-type");

          case TOO_MANY_REQUESTS ->
              buildResponseEntity(exchange, TOO_MANY_REQUESTS, "too-many-requests");

          // ===== 5xx SERVER ERRORS =====
          case BAD_GATEWAY -> buildResponseEntity(exchange, BAD_GATEWAY, "bad-gateway");

          case SERVICE_UNAVAILABLE ->
              buildResponseEntity(exchange, SERVICE_UNAVAILABLE, "service-unavailable");

          case GATEWAY_TIMEOUT -> buildResponseEntity(exchange, GATEWAY_TIMEOUT, "gateway-timeout");

          // ===== DEFAULT =====
          default -> buildResponseEntity(exchange, INTERNAL_SERVER_ERROR, "internal-server-error");
        });
  }

  @ExceptionHandler(WebExchangeBindException.class)
  public Mono<ResponseEntity<ExceptionResponse>> WebExchangeBindException(
      WebExchangeBindException ex, ServerWebExchange exchange) {

    FieldError error = ex.getFieldError();

    String field = getMessage(exchange, error.getField());
    Object rejectedValue = error.getRejectedValue();
    Object[] arguments = error.getArguments();

    // Flatten arguments nếu cần
    Object[] flattenedArgs =
        arguments != null
            ? Arrays.stream(arguments)
                .flatMap(arg -> arg instanceof Object[] arr ? Arrays.stream(arr) : Stream.of(arg))
                .toArray()
            : new Object[0];

    // Gộp tất cả vào một mảng duy nhất cho varargs
    Object[] combinedArgs =
        Stream.concat(Stream.of(field, rejectedValue), Arrays.stream(flattenedArgs)).toArray();

    return Mono.just(
        buildResponseEntity(
            exchange, HttpStatus.BAD_REQUEST, error.getDefaultMessage(), combinedArgs));
  }

  @ExceptionHandler(Exception.class)
  public Mono<ResponseEntity<ExceptionResponse>> globalExceptionHandler(
      Exception ex, ServerWebExchange exchange) {

    notify(ex, exchange);
    return Mono.just(
        buildResponseEntity(exchange, HttpStatus.INTERNAL_SERVER_ERROR, "internal-server-error"));
  }

  @ExceptionHandler(ResponseException.class)
  public Mono<ResponseEntity<ExceptionResponse>> ResponseException(
      ResponseException ex, ServerWebExchange exchange) {

    Object[] args =
        Arrays.stream(ex.getArgs()).map(item -> getMessage(exchange, item.toString())).toArray();
    return Mono.just(buildResponseEntity(exchange, ex.getStatus(), ex.getCode(), args));
  }

  private void notify(Throwable ex, ServerWebExchange exchange) {
    ex.printStackTrace();
  }

  private ResponseEntity<ExceptionResponse> buildResponseEntity(
      ServerWebExchange exchange, HttpStatus status, String code) {
    return buildResponseEntity(exchange, status, code, null);
  }

  private ResponseEntity<ExceptionResponse> buildResponseEntity(
      ServerWebExchange exchange, HttpStatus status, String code, Object... args) {
    return ResponseEntity.status(status)
        .body(
            new ExceptionResponse(
                code,
                getMessage(exchange, code, args),
                status.value(),
                getTraceId(exchange),
                exchange.getRequest().getPath().value(),
                Instant.now()));
  }

  public String getMessage(ServerWebExchange exchange, String code, Object... args) {
    Locale locale = exchange.getLocaleContext().getLocale();

    try {
      return messageSource.getMessage(code, args, locale);

    } catch (Exception e) {
      return code;
    }
  }

  private String getTraceId(ServerWebExchange exchange) {
    return exchange.getAttribute("traceId");
  }
}
