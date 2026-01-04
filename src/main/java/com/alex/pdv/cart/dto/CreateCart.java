package com.alex.pdv.cart.dto;

import java.math.BigDecimal;

import com.alex.pdv.product.Product;

public record CreateCart(
                Product product,
                BigDecimal quantity,
                String un) {
}
