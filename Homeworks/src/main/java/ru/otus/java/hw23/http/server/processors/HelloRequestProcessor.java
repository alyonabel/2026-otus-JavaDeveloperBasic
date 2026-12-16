package ru.otus.java.hw23.http.server.processors;

import ru.otus.java.hw23.http.server.HttpRequest;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class HelloRequestProcessor implements RequestProcessor {
    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {
        String response = "" + "HTTP/1.1 200 OK\r\n" + "Content-Type: text/html\r\n" + "\r\n" + "<html><body><h1>Hello World!</h1><h2>Demo course Java Developer</h2></body></html>";

        outputStream.write(response.getBytes(StandardCharsets.UTF_8));
    }
}
