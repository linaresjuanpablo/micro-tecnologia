package com.example.tecnologias.infra.output.r2dbc.mapper;

import com.example.tecnologias.domain.model.TecnologiaModel;
import com.example.tecnologias.infra.output.r2dbc.entity.R2TecnologiaEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")

public interface ITecnologiaMapperEntity {

    R2TecnologiaEntity r2Entity(TecnologiaModel tecnologiaModel);

    TecnologiaModel tecModel(R2TecnologiaEntity r2TecnologiaEntity);
}
