package com.kareemeldeen.Product_Catalog_API.repository;

import com.kareemeldeen.Product_Catalog_API.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


//@RepositoryRestResource(path="products")
public interface ProductRepository extends JpaRepository<Product, Integer> {

    //No code needed
}
