package com.fatec.vendas.forms;

import com.fatec.vendas.models.Bairro;
import com.fatec.vendas.models.Cep;
import com.fatec.vendas.models.Cidade;
import com.fatec.vendas.models.Cliente;
import com.fatec.vendas.models.Rua;
import com.fatec.vendas.models.Sexo;
import com.fatec.vendas.repository.BairroRepository;
import com.fatec.vendas.repository.CepRepository;
import com.fatec.vendas.repository.CidadeRepository;
import com.fatec.vendas.repository.RuaRepository;
import com.fatec.vendas.repository.SexoRepository;

public class ClienteForm {

    private String nomecliente;
    private Integer codsexo;
    private Integer codrua;
    private Integer codbairro;
    private Integer codcep;
    private Integer codcidade;

    public String getNomecliente() {
        return nomecliente;
    }

    public void setNomecliente(String nomecliente) {
        this.nomecliente = nomecliente;
    }

    public Integer getCodsexo() {
        return codsexo;
    }

    public void setCodsexo(Integer codsexo) {
        this.codsexo = codsexo;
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

    public Cliente converter(
            SexoRepository sexoRepository,
            RuaRepository ruaRepository,
            BairroRepository bairroRepository,
            CepRepository cepRepository,
            CidadeRepository cidadeRepository) {
        Sexo sexo = sexoRepository.findById(codsexo)
                .orElseThrow(() -> new IllegalArgumentException("Sexo nao encontrado"));
        Rua rua = ruaRepository.findById(codrua)
                .orElseThrow(() -> new IllegalArgumentException("Rua nao encontrada"));
        Bairro bairro = bairroRepository.findById(codbairro)
                .orElseThrow(() -> new IllegalArgumentException("Bairro nao encontrado"));
        Cep cep = cepRepository.findById(codcep)
                .orElseThrow(() -> new IllegalArgumentException("Cep nao encontrado"));
        Cidade cidade = cidadeRepository.findById(codcidade)
                .orElseThrow(() -> new IllegalArgumentException("Cidade nao encontrada"));

        return new Cliente(null, nomecliente, sexo, rua, bairro, cep, cidade);
    }
}
