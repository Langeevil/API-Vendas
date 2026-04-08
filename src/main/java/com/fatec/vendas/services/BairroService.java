package com.fatec.vendas.services;

import com.fatec.vendas.models.Bairro;
import com.fatec.vendas.repository.BairroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BairroService {

    @Autowired
    private BairroRepository bairroRepository;

    BairroService(BairroRepository bairroRepository) {
        this.bairroRepository = bairroRepository;
    }

    public List<Bairro> getAllBairros() {
        return bairroRepository.findAll();
    }

    public Bairro BairroId(Integer id) {
        return bairroRepository.findById(id).get();
    }

    public void apagaBairroId(Integer id) {
        bairroRepository.deleteById(id);
    }

    public Bairro salvaBairro(Bairro bairro) {
        return bairroRepository.save(bairro);
    }

    public Bairro atualizaBairro(Integer id, Bairro bairro) {
        bairro.setCodbairro(id);
        return bairroRepository.save(bairro);
    }
}
