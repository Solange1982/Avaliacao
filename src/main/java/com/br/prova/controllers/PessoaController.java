package com.br.prova.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.br.prova.entities.Pessoa;
import com.br.prova.repository.PessoaRepository;


@RestController
@RequestMapping("/pessoa")
public class PessoaController {

    @Autowired
    private PessoaRepository pessoaRepository;
   
     @PostMapping("/cadastrar")
    public void cadastrarPessoa(@RequestBody Pessoa pessoa) {
        pessoaRepository.save(pessoa);
    }

     @PostMapping("/cadastrar2")
    public void cadastrarPessoa2(@RequestParam String nome, @RequestParam String email) {
        Pessoa pessoa = new Pessoa(nome, email);
        pessoaRepository.save(pessoa);
    }

    
}
