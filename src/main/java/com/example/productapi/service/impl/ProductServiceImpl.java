package com.example.productapi.service.impl;

import com.example.productapi.model.Product;
import com.example.productapi.model.ProductDTO;
import com.example.productapi.repository.ProductRepository;
import com.example.productapi.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product addProduct(ProductDTO productDTO){
        Product product = new Product();// ready to use object
        product.setProductName(productDTO.getProductName());
        product.setCategory(productDTO.getCategory());
        product.setPrice(productDTO.getPrice());
        product.setQuantity(productDTO.getQuantity());
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    @Override
    public List<Product> searchProducts(String name) {
        return productRepository.findByProductNameIgnoreCase(name);
    }

    @Override
    public boolean deleteProductByName(String productName) {
        List<Product> products = productRepository.findByProductNameIgnoreCase(productName);
        if (products.isEmpty()) {
            return false; // no product found
        }
        productRepository.deleteAll(products);
        return true; // deleted successfully
    }



    @Override
    public List<Product> searchProductsByCategory(String category){
        return productRepository.findByCategoryIgnoreCase(category);
    }
}
