package com.fatec.vendas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.vendas.forms.ClienteForm;
import com.fatec.vendas.models.Cliente;
import com.fatec.vendas.repository.BairroRepository;
import com.fatec.vendas.repository.CepRepository;
import com.fatec.vendas.repository.CidadeRepository;
import com.fatec.vendas.repository.ClienteRepository;
import com.fatec.vendas.repository.RuaRepository;
import com.fatec.vendas.repository.SexoRepository;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private SexoRepository sexoRepository;

    @Autowired
    private RuaRepository ruaRepository;

    @Autowired
    private BairroRepository bairroRepository;

    @Autowired
    private CepRepository cepRepository;

    @Autowired
    private CidadeRepository cidadeRepository;

    ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> getAllClientes(){
        return clienteRepository.findAll();
    }

    public Cliente ClienteId(Integer id){
        return clienteRepository.findById(id).get();
    }
    
    public void apagaClienteId(Integer id){
        clienteRepository.deleteById(id);
    }

    public Cliente salvaCliente(ClienteForm clienteForm){
        Cliente cliente = clienteForm.converter(
                sexoRepository,
                ruaRepository,
                bairroRepository,
                cepRepository,
                cidadeRepository);
        return clienteRepository.save(cliente);
    }

    public Cliente atualizaCliente(Integer id, ClienteForm clienteForm){
        Cliente cliente = clienteForm.converter(
                sexoRepository,
                ruaRepository,
                bairroRepository,
                cepRepository,
                cidadeRepository);
        cliente.setCodcliente(id);
        return clienteRepository.save(cliente);
    }

}
