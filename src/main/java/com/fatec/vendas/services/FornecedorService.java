package com.fatec.vendas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.vendas.forms.FornecedorForm;
import com.fatec.vendas.models.Fornecedor;
import com.fatec.vendas.repository.BairroRepository;
import com.fatec.vendas.repository.CepRepository;
import com.fatec.vendas.repository.CidadeRepository;
import com.fatec.vendas.repository.FornecedorRepository;
import com.fatec.vendas.repository.RuaRepository;

@Service
public class FornecedorService {
    @Autowired
    private FornecedorRepository fornecedorRepository;

    @Autowired
    private RuaRepository ruaRepository;

    @Autowired
    private BairroRepository bairroRepository;

    @Autowired
    private CepRepository cepRepository;

    @Autowired
    private CidadeRepository cidadeRepository;

    FornecedorService(FornecedorRepository fornecedorRepository){
        this.fornecedorRepository = fornecedorRepository;
    }

    public List<Fornecedor> getAllFornecedores(){
        return fornecedorRepository.findAll();
    }

    public Fornecedor FornecedorId(Integer id){
        return fornecedorRepository.findById(id).get();
    }
    
    public void apagaFornecedorId(Integer id){
        fornecedorRepository.deleteById(id);
    }

    public Fornecedor salvaFornecedor(FornecedorForm fornecedorForm){
        Fornecedor fornecedor = fornecedorForm.converter(
                ruaRepository,
                bairroRepository,
                cepRepository,
                cidadeRepository);
        return fornecedorRepository.save(fornecedor);
    }

    public Fornecedor atualizaFornecedor(Integer id, FornecedorForm fornecedorForm){
        Fornecedor fornecedor = fornecedorForm.converter(
                ruaRepository,
                bairroRepository,
                cepRepository,
                cidadeRepository);
        fornecedor.setCodfornecedor(id);
        return fornecedorRepository.save(fornecedor);
    }

}
