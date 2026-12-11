package com.kareemeldeen.Product_Catalog_API.service;


import com.kareemeldeen.Product_Catalog_API.entity.Product;
import com.kareemeldeen.Product_Catalog_API.exception.ProductNotFoundException;
import com.kareemeldeen.Product_Catalog_API.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductServiceLayer implements ProductService{

    private ProductRepository productRepository;

    @Autowired
    public ProductServiceLayer(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    @Override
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
        Optional<Product> result = productRepository.findById(id);
        Product product = null;
        if(result.isPresent()){
            product = result.get();
        }else{
            throw new ProductNotFoundException("Product Id not found " + id);
        }
        return product;
    }

    @Override
    public void delete(int id) {
        productRepository.deleteById(id);
    }

    @Override
    public Product update(Product product) {
        Product dbProduct = productRepository.save(product);
        return dbProduct;
    }
}
