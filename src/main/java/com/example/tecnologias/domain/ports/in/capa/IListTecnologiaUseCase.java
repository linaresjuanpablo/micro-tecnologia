package com.example.tecnologias.domain.ports.in.capa;

import com.example.tecnologias.domain.model.capa.TecnologiaSummary;
import reactor.core.publisher.Flux;

import java.util.List;

public interface IListTecnologiaUseCase {
    Flux<TecnologiaSummary> findByIds (List<Long> ids);
}
