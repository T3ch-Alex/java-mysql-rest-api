package com.alex.pdv.item;

import java.math.BigDecimal;

import com.alex.pdv.cart.Cart;
import com.alex.pdv.item.dto.UpdateItem;
import com.alex.pdv.product.Product;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "items")
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne(optional = false)
    @JsonIgnore
    @JoinColumn(name = "cart_id", nullable = false)
    private Cart cart;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false, precision = 10, scale = 3)
    private BigDecimal quantity;

    @Column
    private String un;

    // JPA
    protected Item() {
    }

    public Item(Product product, BigDecimal quantity, String un) {
        this.product = product;
        this.price = product.getPriceSell();
        this.quantity = quantity;
        this.un = un;
    };

    public void update(
            UpdateItem data) {
        data.quantity().ifPresent(value -> this.quantity = value);
    }

    public BigDecimal getTotal() {
        return this.price.multiply(quantity);
    }

    public Long getID() {
        return this.id;
    }

    public BigDecimal getPrice() {
        return this.price;
    }

    public BigDecimal getQuantity() {
        return this.quantity;
    }

    public String getUn() {
        return this.un;
    }

    public Cart getCart() {
        return this.cart;
    }

    public Product getProduct() {
        return this.product;
    }

    public BigDecimal setPrice(BigDecimal price) {
        this.price = price;
        return this.price;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public String setUn(String un) {
        this.un = un;
        return this.un;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }
};