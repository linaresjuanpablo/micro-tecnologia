package com.example.tecnologias.application.useCase;

import com.example.tecnologias.application.usecases.TecnologiaUseCase;
import com.example.tecnologias.domain.exception.DataAccessException;
import com.example.tecnologias.domain.exception.DuplicateResourceException;
import com.example.tecnologias.domain.model.TecnologiaModel;
import com.example.tecnologias.domain.ports.out.ITecnologiaRepositoryPort;
import com.example.tecnologias.domain.exception.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;


import java.util.stream.Stream;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class TecnologiaUseCaseTest {

    private ITecnologiaRepositoryPort repository;
    private TecnologiaUseCase useCase;

    @BeforeEach
    void setUp(){
        repository = Mockito.mock(ITecnologiaRepositoryPort.class);
        useCase = new TecnologiaUseCase(repository);
    }

    @Test
    @DisplayName("Debe crear tecnologia correctamente y convertir a mayúsculas")
    void createtecnologia_success(){
        TecnologiaModel model = new TecnologiaModel(null, "Java", "Lenguaje backend");


        when(repository.findByName(anyString())).thenReturn(Mono.empty());
        when(repository.save(any(TecnologiaModel.class)))
                .thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));

        StepVerifier.create(useCase.createTecnologia(model))
                .expectNextMatches(t -> t.getName().equals("JAVA") && t.getDescription().equals("LENGUAJE BACKEND"))
                .verifyComplete();

        verify(repository).save(any(TecnologiaModel.class));
    }

    @ParameterizedTest
    @MethodSource("invalidModelsProvider")
    @DisplayName("Debe lanzar ValidationException cuando los datos son inválidos")
    void createTecnologia_invalidInputs(TecnologiaModel model) {

        StepVerifier.create(useCase.createTecnologia(model))
                .expectError(ValidationException.class)
                .verify();

        verify(repository, never()).save(any());
    }

    private static Stream<Arguments> invalidModelsProvider() {
        return Stream.of(

                // Nombre null
                Arguments.of(new TecnologiaModel(null, null, "Desc")),

                // Nombre mayor a 50 caracteres
                Arguments.of(new TecnologiaModel(null, "A".repeat(51), "Desc")),

                // Descripción null
                Arguments.of(new TecnologiaModel(null, "Java", null)),

                // Descripción vacía
                Arguments.of(new TecnologiaModel(null, "Java", "")),

                // Descripción mayor a 90 caracteres
                Arguments.of(new TecnologiaModel(null, "Java", "A".repeat(91)))
        );
    }

    @Test
    @DisplayName("Debe lanzar DuplicateResourceException si ya existe")
    void createTecnologia_duplicateName() {

        TecnologiaModel model = new TecnologiaModel(null, "Go", "Lenguaje rapido");

        when(repository.findByName("Go"))
                .thenReturn(Mono.just(model));

        StepVerifier.create(useCase.createTecnologia(model))
                .expectError(DuplicateResourceException.class)
                .verify();

        verify(repository, never()).save(any());
    }

    @Test
    @DisplayName("Debe lanzar DataAccessException si ocurre error en persistencia")
    void createTecnologia_dataAccessError() {

        TecnologiaModel model = new TecnologiaModel(null, "Rust", "Seguro");

        when(repository.findByName("Rust")).thenReturn(Mono.empty());
        when(repository.save(any(TecnologiaModel.class)))
                .thenReturn(Mono.error(new RuntimeException("DB down")));

        StepVerifier.create(useCase.createTecnologia(model))
                .expectError(DataAccessException.class)
                .verify();
    }

}
