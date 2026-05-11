package com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozistore.model.Cliente;

// Interface que cuida das operações no banco para Clientes
// Herda do JpaRepository automaticamente temos save, findById, findAll, delete, etc
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}