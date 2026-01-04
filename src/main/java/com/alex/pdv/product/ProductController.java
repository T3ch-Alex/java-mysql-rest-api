package com.alex.pdv.product;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alex.pdv.product.dto.CreateProduct;
import com.alex.pdv.product.dto.ResponseListProduct;
import com.alex.pdv.product.dto.ResponseProduct;
import com.alex.pdv.product.dto.UpdateProduct;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseListProduct getProducts() {
        return this.service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseProduct getProductById(@PathVariable Long id) {
        return this.service.getById(id);
    }

    @PostMapping
    public ResponseProduct createProduct(@RequestBody CreateProduct data) {
        return this.service.create(data);
    }

    @PatchMapping("/{id}")
    public ResponseProduct updateProduct(@PathVariable Long id, @RequestBody UpdateProduct data) {
        return this.service.update(id, data);
    }

    @DeleteMapping("/{id}")
    public ResponseProduct delete(@PathVariable Long id) {
        return this.service.delete(id);
    }
}
