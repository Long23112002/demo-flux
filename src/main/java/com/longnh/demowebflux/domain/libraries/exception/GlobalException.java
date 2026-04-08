// package com.huxton.demowebflux.domain.libraries.exception;
//
// import com.fasterxml.jackson.databind.exc.InvalidFormatException;
// import com.fasterxml.jackson.databind.exc.MismatchedInputException;
// import com.gavangtv.meme.domain.models.enums.ErrorMessage;
// import jakarta.servlet.http.HttpServletRequest;
// import java.util.regex.Matcher;
// import java.util.regex.Pattern;
// import lombok.RequiredArgsConstructor;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.http.converter.HttpMessageNotReadableException;
// import org.springframework.web.HttpRequestMethodNotSupportedException;
// import org.springframework.web.bind.MethodArgumentNotValidException;
// import org.springframework.web.bind.MissingServletRequestParameterException;
// import org.springframework.web.bind.annotation.ControllerAdvice;
// import org.springframework.web.bind.annotation.ExceptionHandler;
// import org.springframework.web.servlet.resource.NoResourceFoundException;
//
// @Slf4j
// @ControllerAdvice
// @RequiredArgsConstructor
// public class GlobalException {
//
//  private String cleanupExceptionMessage(String message) {
//    if (message == null) {
//      return "Invalid input";
//    }
//
//    // Pattern để match full qualified class name bất kỳ độ dài
//    // ([a-z][a-z0-9_]*\.)+ : match package (lowercase + số + underscore + dấu chấm), có thể lặp
//    // nhiều lần
//    // ([A-Z][a-zA-Z0-9]*) : match class name (bắt đầu bằng chữ hoa)
//    Pattern pattern = Pattern.compile("([a-z][a-z0-9_]*\\.)+([A-Z][a-zA-Z0-9]*)");
//    Matcher matcher = pattern.matcher(message);
//
//    StringBuilder result = new StringBuilder();
//    while (matcher.find()) {
//      // Group 2 là class name (UpdateUserRequest)
//      String simpleClassName = matcher.group(2);
//      matcher.appendReplacement(result, simpleClassName);
//    }
//    matcher.appendTail(result);
//
//    return result.toString();
//  }
//
//  @ExceptionHandler(ClassCastException.class)
//  public ResponseEntity<BadRequestResponse> handleIllegalArgumentException(
//      ClassCastException ex, HttpServletRequest request) {
//
//    String originalMessage = ex.getMessage();
//    String cleanedMessage = cleanupExceptionMessage(originalMessage);
//
//    BadRequestResponse errorResponse =
//        BadRequestResponse.builder().error("Class cast").message(cleanedMessage).build();
//
//    return ResponseEntity.badRequest().body(errorResponse);
//  }
//
//  /** Xử lý IllegalArgumentException */
//  @ExceptionHandler(IllegalArgumentException.class)
//  public ResponseEntity<BadRequestResponse> handleIllegalArgumentException(
//      IllegalArgumentException ex, HttpServletRequest request) {
//
//    String originalMessage = ex.getMessage();
//    String cleanedMessage = cleanupExceptionMessage(originalMessage);
//
//    BadRequestResponse errorResponse =
//        BadRequestResponse.builder().error("Illegal Argument").message(cleanedMessage).build();
//
//    return ResponseEntity.badRequest().body(errorResponse);
//  }
//
//  @ExceptionHandler(ExceptionOm.class)
//  public ResponseEntity<ExceptionResponse> ExceptionOMHandler(
//      ExceptionOm ex, HttpServletRequest request) {
//
//    ExceptionResponse response = new ExceptionResponse();
//
//    response.setStatus(ex.getStatus());
//    response.setMessage(ex.getMessage());
//
//    return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
//  }
//
//  @ExceptionHandler(NoResourceFoundException.class)
//  public ResponseEntity<ExceptionResponse> NoResourceNotFoundHandler(
//      NoResourceFoundException ex, HttpServletRequest request) {
//
//    ExceptionResponse response = new ExceptionResponse();
//
//    response.setStatus(HttpStatus.NOT_FOUND.value());
//    response.setMessage(ErrorMessage.RESOURCE_NOT_FOUND.getMessage());
//
//    return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
//  }
//
//  @ExceptionHandler(MissingServletRequestParameterException.class)
//  public ResponseEntity<ExceptionResponse> MissingServletRequestParameterExceptionHandler(
//      MissingServletRequestParameterException ex, HttpServletRequest request) {
//
//    ExceptionResponse response = new ExceptionResponse();
//
//    response.setStatus(HttpStatus.BAD_REQUEST.value());
//    response.setMessage(ex.getParameterName() + " là bắt buộc");
//    StackTraceElement[] stackTraceElements = ex.getStackTrace();
//
//    return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
//  }
//
//  @ExceptionHandler(Exception.class)
//  public ResponseEntity<ExceptionResponse> globalExceptionHandler(
//      Exception ex, HttpServletRequest request) {
//
//    ExceptionResponse response = new ExceptionResponse();
//
//    response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
//    response.setMessage(
//        ErrorMessage.INTERNAL_SERVER_ERROR.getMessage() + ex.getClass().getSimpleName());
//    StackTraceElement[] stackTraceElements = ex.getStackTrace();
//
//    ex.printStackTrace();
//    return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
//  }
//
//  @ExceptionHandler(HttpMessageNotReadableException.class)
//  public ResponseEntity<ExceptionResponse> httpMessageNotReadableExceptionHandler(
//      HttpMessageNotReadableException ex, HttpMessageNotReadableException request) {
//
//    ExceptionResponse response = new ExceptionResponse();
//    String message = null;
//    switch (ex.getCause()) {
//      case InvalidFormatException invalidFormatException -> {
//        String field = invalidFormatException.getPath().getFirst().getFieldName();
//
//        message = String.format("Trường %s nhận giá trị không hợp lệ", field);
//      }
//      case MismatchedInputException mismatchedInputException -> {
//        String field = mismatchedInputException.getPath().getFirst().getFieldName();
//        message = String.format("Trường %s nhận giá trị không hợp lệ", field);
//      }
//
//      default -> message = "Dữ liệu nhập không hợp lệ" + ex.getClass().getSimpleName();
//    }
//
//    response.setStatus(HttpStatus.BAD_REQUEST.value());
//    response.setMessage(message);
//    StackTraceElement[] stackTraceElements = ex.getStackTrace();
//
//    return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
//  }
//
//  @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
//  public ResponseEntity<ExceptionResponse> handleHttpRequestMethodNotSupportedException(
//      HttpRequestMethodNotSupportedException ex, HttpServletRequest request) {
//
//    ExceptionResponse response = new ExceptionResponse();
//
//    response.setStatus(HttpStatus.METHOD_NOT_ALLOWED.value());
//    response.setMessage(ex.getMessage());
//    StackTraceElement[] stackTraceElements = ex.getStackTrace();
//
//    return new ResponseEntity<>(response, HttpStatus.METHOD_NOT_ALLOWED);
//  }
//
//  @ExceptionHandler(MethodArgumentNotValidException.class)
//  public ResponseEntity<ExceptionResponse> validationExceptionsHandler(
//      MethodArgumentNotValidException ex, HttpServletRequest request) {
//
//    ExceptionResponse response = new ExceptionResponse();
//    response.setStatus(HttpStatus.BAD_REQUEST.value());
//    response.setMessage(ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage());
//    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
//  }
// }
