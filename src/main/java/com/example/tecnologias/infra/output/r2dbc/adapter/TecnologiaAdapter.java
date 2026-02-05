package com.example.tecnologias.infra.output.r2dbc.adapter;

import com.example.tecnologias.domain.model.TecnologiaModel;
import com.example.tecnologias.domain.ports.out.ITecnologiaRepositoryPort;
import com.example.tecnologias.infra.output.r2dbc.entity.R2TecnologiaEntity;
import com.example.tecnologias.infra.output.r2dbc.mapper.ITecnologiaMapperEntity;
import com.example.tecnologias.infra.output.r2dbc.repository.IR2TecnologiaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor

public class TecnologiaAdapter implements ITecnologiaRepositoryPort {

    private final IR2TecnologiaRepository ir2TecnologiaRepository;

    private final ITecnologiaMapperEntity iTecnologiaMapperEntity;


    @Override
    public Mono<TecnologiaModel> save(TecnologiaModel tecnologiaModel) {

        R2TecnologiaEntity r2TecnologiaEntity = iTecnologiaMapperEntity.r2Entity(tecnologiaModel);
        return ir2TecnologiaRepository.save(r2TecnologiaEntity)
                .map(iTecnologiaMapperEntity::tecModel);
    }

    @Override
    public Mono<TecnologiaModel> findByName(String name) {
        return ir2TecnologiaRepository.findByName(name)
                .map(iTecnologiaMapperEntity::tecModel)
                .switchIfEmpty(Mono.empty());
    }
}
