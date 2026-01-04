package com.alex.pdv.item;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alex.pdv.item.dto.CreateItem;
import com.alex.pdv.item.dto.ResponseItem;
import com.alex.pdv.item.dto.ResponseListItem;
import com.alex.pdv.item.dto.UpdateItem;

@RestController
@RequestMapping("/items")
public class ItemController {
    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseListItem getItems() {
        return this.service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseItem getItemById(@PathVariable Long id) {
        return this.service.getById(id);
    }

    @PostMapping
    public ResponseItem createItem(@RequestBody CreateItem data) {
        return this.service.create(data);
    }

    @PatchMapping("/{id}")
    public ResponseItem updateItem(@PathVariable Long id, @RequestBody UpdateItem data) {
        return this.service.update(id, data);
    }

    @DeleteMapping("/{id}")
    public ResponseItem delete(@PathVariable Long id) {
        return this.service.delete(id);
    }
}
