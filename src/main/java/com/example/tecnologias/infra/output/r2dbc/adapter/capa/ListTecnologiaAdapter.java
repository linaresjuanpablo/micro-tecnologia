package com.example.tecnologias.infra.output.r2dbc.adapter.capa;

import com.example.tecnologias.domain.model.TecnologiaModel;
import com.example.tecnologias.domain.ports.out.ITecnologiaRepositoryPort;
import com.example.tecnologias.domain.ports.out.capa.IListTecnologiaRepositoryPort;
import com.example.tecnologias.infra.output.r2dbc.mapper.ITecnologiaMapperEntity;
import com.example.tecnologias.infra.output.r2dbc.repository.capa.IR2ListTecnologiaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ListTecnologiaAdapter implements IListTecnologiaRepositoryPort {


    private final IR2ListTecnologiaRepository ir2ListTecnologiaRepository;
    private final ITecnologiaMapperEntity iTecnologiaMapperEntity;


    @Override
    public Flux<TecnologiaModel> findAllByIds(List<Long> ids) {
        return ir2ListTecnologiaRepository.findAllById(ids)
                .map(iTecnologiaMapperEntity::tecModel);
    }
}
