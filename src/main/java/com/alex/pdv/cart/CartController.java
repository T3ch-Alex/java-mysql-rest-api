package com.alex.pdv.cart;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alex.pdv.cart.dto.AddItemToCart;
import com.alex.pdv.cart.dto.ResponseCart;
import com.alex.pdv.cart.dto.ResponseListCart;

@RestController
@RequestMapping("/carts")
public class CartController {
    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseCart create() {
        return this.service.create();
    }

    @GetMapping
    public ResponseListCart getAll() {
        return this.service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseCart getById(@PathVariable Long id) {
        return this.service.getById(id);
    }

    @PostMapping("/{id}/items")
    public ResponseCart addItem(
            @PathVariable Long id,
            @RequestBody AddItemToCart body) {
        return this.service.addItem(id, body);
    }

    @DeleteMapping("/{cartId}/items/{itemId}")
    public ResponseCart removeItem(
            @PathVariable Long cartId,
            @PathVariable Long itemId) {
        return this.service.removeItem(cartId, itemId);
    }

    @PostMapping("/{id}/checkout")
    public ResponseCart checkout(@PathVariable Long id) {
        return this.service.checkout(id);
    }
}
