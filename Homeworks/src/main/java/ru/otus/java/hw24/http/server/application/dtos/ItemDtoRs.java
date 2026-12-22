package ru.otus.java.hw24.http.server.application.dtos;

import java.math.BigDecimal;

public record ItemDtoRs(
        Long id,
        String title,
        int price
        ) {
}
