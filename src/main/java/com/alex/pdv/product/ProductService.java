package com.alex.pdv.product;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alex.pdv.product.dto.CreateProduct;
import com.alex.pdv.product.dto.ResponseListProduct;
import com.alex.pdv.product.dto.ResponseProduct;
import com.alex.pdv.product.dto.UpdateProduct;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public ResponseListProduct getAll() {
        List<Product> list = this.repository.findAll();
        return new ResponseListProduct(list, "Lista de produtos retornados com sucesso!",
                null);
    }

    public ResponseProduct getById(Long id) {
        Product product = this.repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Produto não encontrado"));
        return new ResponseProduct(product, "Produto encontrado com sucesso!", null);
    }

    public ResponseProduct create(CreateProduct data) {
        Product product = new Product(data.name(), data.sku(), data.priceSell(), data.priceCost(), data.stock(),
                data.un());

        Product created = this.repository.save(product);

        return new ResponseProduct(created, "Produto criado com sucesso!", null);
    }

    public ResponseProduct update(Long id, UpdateProduct data) {
        Product productExists = this.getById(id).product();

        productExists.update(data);

        Product updated = this.repository.save(productExists);

        return new ResponseProduct(updated, "Produto atualizado com sucesso!", null);
    }

    public ResponseProduct delete(Long id) {
        Product productExists = this.getById(id).product();

        this.repository.delete(productExists);

        return new ResponseProduct(productExists, "Produto removido com sucesso!", null);
    }

}
