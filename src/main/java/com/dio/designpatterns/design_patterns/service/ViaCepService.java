package com.dio.designpatterns.design_patterns.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;

import com.dio.designpatterns.design_patterns.model.Endereco;

import ch.qos.logback.core.joran.spi.HttpUtil;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient(name = "viacep", url= "https://viacep.com.br/ws" )
public interface ViaCepService {
    
    @RequestMapping(method = RequestMethod.GET, value = "/{cep}/json/")
    Endereco consultarCep(@PathVariable("cep") String cep);

}
