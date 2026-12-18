package ru.otus.java.hw24.http.server.application.processors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.otus.java.hw24.http.server.HttpRequest;
import ru.otus.java.hw24.http.server.HttpResponse;
import ru.otus.java.hw24.http.server.HttpServer;
import ru.otus.java.hw24.http.server.exceptions.BadRequestException;
import ru.otus.java.hw24.http.server.processors.RequestProcessor;

import java.io.IOException;
import java.io.OutputStream;

public class CalculateRequestProcessor implements RequestProcessor {

    private static final Logger logger =
            LogManager.getLogger(HttpServer.class);

    //calculate?a=10&b=12
    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {
        if (!httpRequest.containsParameter("a")) {
            throw new BadRequestException("Отсутствует обязательная параметр запроса 'a'");
        }
        if (!httpRequest.containsParameter("b")) {
            throw new BadRequestException("Отсутствует обязательная параметр запроса 'b'");
        }
        int a, b;
        try {
            a = Integer.parseInt(httpRequest.getParam("a"));
        } catch (NumberFormatException e) {
            throw new BadRequestException("Неправильный формат параметра 'a'");
        }

        try {
            b = Integer.parseInt(httpRequest.getParam("b"));
        } catch (NumberFormatException e) {
            throw new BadRequestException("Неправильный формат параметра 'b'");
        }

        String result = a + " + " + b + " = " + (a + b);

        HttpResponse httpResponse = new HttpResponse(
                200,
                "OK",
                "text/html",
                "<html><body><h1>" + result + "</h1><h2>Demo course Java Developer</h2></body></html>"
        );

        httpResponse.send(outputStream);
    }
}
