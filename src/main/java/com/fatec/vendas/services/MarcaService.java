package com.fatec.vendas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.vendas.models.Marca;
import com.fatec.vendas.repository.MarcaRepository;

@Service
public class MarcaService {
    @Autowired
    private MarcaRepository marcaRepository;

    MarcaService(MarcaRepository marcaRepository){
        this.marcaRepository = marcaRepository;
    }

    public List<Marca> getAllMarcas(){
        return marcaRepository.findAll();
    }

    public Marca MarcaId(Integer id){
        return marcaRepository.findById(id).get();
    }
    
    public void apagaMarcaId(Integer id){
        marcaRepository.deleteById(id);
    }

    public Marca salvaMarca(Marca marca){
        return marcaRepository.save(marca);
    }

    public Marca atualizaMarca(Integer id, Marca marca){
        marca.setCodmarca(id);
        return marcaRepository.save(marca);
    }

}
