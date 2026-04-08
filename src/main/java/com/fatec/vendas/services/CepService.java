package com.fatec.vendas.services;

import com.fatec.vendas.models.Cep;
import com.fatec.vendas.repository.CepRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CepService {

    @Autowired
    private CepRepository cepRepository;

    CepService(CepRepository cepRepository) {
        this.cepRepository = cepRepository;
    }

    public List<Cep> getAllCeps() {
        return cepRepository.findAll();
    }

    public Cep CepId(Integer id) {
        return cepRepository.findById(id).get();
    }

    public void apagaCepId(Integer id) {
        cepRepository.deleteById(id);
    }

    public Cep salvaCep(Cep cep) {
        return cepRepository.save(cep);
    }

    public Cep atualizaCep(Integer id, Cep cep) {
        cep.setCodcep(id);
        return cepRepository.save(cep);
    }
}
