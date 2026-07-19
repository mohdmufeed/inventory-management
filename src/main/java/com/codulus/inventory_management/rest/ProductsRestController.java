package com.codulus.inventory_management.rest;

import com.codulus.inventory_management.entity.Product;
import com.codulus.inventory_management.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductsRestController {

    private final ProductService productService;
    @Autowired
    public ProductsRestController(ProductService productService) {
        this.productService = productService;
    }

    //-------------------------------------------------------------------------------------------------------
    @GetMapping
    public List<Product> findAllProducts(){
        return  productService.findAll();
    }

    //-------------------------------------------------------------------------------------------------------
    @GetMapping("/{id}")
    public Product findById(@PathVariable Long id){
        return  productService.findById(id);
    }

    //-------------------------------------------------------------------------------------------------------
    @GetMapping("/name/{name}")
    public List<Product> findByName(@PathVariable String name){
        return  productService.findByName(name);
    }

    //-------------------------------------------------------------------------------------------------------
    @GetMapping("/brand/{brand}")
    public List<Product> findByBrand(@PathVariable String brand){
        return  productService.findByBrand(brand);
    }

    //-------------------------------------------------------------------------------------------------------
    @GetMapping("/category/{category}")
    public List<Product> findByCategory(@PathVariable String category){
        return  productService.findByCategory(category);
    }

    //-------------------------------------------------------------------------------------------------------
    @PostMapping
    public Product save(@Valid  @RequestBody Product product){
        return productService.save(product);
    }

    //-------------------------------------------------------------------------------------------------------
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id){
        productService.deleteById(id);
    }

    //-------------------------------------------------------------------------------------------------------
    @PatchMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @Valid  @RequestBody Map<String,Object> updates){

       return productService.patchProduct(id, updates);
    }
}
