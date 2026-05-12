package com.teste.biblioteca.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.teste.biblioteca.repositorys.UserRepository;
import com.teste.biblioteca.services.AuthorizationService;
import com.teste.biblioteca.user.dtos.ListaUsuarios;



@RestController
@RequestMapping("users")
public class UsersController {
    
    AuthorizationService authorizationService;

    @Autowired
    UserRepository repository;

    @GetMapping
    public Page<ListaUsuarios> listaUsuarios(@PageableDefault(size=3, sort={"nome"}) Pageable paginacao) {
        return repository.findAll(paginacao).map(ListaUsuarios::new);
    }

    @GetMapping("admins")
    public ResponseEntity filtraAdmin(@PageableDefault(size=3, sort={"nome"}) Pageable paginacao) {
        List<ListaUsuarios> dados = repository.filtraAdmin();
        return ResponseEntity.ok(dados);
    }

    @GetMapping("users")
    public ResponseEntity filtraUser(@PageableDefault(size=3, sort={"nome"}) Pageable paginacao) {
        List<ListaUsuarios> dados = repository.filtraUser();
        return ResponseEntity.ok(dados);
    }
    
}
