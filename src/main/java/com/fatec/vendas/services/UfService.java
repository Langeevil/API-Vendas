package com.fatec.vendas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.vendas.models.Uf;
import com.fatec.vendas.repository.UfRepository;

@Service
public class UfService {
    @Autowired
    private UfRepository ufRepository;

    UfService(UfRepository ufRepository) {
        this.ufRepository = ufRepository;
    }

    public List<Uf> getAllUfs() {
        return ufRepository.findAll();
    }

    public Uf UfId(Integer id) {
        return ufRepository.findById(id).get();
    }

    public void apagaUfId(Integer id) {
        ufRepository.deleteById(id);
    }

    public Uf salvaUf(Uf uf) {
        return ufRepository.save(uf);
    }

    public Uf atualizaUf(Integer id, Uf uf) {
        uf.setCoduf(id);
        return ufRepository.save(uf);
    }

}
