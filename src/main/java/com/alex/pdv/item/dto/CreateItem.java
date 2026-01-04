package com.alex.pdv.item.dto;

import java.math.BigDecimal;

import com.alex.pdv.product.Product;

public record CreateItem(
        Product product,
        BigDecimal quantity,
        String un) {
}
