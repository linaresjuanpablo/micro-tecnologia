package com.example.tecnologias.infra.input.exception;

import lombok.Getter;

import java.util.Map;

@Getter

public class ErrorResponse {

    private String name;
    private String descrption;


    public void setName(String name) {
        this.name = name;
    }

    public void setDescrption(String descrption) {
        this.descrption = descrption;
    }

    public ErrorResponse(String name, String descrption) {
        this.name = name;
        this.descrption = descrption;
    }
}
