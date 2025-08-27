package com.br.prova.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.br.prova.entities.Produto;
import com.br.prova.repository.ProdutoRepository;


@RestController
@RequestMapping("/produto")

public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping("/nome")
    public String mostrarNome() {
        Produto produto = produtoRepository.findAll().stream().findFirst().orElse(null);
        return produto != null ? produto.getNome() : "Produto não encontrado";
    }

     @PostMapping("/cadastrar")
    public void cadastrarProduto(@RequestBody Produto produto) {
        produtoRepository.save(produto);
    }

     @PostMapping("/cadastrar2")
    public void cadastrarProduto2(@RequestParam String nome, @RequestParam double precoVenda, @RequestParam double precoCusto, @RequestParam int estoque) {
        Produto produto = new Produto(nome, precoVenda, precoCusto, estoque);
        produtoRepository.save(produto);
    }

           
}

