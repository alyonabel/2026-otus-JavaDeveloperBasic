package ru.otus.java.hw24.http.server.application.services;

import ru.otus.java.hw24.http.server.application.dtos.CreateItemDtoRq;
import ru.otus.java.hw24.http.server.application.dtos.ItemDtoRs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ItemService {
    private List<ItemDtoRs> items;


    public ItemService() {
        this.items = new ArrayList<>(Arrays.asList(
                new ItemDtoRs(1L, "Item_1", 200),
                new ItemDtoRs(2L, "Item_2", 250)));
    }

    public List<ItemDtoRs> getAllItems() {
        return Collections.unmodifiableList(items);
    }

    public ItemDtoRs addItem(CreateItemDtoRq createItemDtoRq) {
        ItemDtoRs item = new ItemDtoRs(
                items.stream().mapToLong(ItemDtoRs::id).max().orElse(0L) + 1, //берёт все id и ищет максимальный,потом прибавляет 1. Если список пустой, то 0 и добавляет 1.
                createItemDtoRq.title(),
                createItemDtoRq.price()
        );
        items.add(item);
        return item;
    }

    public ItemDtoRs getItemById(Long id) {
        return items.stream().
                filter(item -> item.id().equals(id))
                .findFirst().
                orElse(null);
    }
}
