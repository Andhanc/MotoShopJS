package com.motoshop.model;

import jakarta.persistence.*;

@Entity
@Table(name = "jacket", schema = "product_info")
public class Jacket {
    @Id
    private Integer id;
    
    @Column(name = "jacket_brand_name")
    private String brand;
    
    @Column(name = "jacket_size")
    private String size;
    
    @Column(name = "jacket_model")
    private String model;
    
    @Column(name = "jacket_price")
    private Double price;
    
    @Lob
    @Column(name = "image", columnDefinition = "LONGBLOB")
    private byte[] image;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
} 