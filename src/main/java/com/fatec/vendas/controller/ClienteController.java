package com.fatec.vendas.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.vendas.forms.ClienteForm;
import com.fatec.vendas.models.Cliente;
import com.fatec.vendas.services.ClienteService;

import jakarta.transaction.Transactional;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService){
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> getAllClientes(){
        return clienteService.getAllClientes();
    }

    @GetMapping("/{id}")
    public Cliente getClienteById(@PathVariable Integer id){
        return clienteService.ClienteId(id);
    }

    @DeleteMapping("/{id}")
    public void deletaClienteId(@PathVariable Integer id){
        clienteService.apagaClienteId(id);
    }

    @PostMapping("")
    public Cliente postCliente(@RequestBody ClienteForm clienteForm) {
        return clienteService.salvaCliente(clienteForm);
    }

    @PutMapping("/{id}")
    @Transactional
    public Cliente putCliente(@PathVariable Integer id, @RequestBody ClienteForm clienteForm) {
        return clienteService.atualizaCliente(id, clienteForm);
    }
}
