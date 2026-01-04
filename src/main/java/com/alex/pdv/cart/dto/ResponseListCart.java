package com.alex.pdv.cart.dto;

import java.util.List;

import com.alex.pdv.cart.Cart;

public record ResponseListCart(List<Cart> carts, String message, List<String> errors) {

}
