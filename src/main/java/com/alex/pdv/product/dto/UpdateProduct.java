package com.alex.pdv.product.dto;

import java.math.BigDecimal;
import java.util.Optional;

public record UpdateProduct(
        Optional<String> name,
        Optional<BigDecimal> priceSell,
        Optional<BigDecimal> priceCost) {
}