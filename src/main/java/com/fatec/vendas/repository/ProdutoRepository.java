package com.fatec.vendas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fatec.vendas.models.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Integer>{

}
