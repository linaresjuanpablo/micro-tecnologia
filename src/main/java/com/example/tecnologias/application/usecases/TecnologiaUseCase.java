package com.example.tecnologias.application.usecases;

import com.example.tecnologias.domain.exception.DataAccessException;
import com.example.tecnologias.domain.exception.DuplicateResourceException;
import com.example.tecnologias.domain.exception.ValidationException;
import com.example.tecnologias.domain.model.TecnologiaModel;
import com.example.tecnologias.domain.ports.in.ICreateTecnologiaUseCase;
import com.example.tecnologias.domain.ports.out.ITecnologiaRepositoryPort;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
@Slf4j

public class TecnologiaUseCase implements ICreateTecnologiaUseCase {

    private final ITecnologiaRepositoryPort iTecnologiaRepositoryPort;

    private static final Integer NAME_MAX_LENGTH = 50;
    private static final Integer DESCRI_MAX_LENGTH = 90;
    private static final String ERR_TECNOLOGIA_EXISTS = "ERR_TECNOLOGIA_EXISTS";
    private static final String ERR_NAME_INVALID = "ERR_NAME_INVALID";
    private static final String ERR_DESCRI_INVALID = "ERR_DESCRI_INVALID";

    @Override
    public Mono<TecnologiaModel> createTecnologia(TecnologiaModel tecnologiaModel) {
        return validateTec(tecnologiaModel)
                .map(t->{
                    t.setName(t.getName().toUpperCase());
                    t.setDescription(t.getDescription().toUpperCase());
                    return t;
                })
                .flatMap(iTecnologiaRepositoryPort::save)
                .onErrorResume(e->{
                    if (e instanceof ValidationException || e instanceof DuplicateResourceException){
                        return Mono.error(e);
                    }
                    log.error("Error en el proceso de guardar un tecnologia: {}", e.getMessage());
                    return Mono.error(new DataAccessException(ERR_TECNOLOGIA_EXISTS, "Error registrando tecnologia:" + e.getMessage()));
                });

    }

    public Mono<TecnologiaModel>validateTec(TecnologiaModel tecnologiaModel){
        if (tecnologiaModel.getName() == null
                || tecnologiaModel.getName().length() > NAME_MAX_LENGTH){
            return Mono.error(new ValidationException(ERR_NAME_INVALID, "El nombre de la tecnologia es invalido"));
        }
        if (tecnologiaModel.getDescription() == null
                || tecnologiaModel.getDescription().isEmpty()
                || tecnologiaModel.getDescription().length() > DESCRI_MAX_LENGTH){
            return Mono.error(new ValidationException(ERR_DESCRI_INVALID, "La descripcion excede el tamaño"));
        }
        return iTecnologiaRepositoryPort.findByName(tecnologiaModel.getName())
                .flatMap(existing -> {
                    log.warn("ya existe la tecnologia con el nombre: {}", tecnologiaModel.getName());
                    return Mono.<TecnologiaModel>error(
                            new DuplicateResourceException(ERR_TECNOLOGIA_EXISTS, "Una tecnologia con ese nombre ya existe"));
                })
                .switchIfEmpty(Mono.just(tecnologiaModel));

    }

}
