package com.example.springdatabasicdemo.services;

import com.example.springdatabasicdemo.dtos.CategoryDto;
import com.example.springdatabasicdemo.dtos.ProductDto;

import java.util.List;
import java.util.Optional;

public interface ProductService<ID> {

    ProductDto register(ProductDto product);

    void expel(ProductDto product);

    void expel(ID id);

    void transfer(ProductDto product, CategoryDto category);

    Optional<ProductDto> findProduct(ID id);

    List<ProductDto> getAll();

    List<ProductDto> findProductsByCategory(String category);
}

