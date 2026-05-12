package com.teste.biblioteca.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.teste.biblioteca.livro.Livro;
import com.teste.biblioteca.livro.dtos.DadosAtualizarAtivo;
import com.teste.biblioteca.livro.dtos.DadosCadastroLivro;
import com.teste.biblioteca.livro.dtos.ListagemLivros;
import com.teste.biblioteca.repositorys.LivroRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("livros")
public class LivroController {
    
    @Autowired
    private LivroRepository repository;



    private Livro livro;

    @PostMapping
    @Transactional
    public ResponseEntity<String> salvaLivro(@RequestBody @Valid DadosCadastroLivro dados){
        repository.save(new Livro(dados));
        return ResponseEntity.ok("livro validado: " + dados.titulo());
    }

    @GetMapping
    public Page<ListagemLivros> listaLivros(@PageableDefault(size=10, sort={"titulo"}) Pageable paginacao){
        return repository.findAll(paginacao).map(ListagemLivros::new);
    }

    @GetMapping("{id}")
    public ResponseEntity<ListagemLivros> buscaId(@PathVariable Long id){
        var livro = repository.getReferenceById(id);
        return ResponseEntity.ok(new ListagemLivros(livro));
    }

    @DeleteMapping("{id}")
    public void deletaLivro(@PathVariable Long id){
        livro.inativaLivro();
    }

    @PutMapping("/{id}")
    @Transactional
    public void atualizar(@PathVariable Long id, @RequestBody DadosAtualizarAtivo l){
        var livro = repository.getReferenceById(id);
        livro.atualizaLivro(l);
    }


}
