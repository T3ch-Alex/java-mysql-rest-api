package com.alex.pdv.product.dto;

import java.math.BigDecimal;

public record CreateProduct(
        String name,
        String sku,
        BigDecimal priceSell,
        BigDecimal priceCost,
        BigDecimal stock,
        String un) {
}
