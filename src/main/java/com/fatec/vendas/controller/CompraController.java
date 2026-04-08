package com.fatec.vendas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.vendas.forms.CompraForm;
import com.fatec.vendas.models.Compra;
import com.fatec.vendas.services.CompraService;

import jakarta.transaction.Transactional;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/compras")
public class CompraController {

    private final CompraService compraService;

    public CompraController(CompraService compraService){
        this.compraService = compraService;
    }

    @GetMapping
    public List<Compra> getAllCompras(){
        return compraService.getAllCompras();
    }

    @GetMapping("/{id}")
    public Compra getCompraById(@PathVariable Integer id){
        return compraService.CompraId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaCompraId(@PathVariable Integer id){
        compraService.apagaCompraId(id);
    }

    @PostMapping("")
    public Compra postCompra(@RequestBody CompraForm compraForm) {
        return compraService.salvaCompra(compraForm);
    }

    @PutMapping("/{id}")
    @Transactional
    public Compra putCompra(@PathVariable Integer id, @RequestBody CompraForm compraForm) {
        return compraService.atualizaCompra(id, compraForm);
    }
}
