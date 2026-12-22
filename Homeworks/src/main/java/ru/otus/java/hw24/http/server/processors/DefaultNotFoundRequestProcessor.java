package ru.otus.java.hw24.http.server.processors;

import ru.otus.java.hw24.http.server.HttpRequest;
import ru.otus.java.hw24.http.server.HttpResponse;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class DefaultNotFoundRequestProcessor implements RequestProcessor {
    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {
        HttpResponse httpResponse = new HttpResponse(
                404,
                "Not Found",
                "text/html",
                "<html><body><h1>Page not found</h1></body></html>"
        );
        httpResponse.send(outputStream);
    }
}
