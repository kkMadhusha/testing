package com.example.productapi.repository;

import com.example.productapi.model.Product;// auto enava
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;//auto enava line 10 gahaddi
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long >{

    List<Product>findByCategoryIgnoreCase(String category);
    List<Product> findByProductNameIgnoreCase(String productName);
    @Transactional
    void deleteByProductNameIgnoreCase(String productName);
    ;

    // implement this becouse wanted in serviceimpl need it

}
