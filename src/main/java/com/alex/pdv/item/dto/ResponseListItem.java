package com.alex.pdv.item.dto;

import java.util.List;

import com.alex.pdv.item.Item;

public record ResponseListItem(List<Item> items, String message, List<String> errors) {

}
