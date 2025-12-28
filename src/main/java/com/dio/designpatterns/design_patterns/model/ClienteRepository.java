package com.dio.designpatterns.design_patterns.model;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


// Pode colocar o @Repository, mas o Spring ja reconhece automaticamente
@Repository
public interface ClienteRepository extends CrudRepository<Cliente, Long> {


}
