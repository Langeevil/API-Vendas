package com.fatec.vendas.repository;

import com.fatec.vendas.models.Cep;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CepRepository extends JpaRepository<Cep, Integer> {
}
