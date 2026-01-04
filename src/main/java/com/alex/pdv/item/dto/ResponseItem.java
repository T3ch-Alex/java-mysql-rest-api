package com.alex.pdv.item.dto;

import java.util.List;

import com.alex.pdv.item.Item;

public record ResponseItem(Item item, String message, List<String> errors) {
}
