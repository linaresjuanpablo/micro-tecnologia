package com.example.tecnologias.infra.input.exception;

import java.util.Map;



public class ErrorResponse {

    private String name;
    private String descrption;
    private Map<String, Object> details;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescrption() {
        return descrption;
    }

    public void setDescrption(String descrption) {
        this.descrption = descrption;
    }

    public ErrorResponse(String name, String descrption) {
        this.name = name;
        this.descrption = descrption;
    }
}
