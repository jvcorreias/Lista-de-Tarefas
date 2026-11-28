package com.jvc.tarefas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Tarefa {


    @GeneratedValue(strategy = GenerationType.IDENTITY) @Id
    private Integer id;
    @NotBlank
    private String titulo;
    private boolean concluido;

    public Tarefa() {
    }

    public Tarefa (String titulo){
        this.titulo = titulo;
        this.concluido = false;

    }

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isConcluido() {
        return concluido;
    }

    public void setConcluido(boolean concluido) {
        this.concluido = concluido;
    }
}

