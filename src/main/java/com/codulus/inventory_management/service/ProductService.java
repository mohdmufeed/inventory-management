package com.codulus.inventory_management.service;

import com.codulus.inventory_management.entity.Product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface ProductService {

     Product save(Product product);

     List<Product> findAll();

     Product findById(Long id);

     List<Product> findByName(String name);

     List<Product> findByBrand(String brand);

     List<Product> findByCategory(String category);

     void deleteById(Long id);

     Product patchProduct(Long id, Map<String,Object> updates);

}
