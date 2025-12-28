package com.dio.designpatterns.design_patterns.service.impl;

import com.dio.designpatterns.design_patterns.service.ClienteService;
import org.springframework.stereotype.Service;

import com.dio.designpatterns.design_patterns.model.Cliente;

@Service
public class clienteServiceImpl implements ClienteService {

    @Override
    public Iterable<Cliente> buscarTodos() {
        return null;
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return null;
    }

    @Override
    public void inserir(Cliente cliente) {

    }

    @Override
    public void atualizar(Long id, Cliente cliente) {

    }

    @Override
    public void deletar(Long id) {

    }

}
