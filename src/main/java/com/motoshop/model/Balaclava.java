package com.motoshop.model;

import jakarta.persistence.*;

@Entity
@Table(name = "balaclavas", schema = "product_info")
public class Balaclava {
    @Id
    private Integer id;
    
    @Column(name = "balaclavas_brand_name")
    private String brand;
    
    @Column(name = "balaclavas_size")
    private String size;
    
    @Column(name = "balaclavas_model")
    private String model;
    
    @Column(name = "balaclavas_price")
    private Integer price;
    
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

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }
} 