package com.teste.biblioteca.livro.dtos;

import com.teste.biblioteca.livro.Livro;
import com.teste.biblioteca.livro.enums.Categoria;

public record ListagemLivros(Long id, String titulo, String autor, int emEstoque, Categoria categoria){
    
    public ListagemLivros(Livro livro){
        this(livro.getId(), livro.getTitulo(), livro.getAutor(), livro.getQtde(), livro.getCategoria());
    }
}
