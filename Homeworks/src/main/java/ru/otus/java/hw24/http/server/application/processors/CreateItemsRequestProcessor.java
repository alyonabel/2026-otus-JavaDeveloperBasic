package ru.otus.java.hw24.http.server.application.processors;

import com.google.gson.Gson;
import ru.otus.java.hw24.http.server.HttpRequest;
import ru.otus.java.hw24.http.server.application.dtos.CreateItemDtoRq;
import ru.otus.java.hw24.http.server.application.dtos.ItemDtoRs;
import ru.otus.java.hw24.http.server.application.services.ItemService;
import ru.otus.java.hw24.http.server.processors.RequestProcessor;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class CreateItemsRequestProcessor implements RequestProcessor {

    private ItemService itemService;

    public CreateItemsRequestProcessor(ItemService itemService) {
        this.itemService = itemService;
    }

    //Обработчик создания items
    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {
        //POST /api/v1/items
        //{
        // "title":"demo",
        // "price":20
        //}
        Gson gson = new Gson();
        CreateItemDtoRq createItemDtoRq = gson.fromJson(httpRequest.getBody(), CreateItemDtoRq.class);
        ItemDtoRs newItem = itemService.addItem(createItemDtoRq); //присваивает id и сохраняет себе в список
        String response = "" + "HTTP/1.1 200 OK\r\n" +
                "Content-Type: application/json\r\n" +
                "\r\n" + gson.toJson(newItem);
        outputStream.write(response.getBytes(StandardCharsets.UTF_8));
    }
}
