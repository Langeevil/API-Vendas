package com.fatec.vendas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.vendas.models.Tipo;
import com.fatec.vendas.services.TipoService;

import jakarta.transaction.Transactional;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/tipos")
public class TipoController {

    private final TipoService tipoService;

    public TipoController(TipoService tipoService){
        this.tipoService = tipoService;
    }

    @GetMapping
    public List<Tipo> getAllTipos(){
        return tipoService.getAllTipos();
    }

    @GetMapping("/{id}")
    public Tipo getTipoById(@PathVariable Integer id){
        return tipoService.TipoId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaTipoId(@PathVariable Integer id){
        tipoService.apagaTipoId(id);
    }

    @PostMapping("")
    public Tipo postTipo(@RequestBody Tipo tipo) {
        return tipoService.salvaTipo(tipo);
    }

    @PutMapping("/{id}")
    @Transactional
    public Tipo putTipo(@PathVariable Integer id, @RequestBody Tipo tipo) {
        return tipoService.atualizaTipo(id, tipo);
    }
}
