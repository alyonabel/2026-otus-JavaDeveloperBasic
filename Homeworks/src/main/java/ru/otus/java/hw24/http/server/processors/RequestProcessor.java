package ru.otus.java.hw24.http.server.processors;

import ru.otus.java.hw24.http.server.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;

public interface RequestProcessor {
    void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException;
}
