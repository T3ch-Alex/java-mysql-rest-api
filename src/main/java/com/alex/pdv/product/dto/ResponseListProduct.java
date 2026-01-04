package com.alex.pdv.product.dto;

import java.util.List;

import com.alex.pdv.product.Product;

public record ResponseListProduct(List<Product> products, String message, List<String> errors) {

}
