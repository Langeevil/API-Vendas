package com.fatec.vendas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.vendas.forms.ProdutoForm;
import com.fatec.vendas.models.Produto;
import com.fatec.vendas.services.ProdutoService;

import jakarta.transaction.Transactional;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService){
        this.produtoService = produtoService;
    }

    @GetMapping
    public List<Produto> getAllProdutos(){
        return produtoService.getAllProdutos();
    }

    @GetMapping("/{id}")
    public Produto getProdutoById(@PathVariable Integer id){
        return produtoService.ProdutoId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaProdutoId(@PathVariable Integer id){
        produtoService.apagaProdutoId(id);
    }

    @PostMapping("")
    public Produto postProduto(@RequestBody ProdutoForm produtoForm) {
        return produtoService.salvaProduto(produtoForm);
    }

    @PutMapping("/{id}")
    @Transactional
    public Produto putProduto(@PathVariable Integer id, @RequestBody ProdutoForm produtoForm) {
        return produtoService.atualizaProduto(id, produtoForm);
    }
}
