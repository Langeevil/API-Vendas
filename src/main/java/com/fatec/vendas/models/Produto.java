package com.fatec.vendas.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Produto {
    // codproduto, nomeproduto, codtipofk, codmarcafk, quantidade, valor, codfornecedorfk
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer codproduto;

    @Column(nullable = false)
    private String nomeproduto;

    @ManyToOne
    @JoinColumn(name = "codtipo", nullable = false, foreignKey = @ForeignKey(name = "fk_produto_tipo"))
    private Tipo tipo;

    @ManyToOne
    @JoinColumn(name = "codmarca", nullable = false, foreignKey = @ForeignKey(name = "fk_produto_marca"))
    private Marca marca;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false)
    private Double valor;

    @ManyToOne
    @JoinColumn(name = "codfornecedor", nullable = false, foreignKey = @ForeignKey(name = "fk_produto_fornecedor"))
    private Fornecedor fornecedor;

    public Integer getCodproduto() {
        return codproduto;
    }

    public void setCodproduto(Integer codproduto) {
        this.codproduto = codproduto;
    }

    public String getNomeproduto() {
        return nomeproduto;
    }

    public void setNomeproduto(String nomeproduto) {
        this.nomeproduto = nomeproduto;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }

    public Produto() {
    }

    public Produto(Integer codproduto, String nomeproduto, Tipo tipo, Marca marca, Integer quantidade, Double valor, Fornecedor fornecedor) {
        this.codproduto = codproduto;
        this.nomeproduto = nomeproduto;
        this.tipo = tipo;
        this.marca = marca;
        this.quantidade = quantidade;
        this.valor = valor;
        this.fornecedor = fornecedor;
    }

}
