package com.codulus.inventory_management.jpa;

import com.codulus.inventory_management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByName(String name);
    List<Product> findByBrand(String brand);
    List<Product> findByCategory(String category);

    Product findByNameAndBrandAndCategory(String name,String brand,String category);
}
