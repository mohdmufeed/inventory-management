package com.codulus.inventory_management.service;

import com.codulus.inventory_management.entity.Product;
import com.codulus.inventory_management.jpa.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tools.jackson.databind.json.JsonMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService {

     ProductRepository productRepository;
     JsonMapper jsonMapper = new JsonMapper();

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository, JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
        this.productRepository = productRepository;
    }

    //-----------------------------------------------------------------------------------done
    @Override
    public Product save(Product product) {
        Product existingProduct=productRepository.findByNameAndBrandAndCategory(product.getName(),product.getBrand(),product.getCategory());
        if(existingProduct!=null) {
            existingProduct.setQuantity(existingProduct.getQuantity()+product.getQuantity());
            return productRepository.save(existingProduct);
        }
        return productRepository.save(product);
    }

    //-----------------------------------------------------------------------------------done
    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    //-----------------------------------------------------------------------------------done
    @Override
    public Product findById(Long id) {
        if(id == null) {
            throw new IllegalArgumentException("Product id cannot be null");
        }
        Optional<Product> result = productRepository.findById(id);
        if(result.isPresent()) {
            return result.get();
        }
        throw new RuntimeException("Product not found");
    }

    //-----------------------------------------------------------------------------------done
    @Override
    public List<Product> findByName(String name) {
        if(name == null) {
            throw new IllegalArgumentException("Product name cannot be null");
        }
        return productRepository.findByName(name);
    }

    //-----------------------------------------------------------------------------------done
    @Override
    public List<Product> findByBrand(String brand) {
        if(brand == null) {
            throw new IllegalArgumentException("Product brand cannot be null");
        }
        return productRepository.findByBrand(brand);
    }

    //-----------------------------------------------------------------------------------done
    @Override
    public List<Product> findByCategory(String category) {
        if(category == null) {
            throw new IllegalArgumentException("Product category cannot be null");
        }
        return productRepository.findByCategory(category);
    }

    //-----------------------------------------------------------------------------------done
    @Override
    public void deleteById(Long id) {
        findById(id);
        productRepository.deleteById(id);
    }

    //-----------------------------------------------------------------------------------
    @Override
    public Product patchProduct(Long id, Map<String, Object> updates) {

        if(updates.containsKey("id")) {
            throw new IllegalArgumentException("Product id cannot change");
        }
        Product existingProduct=findById(id);
       jsonMapper.updateValue(existingProduct, updates);
        return productRepository.save(existingProduct);
    }
}
