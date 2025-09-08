package com.example.springdatabasicdemo.controllers;

import com.example.springdatabasicdemo.dtos.ProductDto;
import com.example.springdatabasicdemo.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    Iterable<ProductDto> all() {
        return productService.getAll();
    }

    @PostMapping("/products")
    ProductDto newProduct(@RequestBody ProductDto newProduct) {  return productService.register(newProduct); }

    @GetMapping("/products/{id}")
    ProductDto one(@PathVariable Integer id) throws Throwable {

        return (ProductDto) productService.findProduct(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    @DeleteMapping("/products/{id}")
    void deleteProduct(@PathVariable Integer id) {
        productService.expel(id);
    }
}
