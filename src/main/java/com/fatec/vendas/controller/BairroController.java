package com.fatec.vendas.controller;

import com.fatec.vendas.models.Bairro;
import com.fatec.vendas.services.BairroService;
import org.springframework.web.bind.annotation.*;

import jakarta.transaction.Transactional;

import java.util.List;

@RestController
@RequestMapping("/bairros")
public class BairroController {
    private final BairroService bairroService;

    public BairroController(BairroService bairroService) {
        this.bairroService = bairroService;
    }

    @GetMapping
    public List<Bairro> getAllBairros() {
        return bairroService.getAllBairros();
    }

    @GetMapping("/{id}")
    public Bairro getBairroById(@PathVariable Integer id) {
        return bairroService.BairroId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaBairroId(@PathVariable Integer id) {
        bairroService.apagaBairroId(id);
    }

    @PostMapping("")
    public Bairro postBairro(@RequestBody Bairro bairro) {
        return bairroService.salvaBairro(bairro);
    }

    @PutMapping("/{id}")
    @Transactional
    public Bairro putBairro(@PathVariable Integer id, @RequestBody Bairro bairro) {
        return bairroService.atualizaBairro(id, bairro);
    }
}
