package com.portifolio.imobiliaria.service;

import com.portifolio.imobiliaria.dto.ImovelRequestDTO;
import com.portifolio.imobiliaria.entity.Imovel;
import com.portifolio.imobiliaria.repository.ImovelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ImovelService {

    private final ImovelRepository repository;

    public Imovel criar(ImovelRequestDTO dto) {
        Imovel imovel = new Imovel();

        imovel.setTitulo(dto.titulo());
        imovel.setDescricao(dto.descricao());
        imovel.setPreco(dto.preco());
        imovel.setCidade(dto.cidade());

        return repository.save(imovel);
    }
}
