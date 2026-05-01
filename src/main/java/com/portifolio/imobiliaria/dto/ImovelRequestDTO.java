package com.portifolio.imobiliaria.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ImovelRequestDTO(

        @NotBlank(message = "Título obrigatório")
        String titulo,

        String descricao,

        @NotNull(message = "Preço obrigatório")
        Double preco,

        @NotBlank(message = "Cidade obrigatória")
        String cidade
) {}