package com.fatec.vendas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.vendas.forms.CidadeForm;
import com.fatec.vendas.models.Cidade;
import com.fatec.vendas.models.Uf;
import com.fatec.vendas.repository.CidadeRepository;
import com.fatec.vendas.repository.UfRepository;

@Service
public class CidadeService {
    @Autowired
    private CidadeRepository cidadeRepository;

    @Autowired
    private UfRepository ufRepository;

    CidadeService(CidadeRepository cidadeRepository){
        this.cidadeRepository = cidadeRepository;
    }

    public List<Cidade> getAllCidades(){
        return cidadeRepository.findAll();
    }

    public Cidade CidadeId(Integer id){
        return cidadeRepository.findById(id).get();
    }
    
    public void apagaCidadeId(Integer id){
        cidadeRepository.deleteById(id);
    }

    public Cidade salvaCidade(CidadeForm cidadeForm){
        Cidade cidade = cidadeForm.converter(ufRepository);
        return cidadeRepository.save(cidade);
    }

    public Cidade atualizaCidade(Integer id, CidadeForm cidadeForm){
        Uf uf = ufRepository.findByNomeuf(cidadeForm.getNomeuf());
        Cidade cidade = cidadeRepository.findById(id).orElse(null);
        cidade.setNomecidade(cidadeForm.getNomecidade());
        cidade.setUf(uf);

        return cidade;
    }

}
