package ru.otus.java.hw24.http.server.processors;

import ru.otus.java.hw24.http.server.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class DefaultInternalServerErrorRequestProcessor implements RequestProcessor {
    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {
        String response = "" + "HTTP/1.1 500 Internal Server Error\r\n" + "Content-Type: text/html\r\n" + "\r\n" + "<html><body><h1>Page not found</h1></body></html>";

        outputStream.write(response.getBytes(StandardCharsets.UTF_8));
    }
}
