package com.portifolio.imobiliaria.repository;

import com.portifolio.imobiliaria.entity.Imovel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ImovelRepository extends JpaRepository<Imovel, UUID> {
}