package com.fatec.vendas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.vendas.models.Uf;
import com.fatec.vendas.services.UfService;

import jakarta.transaction.Transactional;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/ufs")
public class UfController {

    private final UfService ufService;

    public UfController(UfService ufService){
        this.ufService = ufService;
    }

    @GetMapping
    public List<Uf> getAllUfs(){
        return ufService.getAllUfs();
    }

    @GetMapping("/{id}")
    public Uf getUfById(@PathVariable Integer id){
        return ufService.UfId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaUfId(@PathVariable Integer id){
        ufService.apagaUfId(id);
    }

    @PostMapping("")
    public Uf postUf(@RequestBody Uf uf) {
        return ufService.salvaUf(uf);
    }

    @PutMapping("/{id}")
    @Transactional
    public Uf putUf(@PathVariable Integer id, @RequestBody Uf uf) {
        return ufService.atualizaUf(id, uf);
    }
}
