package com.fatec.vendas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.vendas.forms.CompraForm;
import com.fatec.vendas.models.Compra;
import com.fatec.vendas.repository.ClienteRepository;
import com.fatec.vendas.repository.CompraRepository;

@Service
public class CompraService {
    @Autowired
    private CompraRepository compraRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    CompraService(CompraRepository compraRepository){
        this.compraRepository = compraRepository;
    }

    public List<Compra> getAllCompras(){
        return compraRepository.findAll();
    }

    public Compra CompraId(Integer id){
        return compraRepository.findById(id).get();
    }
    
    public void apagaCompraId(Integer id){
        compraRepository.deleteById(id);
    }

    public Compra salvaCompra(CompraForm compraForm){
        Compra compra = compraForm.converter(clienteRepository);
        return compraRepository.save(compra);
    }

    public Compra atualizaCompra(Integer id, CompraForm compraForm){
        Compra compra = compraForm.converter(clienteRepository);
        compra.setCodcompra(id);
        return compraRepository.save(compra);
    }

}
