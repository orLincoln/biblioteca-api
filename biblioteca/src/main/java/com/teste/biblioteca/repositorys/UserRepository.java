package com.teste.biblioteca.repositorys;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;

import com.teste.biblioteca.user.User;
import com.teste.biblioteca.user.dtos.ListaUsuarios;

public interface UserRepository extends JpaRepository<User, Long> {

    UserDetails findByLogin(String login);

    @Query("SELECT new com.teste.biblioteca.user.dtos.ListaUsuarios(u) FROM User u WHERE u.role = 'ADMIN'")
    List<ListaUsuarios> filtraAdmin();

    @Query("SELECT new com.teste.biblioteca.user.dtos.ListaUsuarios(u) FROM User u WHERE u.role = 'USER'")
    List<ListaUsuarios> filtraUser();
}
