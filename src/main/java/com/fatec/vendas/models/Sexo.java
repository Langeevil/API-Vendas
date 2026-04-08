package com.fatec.vendas.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Sexo {
    // codsexo, nomesexo
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer codsexo;

    @Column(nullable = false, unique = true)
    private String nomesexo;

    public Integer getCodsexo() {
        return codsexo;
    }

    public void setCodsexo(Integer codsexo) {
        this.codsexo = codsexo;
    }

    public String getNomesexo() {
        return nomesexo;
    }

    public void setNomesexo(String nomesexo) {
        this.nomesexo = nomesexo;
    }
    
    public Sexo() {
    }

    public Sexo(Integer codsexo, String nomesexo) {
        this.codsexo = codsexo;
        this.nomesexo = nomesexo;
    }

    
}
