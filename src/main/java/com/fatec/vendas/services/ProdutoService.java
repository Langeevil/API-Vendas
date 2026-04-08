package com.fatec.vendas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.vendas.forms.ProdutoForm;
import com.fatec.vendas.models.Produto;
import com.fatec.vendas.repository.FornecedorRepository;
import com.fatec.vendas.repository.MarcaRepository;
import com.fatec.vendas.repository.ProdutoRepository;
import com.fatec.vendas.repository.TipoRepository;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private TipoRepository tipoRepository;

    @Autowired
    private MarcaRepository marcaRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    ProdutoService(ProdutoRepository produtoRepository){
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> getAllProdutos(){
        return produtoRepository.findAll();
    }

    public Produto ProdutoId(Integer id){
        return produtoRepository.findById(id).get();
    }
    
    public void apagaProdutoId(Integer id){
        produtoRepository.deleteById(id);
    }

    public Produto salvaProduto(ProdutoForm produtoForm){
        Produto produto = produtoForm.converter(tipoRepository, marcaRepository, fornecedorRepository);
        return produtoRepository.save(produto);
    }

    public Produto atualizaProduto(Integer id, ProdutoForm produtoForm){
        Produto produto = produtoForm.converter(tipoRepository, marcaRepository, fornecedorRepository);
        produto.setCodproduto(id);
        return produtoRepository.save(produto);
    }

}
