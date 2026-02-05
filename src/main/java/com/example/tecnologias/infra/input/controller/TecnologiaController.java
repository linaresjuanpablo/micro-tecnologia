package com.example.tecnologias.infra.input.controller;

import com.example.tecnologias.domain.model.TecnologiaModel;
import com.example.tecnologias.domain.ports.in.ICreateTecnologiaUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/tecnologia")

public class TecnologiaController {

    private final ICreateTecnologiaUseCase iCreateTecnologiaUseCase;

    public TecnologiaController(ICreateTecnologiaUseCase iCreateTecnologiaUseCase){
        this.iCreateTecnologiaUseCase = iCreateTecnologiaUseCase;
    }

    @PostMapping("/create")
    public Mono<ResponseEntity<TecnologiaModel>> createTecnologia(@RequestBody TecnologiaModel tecnologiaModel){
        return iCreateTecnologiaUseCase.createTecnologia(tecnologiaModel)
                .map(createTecnologia-> new ResponseEntity<>(createTecnologia, HttpStatus.CREATED));
    }
}
