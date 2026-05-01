package com.portifolio.imobiliaria.controller;

import com.portifolio.imobiliaria.dto.ImovelRequestDTO;
import com.portifolio.imobiliaria.entity.Imovel;
import com.portifolio.imobiliaria.service.ImovelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/imoveis")
@RequiredArgsConstructor
public class ImovelController {

    private final ImovelService service;

    @PostMapping
    public Imovel criar(@RequestBody @Valid ImovelRequestDTO dto) {
        return service.criar(dto);
    }
}
