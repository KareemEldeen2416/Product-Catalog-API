package com.kareemeldeen.Product_Catalog_API.controller;


import com.kareemeldeen.Product_Catalog_API.entity.Product;
import com.kareemeldeen.Product_Catalog_API.exception.ProductErrorResponse;
import com.kareemeldeen.Product_Catalog_API.exception.ProductNotFoundException;
import com.kareemeldeen.Product_Catalog_API.service.ProductServiceLayer;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductRestController {

    private ProductServiceLayer serviceLayer;
    private List<Product> productList;

    @PostConstruct
    public void loadProducts() {
        productList = findAll();
    }

    @Autowired
    public ProductRestController(ProductServiceLayer serviceLayer) {
        this.serviceLayer = serviceLayer;
    }


    @GetMapping("/products")
    public List<Product> findAll() {
        List <Product> products = serviceLayer.findAll();
        return products;
    }

    @GetMapping("/products/{productId}")
    public Product findById(@PathVariable int productId) {
        if(productId >= productList.size()){
            throw new ProductNotFoundException("Product Id not found " + productId );
        }
        Product product = serviceLayer.findById(productId);
        return product;
    }


    @PostMapping("/products")
    public String addProduct(@RequestBody Product product) {
        Product newProduct = product;
        serviceLayer.save(product);
        return "Product Added Successfully!";
    }

    @PutMapping("/products")
    public Product updateProduct(@RequestBody Product product) {
        Product dbProduct = serviceLayer.update(product);
        return dbProduct;
    }

    @DeleteMapping("/products/{productId}")
    public String deleteProduct(@PathVariable int productId) {
        if(productId >= productList.size()){
            throw new ProductNotFoundException("Product Id not found " + productId );
        }
        serviceLayer.delete(productId);
        return "Product Deleted Successfully!";
    }

    @ExceptionHandler
    public ResponseEntity<ProductErrorResponse> handleException(ProductNotFoundException ex) {

        ProductErrorResponse errorResponse = new ProductErrorResponse();
        errorResponse.setMessage(ex.getMessage());
        errorResponse.setStatus(HttpStatus.NOT_FOUND.value());
        errorResponse.setTimeStamp(System.currentTimeMillis());
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);

    }




}
