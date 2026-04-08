package com.fatec.vendas.forms;

import com.fatec.vendas.models.Compra;
import com.fatec.vendas.models.CompraProduto;
import com.fatec.vendas.models.CompraProdutoId;
import com.fatec.vendas.models.Produto;
import com.fatec.vendas.repository.CompraRepository;
import com.fatec.vendas.repository.ProdutoRepository;

public class CompraProdutoForm {

    private Integer codcompra;
    private Integer codproduto;
    private Integer quantidade;
    private Double valorcp;

    public Integer getCodcompra() {
        return codcompra;
    }

    public void setCodcompra(Integer codcompra) {
        this.codcompra = codcompra;
    }

    public Integer getCodproduto() {
        return codproduto;
    }

    public void setCodproduto(Integer codproduto) {
        this.codproduto = codproduto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Double getValorcp() {
        return valorcp;
    }

    public void setValorcp(Double valorcp) {
        this.valorcp = valorcp;
    }

    public CompraProduto converter(CompraRepository compraRepository, ProdutoRepository produtoRepository) {
        Compra compra = compraRepository.findById(codcompra)
                .orElseThrow(() -> new IllegalArgumentException("Compra nao encontrada"));
        Produto produto = produtoRepository.findById(codproduto)
                .orElseThrow(() -> new IllegalArgumentException("Produto nao encontrado"));
        CompraProdutoId id = new CompraProdutoId(codcompra, codproduto);

        return new CompraProduto(id, compra, produto, quantidade, valorcp);
    }
}
