package com.br.prova.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.prova.entities.Pessoa;


    public interface PessoaRepository extends JpaRepository<Pessoa, Integer> {
    }
    

