package com.example.springdatabasicdemo.dtos;

public class ProductDto {

    private int id;
    private String name;
    private CategoryDto category;

    public ProductDto(int id, String name, CategoryDto category) {
        this.id = id;
        this.name = name;
        this.category = category;
    }

    public ProductDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CategoryDto getCategory() {
        return category;
    }

    public void setCategory(CategoryDto category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "Product { id=" + id + ", name=" + name + " }";
    }
}
