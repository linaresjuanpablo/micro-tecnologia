package com.example.tecnologias.application.useCase;

import com.example.tecnologias.application.usecases.capa.ListTecnologiaUseCase;
import com.example.tecnologias.domain.model.TecnologiaModel;
import com.example.tecnologias.domain.ports.out.capa.IListTecnologiaRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class ListTecnologiaUseCaseTest {

    private IListTecnologiaRepositoryPort repository;
    private ListTecnologiaUseCase useCase;

    @BeforeEach
    void setUp(){
        repository = Mockito.mock(IListTecnologiaRepositoryPort.class);
        useCase = new ListTecnologiaUseCase(repository);
    }

    @Test
    void findByIds_success() {
        // Simulamos que el repositorio devuelve dos tecnologías
        var tech1 = new TecnologiaModel(1L, "Java", "Lenguaje Backend");
        var tech2 = new TecnologiaModel(2L, "Python", "Lenguaje backend");

        when(repository.findAllByIds(anyList()))
                .thenReturn(Flux.just(tech1, tech2
                ));

        StepVerifier.create(useCase.findByIds(List.of(1L, 2L)))
                .expectNextMatches(t -> t.getId().equals(1L) && t.getName().equals("Java"))
                .expectNextMatches(t -> t.getId().equals(2L) && t.getName().equals("Python"))
                .verifyComplete();

        verify(repository).findAllByIds(anyList());
    }

    @Test
    void findByIds_emptyResult() {
        when(repository.findAllByIds(anyList())).thenReturn(Flux.empty());

        StepVerifier.create(useCase.findByIds(List.of(99L)))
                .verifyComplete(); // No devuelve nada

        verify(repository).findAllByIds(anyList());
    }

    @Test
    void findByIds_error() {
        when(repository.findAllByIds(anyList()))
                .thenReturn(Flux.error(new RuntimeException("DB down")));

        StepVerifier.create(useCase.findByIds(List.of(1L)))
                .expectError(RuntimeException.class)
                .verify();

        verify(repository).findAllByIds(anyList());
    }
}
