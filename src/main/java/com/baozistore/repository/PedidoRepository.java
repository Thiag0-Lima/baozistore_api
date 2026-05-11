package com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozistore.model.Pedido;

// Repository dos Pedidos - gerencia as operações no banco
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}