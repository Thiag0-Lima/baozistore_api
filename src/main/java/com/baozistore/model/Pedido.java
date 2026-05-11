package com.baozistore.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Entidade que registra os pedidos feitos pelos clientes
// Cada pedido conecta um cliente, um produto e uma quantidade
@Entity
@Table(name = "pedidos")
public class Pedido {

    // ID único do pedido
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Referência ao ID do cliente que fez o pedido
    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;

    // Referência ao ID do produto que foi pedido
    @Column(name = "produto_id", nullable = false)
    private Long produtoId;

    // Quantidade do produto no pedido
    @Column(nullable = false)
    private Integer quantidade;

    // Construtor vazio (JPA precisa)
    public Pedido() {
    }

    // Construtor para criar um novo pedido
    public Pedido(Long clienteId, Long produtoId, Integer quantidade) {
        this.clienteId = clienteId;
        this.produtoId = produtoId;
        this.quantidade = quantidade;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public void setProdutoId(Long produtoId) {
        this.produtoId = produtoId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}