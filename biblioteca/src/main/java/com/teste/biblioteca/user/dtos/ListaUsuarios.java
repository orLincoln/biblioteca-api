package com.teste.biblioteca.user.dtos;

import com.teste.biblioteca.user.User;

public record ListaUsuarios (String nome, String role) {
        public ListaUsuarios(User user){
        this(user.getNome(), user.getRole().toString());
    }
}
