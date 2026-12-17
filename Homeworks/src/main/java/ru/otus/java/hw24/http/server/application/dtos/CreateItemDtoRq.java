package ru.otus.java.hw24.http.server.application.dtos;

public record CreateItemDtoRq(
        String title,
        int price
) {
}
