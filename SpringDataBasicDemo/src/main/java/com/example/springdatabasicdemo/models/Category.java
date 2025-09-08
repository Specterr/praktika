package com.example.springdatabasicdemo.models;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "Categories")
public class Category extends BaseEntity {
    private String name;
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "category")
    @Cascade(org.hibernate.annotations.CascadeType.ALL)
    private Set<Product> students;

    public Category(String name) {
        this.name = name;
        students = new HashSet<Product>();
    }

    // Пустой конструктор для Hibernate, обратите внимание на модификатор доступа
    protected Category(){

    }

    @Column(name = "name", length = 50, nullable = false)
    public String getName() {
        return name;
    }

    private void setName(String name) {
        this.name = name;
    }

    public Set<Product> getStudents() {
        return students;
    }

    public void setStudents(Set<Product> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Category { id=" + id + ", name=" + name + " }";
    }
}
