package com.fatec.vendas.models;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class CompraProdutoId implements Serializable {
    private Integer codcompra;
    private Integer codproduto;

    public CompraProdutoId() {
    }

    public CompraProdutoId(Integer codcompra, Integer codproduto) {
        this.codcompra = codcompra;
        this.codproduto = codproduto;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CompraProdutoId that = (CompraProdutoId) o;
        return Objects.equals(codcompra, that.codcompra) &&
                Objects.equals(codproduto, that.codproduto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codcompra, codproduto);
    }
}
