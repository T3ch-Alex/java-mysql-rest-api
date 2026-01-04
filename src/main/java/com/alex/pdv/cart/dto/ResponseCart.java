package com.alex.pdv.cart.dto;

import java.util.List;

import com.alex.pdv.cart.Cart;

public record ResponseCart(Cart cart, String message, List<String> errors) {
}
