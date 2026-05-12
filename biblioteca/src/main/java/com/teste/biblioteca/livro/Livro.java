package com.teste.biblioteca.livro;

import com.teste.biblioteca.livro.dtos.DadosAtualizarAtivo;
import com.teste.biblioteca.livro.dtos.DadosCadastroLivro;
import com.teste.biblioteca.livro.enums.Categoria;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


@Table(name="livros")
@Entity(name = "livro")
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of="id")
public class Livro {

    @Id @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(length=256, nullable=false)
    private String titulo;

    @Column(nullable=false)
    private String autor;

    @Column(nullable=false)
    private Categoria categoria;

    @Column(nullable=false)
    private Boolean ativo;

    @Column(nullable=false)
    private int qtde;

    public Livro(DadosCadastroLivro d) {
        this.titulo = d.titulo();
        this.autor = d.autor();
        this.categoria = d.categoria();
        this.qtde = Integer.parseInt(d.emEstoque());
        this.ativo = true;
    }
    
    public void inativaLivro(){
        System.out.println("livro inativado");
    }

    public void atualizaLivro(DadosAtualizarAtivo l){
        if(l.ativo()!=null){
            this.ativo = l.ativo();
        }
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public int getQtde() {
        return qtde;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public void setId(Long id) {
        this.id = id;
    }


}
