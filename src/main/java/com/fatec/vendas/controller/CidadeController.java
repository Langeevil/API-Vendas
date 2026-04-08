package com.fatec.vendas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.vendas.forms.CidadeForm;
import com.fatec.vendas.models.Cidade;
import com.fatec.vendas.services.CidadeService;

import jakarta.transaction.Transactional;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/cidades")
public class CidadeController {

    private final CidadeService cidadeService;

    public CidadeController(CidadeService cidadeService){
        this.cidadeService = cidadeService;
    }

    @GetMapping
    public List<Cidade> getAllCidades(){
        return cidadeService.getAllCidades();
    }

    @GetMapping("/{id}")
    public Cidade getCidadeById(@PathVariable Integer id){
        return cidadeService.CidadeId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaCidadeId(@PathVariable Integer id){
        cidadeService.apagaCidadeId(id);
    }

    @PostMapping("")
    public Cidade postCidade(@RequestBody CidadeForm cidadeForm) {
        return cidadeService.salvaCidade(cidadeForm);
    }

    @PutMapping("/{id}")
    @Transactional
    public Cidade putCidade(@PathVariable Integer id, @RequestBody CidadeForm cidadeForm) {
        return cidadeService.atualizaCidade(id, cidadeForm);
    }
}
