package com.example.productapi.service;
import com.example.productapi.model.Product;
import com.example.productapi.model.ProductDTO;
import java.util.List;

public interface ProductService {

    //Each service method uses one of the repository methods to
    // actually interact with the database


    Product addProduct(ProductDTO productDTO);// in repo--save(Product product) (inherited from JpaRepository
    List<Product> getAllProducts();//findAll() (inherited from JpaRepository)
    List<Product> searchProducts(String name);//findByProductNameIgnoreCase(String productName)
    boolean deleteProductByName(String productName);
    //deleteByProductNameIgnoreCase(String name)
    List<Product> searchProductsByCategory(String category);// extra //findByCategoryIgnoreCase(String category)
}
