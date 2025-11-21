package com.example.productapi.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class ProductDTO {

    @NotBlank(message = "Enter the Product Name it can not be empty...")
    private String productName;

    @NotBlank(message = "Enter the Category it can not be empty...")
    private  String category;

    @Min( value = 1 , message = "price must be grater than zero")
    private double price;

    @Min( value = 1 , message = "quantity must be grater than zero")
    private int quantity;


      public String getProductName(){
          return productName;
      }

      public void setProductName( String productName){

          //this.ProductName = ProductName; not capital but simple
          this.productName = productName; //it get getter/setter names, not the exact variable name.
      }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }



}
