package com.teste.biblioteca.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.teste.biblioteca.repositorys.UserRepository;
import com.teste.biblioteca.services.TokenService;
import com.teste.biblioteca.user.User;
import com.teste.biblioteca.user.UserRole;
import com.teste.biblioteca.user.dtos.AuthenticationDTO;
import com.teste.biblioteca.user.dtos.CadastraDTO;
import com.teste.biblioteca.user.dtos.LoginResponseDTO;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@RestController
@RequestMapping("auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    UserRepository repository;

    @Autowired
    TokenService tokenService;

    @PostMapping("login")
    @Transactional
    public ResponseEntity login(@RequestBody @Valid AuthenticationDTO data){
        
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.login(), data.senha());

        var auth = this.authenticationManager.authenticate(usernamePassword);
        var token = tokenService.generateToken((User) auth.getPrincipal());

        
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    @PostMapping("/cadastro")
    @Transactional
    public ResponseEntity cadastra(@RequestBody @Valid CadastraDTO cadastro) {
        if(repository.findByLogin(cadastro.login()) != null){
            return ResponseEntity.badRequest().build();
        }else{
            String encryptedPassword = new BCryptPasswordEncoder().encode(cadastro.senha());
            User newUser = new User(cadastro.login(), cadastro.nome(), encryptedPassword, UserRole.USER);
            System.out.println(newUser);
            this.repository.save(newUser);
            return ResponseEntity.ok().build();
        }
    }
    
}
