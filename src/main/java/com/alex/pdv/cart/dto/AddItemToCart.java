package com.alex.pdv.cart.dto;

import java.math.BigDecimal;

public record AddItemToCart(
        Long productId,
        BigDecimal quantity) {
}