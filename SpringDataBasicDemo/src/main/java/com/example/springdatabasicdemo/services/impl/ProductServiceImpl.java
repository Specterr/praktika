package com.example.springdatabasicdemo.services.impl;

import com.example.springdatabasicdemo.dtos.CategoryDto;
import com.example.springdatabasicdemo.dtos.ProductDto;
import com.example.springdatabasicdemo.models.Category;
import com.example.springdatabasicdemo.models.Product;
import com.example.springdatabasicdemo.repositories.CategoryRepository;
import com.example.springdatabasicdemo.repositories.ProductRepository;
import com.example.springdatabasicdemo.services.ProductService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService<Integer> {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public ProductDto register(ProductDto product) {
        Product p = modelMapper.map(product, Product.class);
        if (product.getCategory().getId() != 0) {
            Category c = categoryRepository.findById(product.getCategory().getId()).get();
            p.setCategory(c);
        }
        return modelMapper.map(productRepository.save(p), ProductDto.class);
    }

    @Override
    public void expel(ProductDto product) {
        productRepository.deleteById(product.getId());
    }

    @Override
    public void expel(Integer id) {
        productRepository.deleteById(id);
    }

    @Override
    public void transfer(ProductDto product, CategoryDto category) {
        Product p = productRepository.findById(product.getId()).get();
        Category c = categoryRepository.findById(category.getId()).get();
        p.setCategory(c);
        productRepository.save(p);
    }

    @Override
    public Optional<ProductDto> findProduct(Integer id) {
        return Optional.ofNullable(modelMapper.map(productRepository.findById(id), ProductDto.class));
    }

    @Override
    public List<ProductDto> getAll() {
        return productRepository.findAll().stream().map((p) -> modelMapper.map(p, ProductDto.class)).collect(Collectors.toList());
    }

    @Override
    public List<ProductDto> findProductsByCategory(String category) {
        return productRepository.findAllByCategoryName(category).stream().map((p) -> modelMapper.map(p, ProductDto.class)).collect(Collectors.toList());
    }
}