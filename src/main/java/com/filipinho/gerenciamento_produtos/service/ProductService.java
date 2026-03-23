package com.filipinho.gerenciamento_produtos.service;

import com.filipinho.gerenciamento_produtos.entity.ProductEntity;
import com.filipinho.gerenciamento_produtos.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public ProductEntity save(ProductEntity productEntity) {return productRepository.save(productEntity); }

    public List<ProductEntity> listAll()  { return productRepository.findAll(); }

    public Optional<ProductEntity> findById(Long id) { return productRepository.findById(id); }

    public void delete(Long id){ productRepository.deleteById(id); }

    public ProductEntity update(Long id, ProductEntity updateEntity) {
        ProductEntity productEntity = productRepository.findById(id).get();
        productEntity.setName(updateEntity.getName());
        productEntity.setPrice(updateEntity.getPrice());
        productEntity.setEstoque(updateEntity.getEstoque());
        return productRepository.save(productEntity);
    }

}
