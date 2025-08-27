package com.br.prova.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.br.prova.entities.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {

}
