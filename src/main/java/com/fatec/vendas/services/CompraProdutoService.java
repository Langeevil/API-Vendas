package com.fatec.vendas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.vendas.forms.CompraProdutoForm;
import com.fatec.vendas.models.CompraProduto;
import com.fatec.vendas.models.CompraProdutoId;
import com.fatec.vendas.repository.CompraRepository;
import com.fatec.vendas.repository.CompraProdutoRepository;
import com.fatec.vendas.repository.ProdutoRepository;

@Service
public class CompraProdutoService {
    @Autowired
    private CompraProdutoRepository compraProdutoRepository;

    @Autowired
    private CompraRepository compraRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    CompraProdutoService(CompraProdutoRepository compraProdutoRepository){
        this.compraProdutoRepository = compraProdutoRepository;
    }

    public List<CompraProduto> getAllCompraProdutos(){
        return compraProdutoRepository.findAll();
    }

    public CompraProduto CompraProdutoId(CompraProdutoId id){
        return compraProdutoRepository.findById(id).get();
    }
    
    public void apagaCompraProdutoId(CompraProdutoId id){
        compraProdutoRepository.deleteById(id);
    }

    public CompraProduto salvaCompraProduto(CompraProdutoForm compraProdutoForm){
        CompraProduto compraProduto = compraProdutoForm.converter(compraRepository, produtoRepository);
        return compraProdutoRepository.save(compraProduto);
    }

    public CompraProduto atualizaCompraProduto(CompraProdutoId id, CompraProdutoForm compraProdutoForm){
        CompraProduto compraProduto = compraProdutoForm.converter(compraRepository, produtoRepository);
        compraProduto.setId(id);
        return compraProdutoRepository.save(compraProduto);
    }

}
