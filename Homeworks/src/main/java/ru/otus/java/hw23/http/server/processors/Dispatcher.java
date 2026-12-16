package ru.otus.java.hw23.http.server.processors;

import ru.otus.java.hw23.http.server.HttpRequest;
import ru.otus.java.hw23.http.server.exceptions.BadRequestException;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class Dispatcher {
    private RequestProcessor defaultNotFoundProcessor;
    private RequestProcessor defaultInternalServerErrorProcessor;

    private Map<String, RequestProcessor> router;

    public Dispatcher() {
        this.router = new HashMap<>();
        this.router.put("/hello", new HelloRequestProcessor());
        this.router.put("/calculate", new CalculateRequestProcessor());
        this.defaultNotFoundProcessor = new DefaultNotFoundRequestProcessor();
        this.defaultInternalServerErrorProcessor = new DefaultInternalServerErrorRequestProcessor();
    }

    public void execute(HttpRequest httpRequest, OutputStream outputStream) {
        try {
            if (!router.containsKey(httpRequest.getUri())) {
                defaultNotFoundProcessor.process(httpRequest, outputStream);
                return;
            }
            router.get(httpRequest.getUri()).process(httpRequest, outputStream);

        } catch (BadRequestException e) {
            String response = "" + "HTTP/1.1 400 Bad request\r\n" + "Content-Type: text/html;charset=utf-8\r\n" +
                    "\r\n" + "<html><body><h1>" + e.getMessage() + "</h1><h2>Demo course Java Developer</h2></body></html>";
            try {
                outputStream.write(response.getBytes(StandardCharsets.UTF_8));
            } catch (IOException ex) {
                System.out.println("This is impossible!");
            }
        } catch (Exception e) {
            try {
                defaultInternalServerErrorProcessor.process(httpRequest, outputStream);
            } catch (IOException ex) {
                System.out.println("This is impossible!");
            }
        }
    }
}
