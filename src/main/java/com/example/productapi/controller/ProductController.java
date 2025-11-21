package com.example.productapi.controller;

import com.example.productapi.model.Product;
import com.example.productapi.model.ProductDTO;
import com.example.productapi.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import java.util.Map;
import java.util.HashMap;


@RestController //Without this class not respond to any HTTP requests. predefine
                //Spring knows:
                //“This request should go to ProductController.
@RequestMapping("/api/productLab4")
public class ProductController {

    @Autowired
    private ProductService productService;//Spring, please give me a ready-made
                                          // object of ProductService so I can use it.
                                          //can call srvice methods

    @PostMapping
    public ResponseEntity<String> addProduct(@Valid @RequestBody ProductDTO productDTO){
        productService.addProduct(productDTO);
        return ResponseEntity.ok("Product added sucssesfully");
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(){
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> searchProductsByCategory( @PathVariable String category){
        return ResponseEntity.ok(productService.searchProductsByCategory(category));
    }
    //PathVariable - take whatever value is in that {category} part of the URL and put it into this variable named category

    @GetMapping("/name/{name}")
    public ResponseEntity<List<Product>> searchProductsByName(@PathVariable String name) {
        List<Product> products = productService.searchProducts(name);
        return ResponseEntity.ok(products);
    }


    @DeleteMapping("/name/{productName}")
    public ResponseEntity<String> deleteProductByName(@PathVariable String productName) {
        boolean deleted = productService.deleteProductByName(productName);
        if (deleted) {
            return ResponseEntity.ok("Product '" + productName + "' deleted successfully!");
        } else {
            return ResponseEntity.status(404).body(" Product '" + productName + "' not found!");
        }
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }

        return errors;
    }

}
