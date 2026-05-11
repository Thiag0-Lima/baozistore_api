package com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.baozistore.model.Produto;

// Repository para gerenciar os Produtos no banco de dados
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}