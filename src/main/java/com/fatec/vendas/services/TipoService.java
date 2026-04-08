package com.fatec.vendas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.vendas.models.Tipo;
import com.fatec.vendas.repository.TipoRepository;

@Service
public class TipoService {
    @Autowired
    private TipoRepository tipoRepository;

    TipoService(TipoRepository tipoRepository){
        this.tipoRepository = tipoRepository;
    }

    public List<Tipo> getAllTipos(){
        return tipoRepository.findAll();
    }

    public Tipo TipoId(Integer id){
        return tipoRepository.findById(id).get();
    }
    
    public void apagaTipoId(Integer id){
        tipoRepository.deleteById(id);
    }

    public Tipo salvaTipo(Tipo tipo){
        return tipoRepository.save(tipo);
    }

    public Tipo atualizaTipo(Integer id, Tipo tipo){
        tipo.setCodtipo(id);
        return tipoRepository.save(tipo);
    }

}
