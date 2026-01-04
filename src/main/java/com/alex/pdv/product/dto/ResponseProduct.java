package com.alex.pdv.product.dto;

import java.util.List;

import com.alex.pdv.product.Product;

public record ResponseProduct(Product product, String message, List<String> errors) {
}
