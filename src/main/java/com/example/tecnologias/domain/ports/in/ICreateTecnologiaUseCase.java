package com.example.tecnologias.domain.ports.in;

import com.example.tecnologias.domain.model.TecnologiaModel;
import reactor.core.publisher.Mono;

public interface ICreateTecnologiaUseCase {
    Mono<TecnologiaModel> createTecnologia(TecnologiaModel tecnologiaModel);
}
