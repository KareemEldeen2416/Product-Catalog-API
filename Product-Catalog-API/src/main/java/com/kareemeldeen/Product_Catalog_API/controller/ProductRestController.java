package com.kareemeldeen.Product_Catalog_API.controller;


import com.kareemeldeen.Product_Catalog_API.entity.Product;
import com.kareemeldeen.Product_Catalog_API.service.ProductServiceLayer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProductRestController {

    private ProductServiceLayer serviceLayer;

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
        serviceLayer.delete(productId);
        return "Product Deleted Successfully!";
    }




}
