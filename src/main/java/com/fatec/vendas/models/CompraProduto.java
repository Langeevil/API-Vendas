package com.fatec.vendas.models;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;

@Entity
public class CompraProduto {
    // #(codcomprafk, codprodutofk), quantidade, valorcp
    @EmbeddedId
    private CompraProdutoId id;

    @ManyToOne
    @MapsId("codcompra")
    @JoinColumn(name = "codcompra", nullable = false, foreignKey = @ForeignKey(name = "fk_compraproduto_compra"))
    private Compra compra;

    @ManyToOne
    @MapsId("codproduto")
    @JoinColumn(name = "codproduto", nullable = false, foreignKey = @ForeignKey(name = "fk_compraproduto_produto"))
    private Produto produto;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false)
    private Double valorcp;

    public CompraProdutoId getId() {
        return id;
    }

    public void setId(CompraProdutoId id) {
        this.id = id;
    }

    public Compra getCompra() {
        return compra;
    }

    public void setCompra(Compra compra) {
        this.compra = compra;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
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

    public CompraProduto() {
    }

    public CompraProduto(CompraProdutoId id, Compra compra, Produto produto, Integer quantidade, Double valorcp) {
        this.id = id;
        this.compra = compra;
        this.produto = produto;
        this.quantidade = quantidade;
        this.valorcp = valorcp;
    }

}
