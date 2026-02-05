package com.example.tecnologias.domain.ports.out;

import com.example.tecnologias.domain.model.TecnologiaModel;
import reactor.core.publisher.Mono;

public interface ITecnologiaRepositoryPort {
    Mono<TecnologiaModel> save(TecnologiaModel tecnologiaModel);
    Mono<TecnologiaModel> findByName(String name);
}
