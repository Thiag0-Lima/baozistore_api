package com.baozistore.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Classe para representar um Produto da loja
// Cada produto tem nome, preço e controle de estoque
@Entity
@Table(name = "produtos")
public class Produto {

    // ID único do produto
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nome do produto (não pode ser vazio)
    @Column(nullable = false, length = 100)
    private String nome;

    // Preço do produto (até 10 dígitos, 2 casas decimais)
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    // True = em estoque, False = sem estoque
    @Column(nullable = false)
    private Boolean estoque;

    // Construtor vazio (JPA precisa)
    public Produto() {
    }

    // Construtor para criar um novo produto
    public Produto(String nome, BigDecimal preco, Boolean estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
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

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Boolean getEstoque() {
        return estoque;
    }

    public void setEstoque(Boolean estoque) {
        this.estoque = estoque;
    }
}