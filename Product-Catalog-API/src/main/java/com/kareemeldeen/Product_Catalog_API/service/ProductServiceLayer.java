package com.kareemeldeen.Product_Catalog_API.service;


import com.kareemeldeen.Product_Catalog_API.entity.Product;
import com.kareemeldeen.Product_Catalog_API.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceLayer implements ProductService{

    private ProductRepository productRepository;

    @Autowired
    public ProductServiceLayer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    @Override
    @Transactional
    public void save(Product product) {
        productRepository.save(product);
    }

    @Override
    public List<Product> findAll() {
        List <Product> products = productRepository.findAll();
        return products;
    }

    @Override
    public Product findById(int id) {
        Product product = productRepository.findById(id);
        return product;
    }

    @Override
    @Transactional
    public void delete(int id) {
        productRepository.delete(id);
    }

    @Override
    @Transactional
    public Product update(Product product) {
        Product dbProduct = productRepository.update(product);
        return dbProduct;
    }
}
