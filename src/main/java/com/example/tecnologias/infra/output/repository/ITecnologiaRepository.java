package com.example.tecnologias.infra.output.repository;

import com.example.tecnologias.infra.output.entity.TecnologiaEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface ITecnologiaRepository extends ReactiveCrudRepository<TecnologiaEntity, Long> {

    //Mono<TecnologiaModel> findByName(String name);

}
