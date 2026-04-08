package com.fatec.vendas.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.vendas.models.Rua;
import com.fatec.vendas.repository.RuaRepository;

import java.util.List;

@Service
public class RuaService {

    @Autowired
    private RuaRepository ruaRepository;
    
    RuaService(RuaRepository ruaRepository){
        this.ruaRepository = ruaRepository;
    }

    public List<Rua> getAllRuas(){
        return ruaRepository.findAll();
    }

    public Rua RuaId(Integer Id){
        return ruaRepository.findById(Id).get();
    }

    public void apagaRuaId(Integer Id){
        ruaRepository.deleteById(Id);
    }

    public Rua salvaRua(Rua rua){
        return ruaRepository.save(rua);
    }

    public Rua atualizaRua(Integer id, Rua rua){
        rua.setCodrua(id);
        return ruaRepository.save(rua);
    }

}
