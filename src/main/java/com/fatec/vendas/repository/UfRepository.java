package com.fatec.vendas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fatec.vendas.models.Uf;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UfRepository extends JpaRepository<Uf, Integer> {
    Uf findByNomeuf(String nomeuf);

    Uf findBySiglauf(String siglauf);

    List<Uf> findByNomeufContaining(String nomeuf);

    Uf findByNomeufAndSiglauf(String nomeuf, String siglauf);

    List<Uf> findByCodufLessThanOrderByNomeuf(Integer coduf);

    @Query("select coduf, nomeuf, siglauf from Uf where nomeuf like %:nomeuf%")
    List<Uf> buscarUfsPorNome(String nome);

    List<Uf> findByCodufBetween(Integer coduf1, Integer coduf2);


}
