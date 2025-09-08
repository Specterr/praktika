package com.example.springdatabasicdemo.init;

import com.example.springdatabasicdemo.dtos.CategoryDto;
import com.example.springdatabasicdemo.dtos.ProductDto;
import com.example.springdatabasicdemo.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class CommandLineRunnerImpl implements CommandLineRunner {

    @Autowired
    private ProductService productService;

    @Override
    public void run(String... args) throws Exception {
        seedData();
    }

    private void printAllProductsByCategoryName(String categoryName) {
        productService
                .findProductsByCategory(categoryName)
                .forEach(System.out::println);
    }

    private void seedData() throws IOException {
        //Добавление в БД записей
        CategoryDto c1 = new CategoryDto(0,"Groceries");
        CategoryDto c2 = new CategoryDto(0,"Meat");

        ProductDto p1 = new ProductDto(0, "Tomato", c1);
        ProductDto p2 = new ProductDto(0, "Chicken", c2);

        p1 = productService.register(p1);
        p2 = productService.register(p2);

        printAllProductsByCategoryName("Meat");

        productService.transfer(p1, p2.getCategory());

        printAllProductsByCategoryName("Meat");
    }
}
