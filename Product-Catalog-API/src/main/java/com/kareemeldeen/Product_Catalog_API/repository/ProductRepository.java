package com.kareemeldeen.Product_Catalog_API.repository;

import com.kareemeldeen.Product_Catalog_API.entity.Product;

import java.util.List;

public interface ProductRepository {
    public void save(Product product);
    public List<Product> findAll();
    public Product findById(int id);
    public void delete(int id);
    public Product update(Product product);
}
