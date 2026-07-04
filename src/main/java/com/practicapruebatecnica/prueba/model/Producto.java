package com.practicapruebatecnica.prueba.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("product")
public class Producto {

    /** ATRIBUTOS PARA MI TABLA */
     @Id
    private Long id;
    private String name;
    private Double price;
    private Float stock;
    
    /** CONSTRUCTOR */
     
    public Producto(Long id, String name, Double price,float stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    /// MÉTODOS ACCESORES

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Float getStock() {
        return stock;
    }

    public void setStock(Float stock) {
        this.stock = stock;
    }
    
}
