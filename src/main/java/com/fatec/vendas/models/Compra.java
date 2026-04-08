package com.fatec.vendas.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;

@Entity
public class Compra {
    // codcompra, datacompra, codclientefk
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer codcompra;

    @Column(nullable = false)
    private LocalDate datacompra;

    @ManyToOne
    @JoinColumn(name = "codcliente", nullable = false, foreignKey = @ForeignKey(name = "fk_compra_cliente"))
    private Cliente cliente;

    public Integer getCodcompra() {
        return codcompra;
    }

    public void setCodcompra(Integer codcompra) {
        this.codcompra = codcompra;
    }

    public LocalDate getDatacompra() {
        return datacompra;
    }

    public void setDatacompra(LocalDate datacompra) {
        this.datacompra = datacompra;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Compra() {
    }

    public Compra(Integer codcompra, LocalDate datacompra, Cliente cliente) {
        this.codcompra = codcompra;
        this.datacompra = datacompra;
        this.cliente = cliente;
    }

}
