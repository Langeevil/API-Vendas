package com.fatec.vendas.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Tipo {
    // codtipo, nometipo
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer codtipo;

    @Column(nullable = false, unique = true)
    private String nometipo;

    public Integer getCodtipo() {
        return codtipo;
    }

    public void setCodtipo(Integer codtipo) {
        this.codtipo = codtipo;
    }

    public String getNometipo() {
        return nometipo;
    }

    public void setNometipo(String nometipo) {
        this.nometipo = nometipo;
    }

    public Tipo() {
    }

    public Tipo(Integer codtipo, String nometipo) {
        this.codtipo = codtipo;
        this.nometipo = nometipo;
    }

}
