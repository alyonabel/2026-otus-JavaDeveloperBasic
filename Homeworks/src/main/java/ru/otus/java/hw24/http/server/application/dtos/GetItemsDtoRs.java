package ru.otus.java.hw24.http.server.application.dtos;

import java.util.List;

public record GetItemsDtoRs(
        List<ItemDtoRs> items
) {
}
