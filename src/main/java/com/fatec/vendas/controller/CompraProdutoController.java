package com.fatec.vendas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.vendas.forms.CompraProdutoForm;
import com.fatec.vendas.models.CompraProduto;
import com.fatec.vendas.models.CompraProdutoId;
import com.fatec.vendas.services.CompraProdutoService;

import jakarta.transaction.Transactional;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/compras-produtos")
public class CompraProdutoController {

    private final CompraProdutoService compraProdutoService;

    public CompraProdutoController(CompraProdutoService compraProdutoService) {
        this.compraProdutoService = compraProdutoService;
    }

    @GetMapping
    public List<CompraProduto> getAllCompraProdutos() {
        return compraProdutoService.getAllCompraProdutos();
    }

    @GetMapping("/{codcompra}/{codproduto}")
    public CompraProduto getCompraProdutoById(@PathVariable Integer codcompra, @PathVariable Integer codproduto) {
        return compraProdutoService.CompraProdutoId(new CompraProdutoId(codcompra, codproduto));
    }

    @DeleteMapping("/{codcompra}/{codproduto}")
    public void deletaCompraProdutoId(@PathVariable Integer codcompra, @PathVariable Integer codproduto) {
        compraProdutoService.apagaCompraProdutoId(new CompraProdutoId(codcompra, codproduto));
    }

    @PostMapping("")
    public CompraProduto postCompraProduto(@RequestBody CompraProdutoForm compraProdutoForm) {
        return compraProdutoService.salvaCompraProduto(compraProdutoForm);
    }

    @PutMapping("/{codcompra}/{codproduto}")
    @Transactional
    public CompraProduto putCompraProduto(@PathVariable Integer codcompra, @PathVariable Integer codproduto,
            @RequestBody CompraProdutoForm compraProdutoForm) {
        return compraProdutoService.atualizaCompraProduto(new CompraProdutoId(codcompra, codproduto), compraProdutoForm);
    }
}
