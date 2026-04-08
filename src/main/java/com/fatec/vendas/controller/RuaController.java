package com.fatec.vendas.controller;

import com.fatec.vendas.models.Rua;
import org.springframework.web.bind.annotation.*;

import com.fatec.vendas.services.RuaService;

import jakarta.transaction.Transactional;

import java.util.List;

@RestController
@RequestMapping("/ruas")
public class RuaController {
    private final RuaService ruaService;

    public RuaController(RuaService ruaService) {
        this.ruaService = ruaService;
    }

    @GetMapping
    public List<Rua> getAllRuas(){
        return ruaService.getAllRuas();
    }

    @GetMapping("/{id}")
    public Rua getRuaById(@PathVariable Integer id){
        return ruaService.RuaId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaRuaId(@PathVariable Integer id){
        ruaService.apagaRuaId(id);
    }

    @PostMapping("")
    public Rua postRua(@RequestBody Rua rua){
        return ruaService.salvaRua(rua);
    }

    @PutMapping("/{id}")
    @Transactional
    public Rua putRua(@PathVariable Integer id, @RequestBody Rua rua){
        return ruaService.atualizaRua(id, rua);
    }
    }
