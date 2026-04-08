package com.fatec.vendas.forms;

import com.fatec.vendas.models.Bairro;
import com.fatec.vendas.models.Cep;
import com.fatec.vendas.models.Cidade;
import com.fatec.vendas.models.Fornecedor;
import com.fatec.vendas.models.Rua;
import com.fatec.vendas.repository.BairroRepository;
import com.fatec.vendas.repository.CepRepository;
import com.fatec.vendas.repository.CidadeRepository;
import com.fatec.vendas.repository.RuaRepository;

public class FornecedorForm {

    private String nomefornecedor;
    private Integer codrua;
    private Integer codbairro;
    private Integer codcep;
    private Integer codcidade;
    private String telefonefornecedor;
    private String emailfornecedor;

    public String getNomefornecedor() {
        return nomefornecedor;
    }

    public void setNomefornecedor(String nomefornecedor) {
        this.nomefornecedor = nomefornecedor;
    }

    public Integer getCodrua() {
        return codrua;
    }

    public void setCodrua(Integer codrua) {
        this.codrua = codrua;
    }

    public Integer getCodbairro() {
        return codbairro;
    }

    public void setCodbairro(Integer codbairro) {
        this.codbairro = codbairro;
    }

    public Integer getCodcep() {
        return codcep;
    }

    public void setCodcep(Integer codcep) {
        this.codcep = codcep;
    }

    public Integer getCodcidade() {
        return codcidade;
    }

    public void setCodcidade(Integer codcidade) {
        this.codcidade = codcidade;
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

    public Fornecedor converter(
            RuaRepository ruaRepository,
            BairroRepository bairroRepository,
            CepRepository cepRepository,
            CidadeRepository cidadeRepository) {
        Rua rua = ruaRepository.findById(codrua)
                .orElseThrow(() -> new IllegalArgumentException("Rua nao encontrada"));
        Bairro bairro = bairroRepository.findById(codbairro)
                .orElseThrow(() -> new IllegalArgumentException("Bairro nao encontrado"));
        Cep cep = cepRepository.findById(codcep)
                .orElseThrow(() -> new IllegalArgumentException("Cep nao encontrado"));
        Cidade cidade = cidadeRepository.findById(codcidade)
                .orElseThrow(() -> new IllegalArgumentException("Cidade nao encontrada"));

        return new Fornecedor(null, nomefornecedor, rua, bairro, cep, cidade, telefonefornecedor, emailfornecedor);
    }
}
