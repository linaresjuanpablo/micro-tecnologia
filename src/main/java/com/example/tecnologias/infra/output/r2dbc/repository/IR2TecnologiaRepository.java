package com.example.tecnologias.infra.output.r2dbc.repository;

import com.example.tecnologias.infra.output.r2dbc.entity.R2TecnologiaEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface IR2TecnologiaRepository extends ReactiveCrudRepository<R2TecnologiaEntity, Long> {
    Mono<R2TecnologiaEntity> findByName(String name);
}
