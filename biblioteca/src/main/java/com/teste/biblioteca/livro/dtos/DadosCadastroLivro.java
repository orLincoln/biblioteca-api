package com.teste.biblioteca.livro.dtos;

import com.teste.biblioteca.livro.enums.Categoria;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record DadosCadastroLivro(

    @NotBlank
    String titulo, 
    
    @NotBlank
    String autor, 

    @NotBlank
    String emEstoque, 

    @NotNull
    Categoria categoria
) {




}
