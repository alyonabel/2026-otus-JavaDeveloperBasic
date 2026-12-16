package ru.otus.java.hw23.http.server.processors;

import org.example.lessons.les23.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;

public interface RequestProcessor {
    void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException;
}
