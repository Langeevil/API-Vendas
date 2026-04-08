package com.fatec.vendas.models;

import jakarta.persistence.*;

@Entity
public class Cep {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer codcep;

    @Column(nullable = false, unique = true)
    private String numerocep;

    public Integer getCodcep() {
        return codcep;
    }

    public void setCodcep(Integer codcep) {
        this.codcep = codcep;
    }

    public String getNumeroCep() {
        return numerocep;
    }

    public void setNumerocep(String numerocep) {
        this.numerocep = numerocep;
    }

    public Cep() {
    }

    public Cep(Integer codcep, String numerocep) {
        this.codcep = codcep;
        this.numerocep = numerocep;
    }
}
