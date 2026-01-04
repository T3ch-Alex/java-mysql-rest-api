package com.alex.pdv.product;

import java.math.BigDecimal;

import com.alex.pdv.product.dto.UpdateProduct;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(nullable = false)
    private BigDecimal price_sell;

    @Column(nullable = false)
    private BigDecimal price_cost;

    @Column(nullable = false)
    private BigDecimal stock;

    @Column
    private String un;

    // JPA
    protected Product() {
    }

    public Product(String name, String sku, BigDecimal price_sell, BigDecimal price_cost, BigDecimal stock, String un) {
        this.name = name;
        this.sku = sku;
        this.price_sell = price_sell;
        this.price_cost = price_cost;
        this.stock = stock;
        this.un = un;
    };

    public void update(
            UpdateProduct data) {
        data.name().ifPresent(value -> this.name = value);
        data.priceSell().ifPresent(value -> this.price_sell = value);
        data.priceCost().ifPresent(value -> this.price_cost = value);
    }

    public BigDecimal decreaseStock(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Quantidade não pode ser menor ou igual à zero!");
        }
        if (stock.compareTo(amount) < 0) {
            throw new IllegalStateException("Quantidade não disponivel no estoque.");
        }

        this.stock = this.stock.subtract(amount);
        return this.stock;
    }

    public BigDecimal increaseStock(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Quantidade não pode ser menor ou igual à zero!");
        }

        this.stock = this.stock.add(amount);

        return this.stock;
    }

    public Long getID() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getSKU() {
        return this.sku;
    }

    public BigDecimal getPriceCost() {
        return this.price_cost;
    }

    public BigDecimal getPriceSell() {
        return this.price_sell;
    }

    public BigDecimal getStock() {
        return this.stock;
    }

    public String getUn() {
        return this.un;
    }

    public String setName(String name) {
        this.name = name;
        return this.name;
    }

    public String setSKU(String sku) {
        this.sku = sku;
        return this.sku;
    }

    public BigDecimal setPriceSell(BigDecimal price_sell) {
        this.price_sell = price_sell;
        return this.price_sell;
    }

    public BigDecimal setPriceCost(BigDecimal price_cost) {
        this.price_cost = price_cost;
        return this.price_cost;
    }

    public void setStock(BigDecimal stock) {
        this.stock = stock;
    }

    public String setUn(String un) {
        this.un = un;
        return this.un;
    }
};