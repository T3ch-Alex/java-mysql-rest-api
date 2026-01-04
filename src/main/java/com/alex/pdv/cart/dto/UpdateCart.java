package com.alex.pdv.cart.dto;

import java.math.BigDecimal;
import java.util.Optional;

public record UpdateCart(
                Optional<BigDecimal> quantity) {
}