package com.alex.pdv.item;

import java.util.List;

import org.springframework.stereotype.Service;

import com.alex.pdv.item.dto.CreateItem;
import com.alex.pdv.item.dto.ResponseItem;
import com.alex.pdv.item.dto.ResponseListItem;
import com.alex.pdv.item.dto.UpdateItem;

@Service
public class ItemService {
    private final ItemRepository repository;

    public ItemService(ItemRepository repository) {
        this.repository = repository;
    }

    public ResponseListItem getAll() {
        List<Item> list = this.repository.findAll();
        return new ResponseListItem(list, "Lista de itens retornados com sucesso!",
                null);
    }

    public ResponseItem getById(Long id) {
        Item item = this.repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Item não encontrado"));
        return new ResponseItem(item, "Item encontrado com sucesso!", null);
    }

    public ResponseItem create(CreateItem data) {
        Item item = new Item(data.product(), data.quantity(), data.un());

        Item created = this.repository.save(item);

        return new ResponseItem(created, "Item criado com sucesso!", null);
    }

    public ResponseItem update(Long id, UpdateItem data) {
        Item productExists = this.getById(id).item();

        productExists.update(data);

        Item updated = this.repository.save(productExists);

        return new ResponseItem(updated, "Item atualizado com sucesso!", null);
    }

    public ResponseItem delete(Long id) {
        Item productExists = this.getById(id).item();

        this.repository.delete(productExists);

        return new ResponseItem(productExists, "Item removido com sucesso!", null);
    }

}
