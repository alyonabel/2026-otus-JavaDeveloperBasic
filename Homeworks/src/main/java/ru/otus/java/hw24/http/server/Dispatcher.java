package ru.otus.java.hw24.http.server;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.otus.java.hw24.http.server.application.processors.CalculateRequestProcessor;
import ru.otus.java.hw24.http.server.application.processors.CreateItemsRequestProcessor;
import ru.otus.java.hw24.http.server.application.processors.HelloRequestProcessor;
import ru.otus.java.hw24.http.server.application.processors.GetItemsRequestProcessor;
import ru.otus.java.hw24.http.server.application.services.ItemService;
import ru.otus.java.hw24.http.server.exceptions.BadRequestException;
import ru.otus.java.hw24.http.server.processors.*;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class Dispatcher {
    private RequestProcessor defaultNotFoundProcessor;
    private RequestProcessor defaultInternalServerErrorProcessor;
    private RequestProcessor defaultStaticResourceProcessor;
    private Map<String, RequestProcessor> router;

    private static final Logger logger =
            LogManager.getLogger(HttpServer.class);

    public Dispatcher() {
        ItemService itemService = new ItemService();//не особо правильное расположение, но для этого сервиса так
        this.router = new HashMap<>();
        this.router.put("GET /hello", new HelloRequestProcessor());
        this.router.put("GET /calculate", new CalculateRequestProcessor());
        this.router.put("GET /api/v1/items", new GetItemsRequestProcessor(itemService));
        this.router.put("POST /api/v1/items", new CreateItemsRequestProcessor(itemService));
        this.defaultNotFoundProcessor = new DefaultNotFoundRequestProcessor();
        this.defaultInternalServerErrorProcessor = new DefaultInternalServerErrorRequestProcessor();
        this.defaultStaticResourceProcessor = new DefaultStaticResourceRequestProcessor();
    }

    public void execute(HttpRequest httpRequest, OutputStream outputStream) {
        try {
            if (Files.exists(Path.of("Homeworks", "static", httpRequest.getUri().substring(1)))){
                defaultStaticResourceProcessor.process(httpRequest, outputStream);
                return;
            }
            if (!router.containsKey(httpRequest.getRoutingKey())) {
                logger.info("Маршрут не найден: {}",
                        httpRequest.getRoutingKey());
                defaultNotFoundProcessor.process(httpRequest, outputStream);
                return;
            }
            router.get(httpRequest.getRoutingKey()).process(httpRequest, outputStream);

        } catch (BadRequestException e) {
            logger.warn("Некорректный запрос: {}", e.getMessage());
            String response = "" + "HTTP/1.1 400 Bad request\r\n" + "Content-Type: text/html;charset=utf-8\r\n" +
                    "\r\n" + "<html><body><h1>" + e.getMessage() + "</h1><h2>Demo course Java Developer</h2></body></html>";
            try {
                outputStream.write(response.getBytes(StandardCharsets.UTF_8));
            } catch (IOException ex) {
                logger.error("Не удалось отправить ответ 400", ex);
                           }
        } catch (Exception e) {
            logger.error("Ошибка обработки HTTP-запроса", e);
            try {
                defaultInternalServerErrorProcessor.process(httpRequest, outputStream);
            } catch (IOException ex) {
                logger.error("Не удалось отправить ответ 500", ex);
            }
        }
    }
}
