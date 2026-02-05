package com.example.tecnologias.infra.input.controller.capa;

import com.example.tecnologias.domain.model.capa.TecnologiaSummary;
import com.example.tecnologias.domain.ports.in.ICreateTecnologiaUseCase;
import com.example.tecnologias.domain.ports.in.capa.IListTecnologiaUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/api/tecnologia")
@RequiredArgsConstructor

public class ListTecnologiaController {

    private final ICreateTecnologiaUseCase iCreateTecnologiaUseCase;
    private final IListTecnologiaUseCase iListTecnologiaUseCase;

    @PostMapping("/by-ids")
    public Flux<TecnologiaSummary> findByIds(@RequestBody List<Long> ids){
        return iListTecnologiaUseCase.findByIds(ids);
    }

}
