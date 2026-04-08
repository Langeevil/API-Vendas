package com.fatec.vendas.models;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Uf {
    // coduf, nomeuf, siglauf
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer coduf;

    @Column(nullable = false, unique = true)
    private String nomeuf;

    @Column(nullable = false, unique = true, length = 2)
    private String siglauf;

    @OneToMany(mappedBy = "uf")
    private List<Cidade> cidades;

    public Integer getCoduf() {
        return coduf;
    }

    public void setCoduf(Integer coduf) {
        this.coduf = coduf;
    }

    public String getNomeuf() {
        return nomeuf;
    }

    public void setNomeuf(String nomeuf) {
        this.nomeuf = nomeuf;
    }

    public String getSiglauf() {
        return siglauf;
    }

    public void setSiglauf(String siglauf) {
        this.siglauf = siglauf;
    }

    public Uf() {
    }

    public Uf(Integer coduf, String nomeuf, String siglauf) {
        this.coduf = coduf;
        this.nomeuf = nomeuf;
        this.siglauf = siglauf;
    }

}
