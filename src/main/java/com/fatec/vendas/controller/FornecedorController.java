package com.fatec.vendas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.vendas.forms.FornecedorForm;
import com.fatec.vendas.models.Fornecedor;
import com.fatec.vendas.services.FornecedorService;

import jakarta.transaction.Transactional;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {

    private final FornecedorService fornecedorService;

    public FornecedorController(FornecedorService fornecedorService){
        this.fornecedorService = fornecedorService;
    }

    @GetMapping
    public List<Fornecedor> getAllFornecedores(){
        return fornecedorService.getAllFornecedores();
    }

    @GetMapping("/{id}")
    public Fornecedor getFornecedorById(@PathVariable Integer id){
        return fornecedorService.FornecedorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaFornecedorId(@PathVariable Integer id){
        fornecedorService.apagaFornecedorId(id);
    }

    @PostMapping("")
    public Fornecedor postFornecedor(@RequestBody FornecedorForm fornecedorForm) {
        return fornecedorService.salvaFornecedor(fornecedorForm);
    }

    @PutMapping("/{id}")
    @Transactional
    public Fornecedor putFornecedor(@PathVariable Integer id, @RequestBody FornecedorForm fornecedorForm) {
        return fornecedorService.atualizaFornecedor(id, fornecedorForm);
    }
}
