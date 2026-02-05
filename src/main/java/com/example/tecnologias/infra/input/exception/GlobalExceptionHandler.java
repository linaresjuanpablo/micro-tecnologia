package com.example.tecnologias.infra.input.exception;

import com.example.tecnologias.domain.exception.BusinessException;
import com.example.tecnologias.domain.exception.DataAccessException;
import com.example.tecnologias.domain.exception.error.CommonErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import reactor.core.publisher.Mono;

import java.util.stream.Collectors;
import static com.example.tecnologias.infra.util.ConstantsConfiguration.*;
@RestControllerAdvice
@Slf4j
@RequiredArgsConstructor

public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleBusiness(BusinessException ex) {
        return Mono.just(
                ResponseEntity
                        .status(ex.getStatusCode())
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(new ErrorResponse(ex.getCode(), ex.getMessage()))
        );
    }

    @ExceptionHandler(WebExchangeBindException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleValidation(WebExchangeBindException ex) {

        String errorMessages = ex.getFieldErrors().stream()
                .map(f -> f.getField() + ": " + f.getDefaultMessage())
                .collect(Collectors.joining("; "));

        return Mono.just(
                ResponseEntity
                        .badRequest()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(new ErrorResponse(VALIDATION_ERROR_CODE, errorMessages))
        );
    }

    @ExceptionHandler(DataAccessException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleDataAccess(DataAccessException ex) {
        return Mono.just(
                ResponseEntity
                        .status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(new ErrorResponse(ex.getCode(), ex.getMessage()))
        );
    }

    @ExceptionHandler(Throwable.class)
    public Mono<ResponseEntity<ErrorResponse>> handleGeneric(Throwable ex) {
        log.error("Unhandled error", ex);

        return Mono.just(
                ResponseEntity
                        .status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(new ErrorResponse(
                                CommonErrorCode.INTERNAL_ERROR.getCode(),
                                INTERNAL_ERROR_PREFIX + ex.getMessage()
                        ))
        );
    }

}
