package com.fatec.vendas.controller;

import com.fatec.vendas.models.Cep;
import com.fatec.vendas.services.CepService;

import jakarta.transaction.Transactional;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ceps")
public class CepController {
    private final CepService cepService;

    public CepController(CepService cepService) {
        this.cepService = cepService;
    }

    @GetMapping
    public List<Cep> getAllCeps() {
        return cepService.getAllCeps();
    }

    @GetMapping("/{id}")
    public Cep getCepById(@PathVariable Integer id) {
        return cepService.CepId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaCepId(@PathVariable Integer id) {
        cepService.apagaCepId(id);
    }

    @PostMapping("")
    public Cep postCep(@RequestBody Cep cep) {
        return cepService.salvaCep(cep);
    }

    @PutMapping("/{id}")
    @Transactional
    public Cep putCep(@PathVariable Integer id, @RequestBody Cep cep) {
        return cepService.atualizaCep(id, cep);
    }
}
