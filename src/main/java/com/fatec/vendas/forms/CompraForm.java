package com.fatec.vendas.forms;

import java.time.LocalDate;

import com.fatec.vendas.models.Cliente;
import com.fatec.vendas.models.Compra;
import com.fatec.vendas.repository.ClienteRepository;

public class CompraForm {

    private LocalDate datacompra;
    private Integer codcliente;

    public LocalDate getDatacompra() {
        return datacompra;
    }

    public void setDatacompra(LocalDate datacompra) {
        this.datacompra = datacompra;
    }

    public Integer getCodcliente() {
        return codcliente;
    }

    public void setCodcliente(Integer codcliente) {
        this.codcliente = codcliente;
    }

    public Compra converter(ClienteRepository clienteRepository) {
        Cliente cliente = clienteRepository.findById(codcliente)
                .orElseThrow(() -> new IllegalArgumentException("Cliente nao encontrado"));

        return new Compra(null, datacompra, cliente);
    }
}
