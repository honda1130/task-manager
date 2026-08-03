package com.example.task_manager.exception;

import com.example.task_manager.Entity.TaskStatus;
import com.example.task_manager.dto.ErrorDetail;
import com.example.task_manager.dto.ErrorResponse;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import tools.jackson.databind.exc.InvalidFormatException;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(MethodArgumentNotValidException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ErrorResponse handleMethodArgumentNotValid(
      MethodArgumentNotValidException ex) {

    List<ErrorDetail> errors = ex.getBindingResult()
        .getFieldErrors()
        .stream()
        .map(error -> new ErrorDetail(
            error.getField(),
            error.getDefaultMessage()
        ))
        .toList();

    return new ErrorResponse(
        "入力内容が不正です",
        errors
    );
  }

  @ExceptionHandler(HandlerMethodValidationException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ErrorResponse handleHandlerMethodValidation(
      HandlerMethodValidationException ex) {

    List<ErrorDetail> errors = ex.getParameterValidationResults()
        .stream()
        .flatMap(result -> {
          String parameterName =
              result.getMethodParameter().getParameterName();

          String field =
              parameterName != null ? parameterName : "parameter";

          return result.getResolvableErrors()
              .stream()
              .map(error -> new ErrorDetail(
                  field,
                  error.getDefaultMessage()
              ));
        })
        .toList();

    return new ErrorResponse(
        "入力内容が不正です",
        errors
    );
  }

  @ExceptionHandler(ResourceNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ErrorResponse handleResourceNotFound(
      ResourceNotFoundException ex) {

    return new ErrorResponse(
        ex.getMessage(),
        null
    );
  }

  @ExceptionHandler(HttpMessageNotReadableException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ErrorResponse handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {

    Throwable cause = ex.getCause();

    if (cause instanceof InvalidFormatException invalidFormatException
        && invalidFormatException.getTargetType() == TaskStatus.class) {

      return new ErrorResponse(
          "入力内容が不正です",
          List.of(
              new ErrorDetail(
                  "status",
                  "ステータスはTODO、IN_PROGRESS、DONEのいずれかを入力してください。"
              )
          )
      );
    }

    return new ErrorResponse("入力内容が不正です", null);
  }

  @ExceptionHandler(NoResourceFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public ErrorResponse handleNoResourceFound(
      NoResourceFoundException ex) {
    return new ErrorResponse(
        "指定されたURLが見つかりません",
        null
    );
  }

  @ExceptionHandler(Exception.class)
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  public ErrorResponse handleException(Exception ex) {
    return new ErrorResponse(
        "サーバーエラーが発生しました",
        null
    );
  }
}