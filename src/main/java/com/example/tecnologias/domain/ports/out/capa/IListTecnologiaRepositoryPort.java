package com.example.tecnologias.domain.ports.out.capa;

import com.example.tecnologias.domain.model.TecnologiaModel;
import reactor.core.publisher.Flux;

import java.util.List;

public interface IListTecnologiaRepositoryPort {
    Flux<TecnologiaModel> findAllByIds(List<Long> ids);
}
