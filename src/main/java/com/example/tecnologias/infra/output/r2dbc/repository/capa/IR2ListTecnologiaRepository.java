package com.example.tecnologias.infra.output.r2dbc.repository.capa;

import com.example.tecnologias.infra.output.r2dbc.entity.R2TecnologiaEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface IR2ListTecnologiaRepository extends ReactiveCrudRepository<R2TecnologiaEntity, Long > {

    Flux<R2TecnologiaEntity> findAllById(Iterable<Long> ids);
}
