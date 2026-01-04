package com.alex.pdv.item.dto;

import java.math.BigDecimal;
import java.util.Optional;

public record UpdateItem(
        Optional<BigDecimal> quantity) {
}