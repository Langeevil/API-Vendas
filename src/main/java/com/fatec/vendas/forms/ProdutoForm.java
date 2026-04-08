package com.fatec.vendas.forms;

import com.fatec.vendas.models.Fornecedor;
import com.fatec.vendas.models.Marca;
import com.fatec.vendas.models.Produto;
import com.fatec.vendas.models.Tipo;
import com.fatec.vendas.repository.FornecedorRepository;
import com.fatec.vendas.repository.MarcaRepository;
import com.fatec.vendas.repository.TipoRepository;

public class ProdutoForm {

    private String nomeproduto;
    private Integer codtipo;
    private Integer codmarca;
    private Integer quantidade;
    private Double valor;
    private Integer codfornecedor;

    public String getNomeproduto() {
        return nomeproduto;
    }

    public void setNomeproduto(String nomeproduto) {
        this.nomeproduto = nomeproduto;
    }

    public Integer getCodtipo() {
        return codtipo;
    }

    public void setCodtipo(Integer codtipo) {
        this.codtipo = codtipo;
    }

    public Integer getCodmarca() {
        return codmarca;
    }

    public void setCodmarca(Integer codmarca) {
        this.codmarca = codmarca;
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

    public Integer getCodfornecedor() {
        return codfornecedor;
    }

    public void setCodfornecedor(Integer codfornecedor) {
        this.codfornecedor = codfornecedor;
    }

    public Produto converter(
            TipoRepository tipoRepository,
            MarcaRepository marcaRepository,
            FornecedorRepository fornecedorRepository) {
        Tipo tipo = tipoRepository.findById(codtipo)
                .orElseThrow(() -> new IllegalArgumentException("Tipo nao encontrado"));
        Marca marca = marcaRepository.findById(codmarca)
                .orElseThrow(() -> new IllegalArgumentException("Marca nao encontrada"));
        Fornecedor fornecedor = fornecedorRepository.findById(codfornecedor)
                .orElseThrow(() -> new IllegalArgumentException("Fornecedor nao encontrado"));

        return new Produto(null, nomeproduto, tipo, marca, quantidade, valor, fornecedor);
    }
}
