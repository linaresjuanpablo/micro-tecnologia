package com.example.tecnologias.domain.exception.error;

public interface IErrorCode {

    String getCode();
    String getMessage();
    int getStatusCode();

    ErrorTecnologia getTecnologia();

}
