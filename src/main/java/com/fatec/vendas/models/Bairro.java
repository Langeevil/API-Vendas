package com.fatec.vendas.models;

import jakarta.persistence.*;

@Entity
public class Bairro {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer codbairro;

    @Column(nullable = false, unique = true)
    private String nomebairro;

    public Integer getCodbairro() {
        return codbairro;
    }

    public void setCodbairro(Integer codbairro) {
        this.codbairro = codbairro;
    }

    public String getNomebairro() {
        return nomebairro;
    }

    public void setNomebairro(String nomebairro) {
        this.nomebairro = nomebairro;
    }

    public Bairro() {
    }

    public Bairro(Integer codbairro, String nomebairro) {
        this.codbairro = codbairro;
        this.nomebairro = nomebairro;
    }

}
