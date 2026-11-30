package com.kareemeldeen.Product_Catalog_API.repository;

import com.kareemeldeen.Product_Catalog_API.entity.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepositoryImpl implements ProductRepository {


    private EntityManager entityManager;

    @Autowired
    public ProductRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public void save(Product product) {
        entityManager.persist(product);
    }

    @Override
    public List<Product> findAll() {
        TypedQuery<Product> query = entityManager.createQuery("from Product" , Product.class);
        return query.getResultList();
    }

    @Override
    public Product findById(int id) {
        Product product = entityManager.find(Product.class,id);
        return product;
    }

    @Override
    public void delete(int id) {
        Product product = entityManager.find(Product.class,id);
        entityManager.remove(product);
    }

    @Override
    public Product update(Product product) {
       Product dbProduct =  entityManager.merge(product);
       return  dbProduct;
    }
}
