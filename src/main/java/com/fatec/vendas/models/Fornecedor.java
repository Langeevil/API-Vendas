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
public class Fornecedor {
    // codfornecedor, nomefornecedor, codruafk, codbairrofk, codcepfk, codcidadefk, telefonefornecedor, emailfornecedor
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer codfornecedor;

    @Column(nullable = false, unique = true)
    private String nomefornecedor;

    @ManyToOne
    @JoinColumn(name = "codrua", nullable = false, foreignKey = @ForeignKey(name = "fk_fornecedor_rua"))
    private Rua rua;

    @ManyToOne
    @JoinColumn(name = "codbairro", nullable = false, foreignKey = @ForeignKey(name = "fk_fornecedor_bairro"))
    private Bairro bairro;

    @ManyToOne
    @JoinColumn(name = "codcep", nullable = false, foreignKey = @ForeignKey(name = "fk_fornecedor_cep"))
    private Cep cep;

    @ManyToOne
    @JoinColumn(name = "codcidade", nullable = false, foreignKey = @ForeignKey(name = "fk_fornecedor_cidade"))
    private Cidade cidade;

    @Column(nullable = false)
    private String telefonefornecedor;

    @Column(nullable = false)
    private String emailfornecedor;

    public Integer getCodfornecedor() {
        return codfornecedor;
    }

    public void setCodfornecedor(Integer codfornecedor) {
        this.codfornecedor = codfornecedor;
    }

    public String getNomefornecedor() {
        return nomefornecedor;
    }

    public void setNomefornecedor(String nomefornecedor) {
        this.nomefornecedor = nomefornecedor;
    }

    public Rua getRua() {
        return rua;
    }

    public void setRua(Rua rua) {
        this.rua = rua;
    }

    public Bairro getBairro() {
        return bairro;
    }

    public void setBairro(Bairro bairro) {
        this.bairro = bairro;
    }

    public Cep getCep() {
        return cep;
    }

    public void setCep(Cep cep) {
        this.cep = cep;
    }

    public Cidade getCidade() {
        return cidade;
    }

    public void setCidade(Cidade cidade) {
        this.cidade = cidade;
    }

    public String getTelefonefornecedor() {
        return telefonefornecedor;
    }

    public void setTelefonefornecedor(String telefonefornecedor) {
        this.telefonefornecedor = telefonefornecedor;
    }

    public String getEmailfornecedor() {
        return emailfornecedor;
    }

    public void setEmailfornecedor(String emailfornecedor) {
        this.emailfornecedor = emailfornecedor;
    }

    public Fornecedor() {
    }

    public Fornecedor(Integer codfornecedor, String nomefornecedor, Rua rua, Bairro bairro, Cep cep, Cidade cidade, String telefonefornecedor, String emailfornecedor) {
        this.codfornecedor = codfornecedor;
        this.nomefornecedor = nomefornecedor;
        this.rua = rua;
        this.bairro = bairro;
        this.cep = cep;
        this.cidade = cidade;
        this.telefonefornecedor = telefonefornecedor;
        this.emailfornecedor = emailfornecedor;
    }

}
