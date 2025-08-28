package com.blogPessoal.blogPessoal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "posts")
 public class Post {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String titulo;
@Lob
private String conteudo;
private LocalDateTime dataCriacao;

public Post(){
    
}
public Post(Long id, String titulo, String conteudo, LocalDateTime dataCriacao){
    this.id = id;
    this.titulo = titulo;
    this.conteudo = conteudo;
    this.dataCriacao = dataCriacao;
   }
   public Long getId(){
    return id;

   }
   public void setId(Long id) {
    this.id = id;

   }
   public String getTitulo(){
       return titulo;
   }
   public void setTitulo(String titulo){
    this.titulo = titulo;
   }
   public String getConteudo(){
    return conteudo;
   }
   public void setConteudo(String conteudo){
    this.conteudo = conteudo;
   }
   public LocalDateTime getDataCriacao(){
     return dataCriacao;
   }
   public void setDataCriacao(LocalDateTime dataCriacao){
    this.dataCriacao = dataCriacao;
   }
 } 
 


    

