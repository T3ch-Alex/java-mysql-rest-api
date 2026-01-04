package com.alex.pdv.cart;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.alex.pdv.cart.model.CartStatus;
import com.alex.pdv.item.Item;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "carts")
public class Cart {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔗 Um carrinho tem vários itens
    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Item> items = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CartStatus status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // // JPA
    // protected Cart() {

    // }

    public Cart() {
        this.status = CartStatus.OPEN;
        this.createdAt = LocalDateTime.now();
    }

    public void addItem(Item item) {
        if (status != CartStatus.OPEN) {
            throw new IllegalStateException("Carrinho não está aberto");
        }
        item.setCart(this);
        items.add(item);
    }

    public void removeItem(Item item) {
        if (status != CartStatus.OPEN) {
            throw new IllegalStateException("Carrinho não está aberto");
        }
        items.remove(item);
        item.setCart(null);
    }

    public BigDecimal getTotal() {
        return items.stream()
                .map(Item::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void checkout() {
        if (items.isEmpty()) {
            throw new IllegalStateException("Carrinho vazio");
        }
        this.status = CartStatus.CLOSED;
    }

    public Long getId() {
        return id;
    }

    public List<Item> getItems() {
        return items;
    }

    public CartStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
};