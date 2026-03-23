package com.filipinho.gerenciamento_produtos.controller;

import com.filipinho.gerenciamento_produtos.entity.ProductEntity;
import com.filipinho.gerenciamento_produtos.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping
    public ResponseEntity<ProductEntity> save(@RequestBody ProductEntity productEntity) {
        ProductEntity entity = productService.save(productEntity);
        return ResponseEntity.ok(entity);
    }

    @GetMapping
    public ResponseEntity<List<ProductEntity>> findAll() {
        List<ProductEntity> productList = productService.listAll();
        return ResponseEntity.ok(productList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductEntity> findById(@PathVariable Long id) {
        Optional<ProductEntity> entity = productService.findById(id);
        return ResponseEntity.ok(entity.get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ProductEntity> delete(@PathVariable Long id) {
        productService.delete(id);
        return  ResponseEntity.status(204).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductEntity> update(@PathVariable Long id, @RequestBody ProductEntity productEntity) {
        ProductEntity entity = productService.update(id, productEntity);
        return ResponseEntity.ok(entity);
    }
}
