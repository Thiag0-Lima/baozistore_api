package com.baozistore.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Entidade que representa um Cliente da loja
// Mapeada para a tabela "clientes" no banco de dados
@Entity
@Table(name = "clientes")
public class Cliente {

    // ID do cliente - gerado automaticamente pelo banco
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nome do cliente (obrigatório)
    @Column(nullable = false, length = 100)
    private String nome;

    // Data em que o cliente começou a usar a loja
    @Column(name = "cliente_desde", nullable = false)
    private LocalDate clienteDesde;

    // Construtor vazio (JPA precisa disso)
    public Cliente() {
    }

    // Construtor para criar novo cliente com nome e data de cadastro
    public Cliente(String nome, LocalDate clienteDesde) {
        this.nome = nome;
        this.clienteDesde = clienteDesde;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getClienteDesde() {
        return clienteDesde;
    }

    public void setClienteDesde(LocalDate clienteDesde) {
        this.clienteDesde = clienteDesde;
    }
}