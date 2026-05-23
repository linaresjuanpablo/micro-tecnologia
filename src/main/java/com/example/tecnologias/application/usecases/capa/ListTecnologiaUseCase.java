package com.example.tecnologias.application.usecases.capa;

import com.example.tecnologias.domain.model.capa.TecnologiaSummary;
import com.example.tecnologias.domain.ports.in.capa.IListTecnologiaUseCase;
import com.example.tecnologias.domain.ports.out.capa.IListTecnologiaRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

import java.util.List;
@Component
@RequiredArgsConstructor

public class ListTecnologiaUseCase implements IListTecnologiaUseCase {

    private final IListTecnologiaRepositoryPort iTecnologiaRepositoryPort;

    @Override
    public Flux<TecnologiaSummary> findByIds(List<Long> ids) {
        return iTecnologiaRepositoryPort.findAllByIds(ids)
                .map(t-> new TecnologiaSummary(t.getId(), t.getName()));
    }
}
