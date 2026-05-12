package com.teste.biblioteca.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;

import com.teste.biblioteca.livro.Livro;

public interface  LivroRepository extends JpaRepository<Livro, Long> {
    
}
