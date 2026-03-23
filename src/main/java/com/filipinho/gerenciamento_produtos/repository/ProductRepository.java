package com.filipinho.gerenciamento_produtos.repository;


import com.filipinho.gerenciamento_produtos.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

}
