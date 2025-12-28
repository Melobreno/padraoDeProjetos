package com.dio.designpatterns.design_patterns.model;

import org.springframework.data.repository.CrudRepository;

// Pode colocar o @Repository, mas o Spring ja reconhece automaticamente
public interface EnderecoRepository extends  CrudRepository<Endereco, String> {

}
