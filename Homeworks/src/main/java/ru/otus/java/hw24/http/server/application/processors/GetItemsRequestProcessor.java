package ru.otus.java.hw24.http.server.application.processors;

import com.google.gson.Gson;
import ru.otus.java.hw24.http.server.HttpRequest;
import ru.otus.java.hw24.http.server.application.dtos.GetItemsDtoRs;
import ru.otus.java.hw24.http.server.application.services.ItemService;
import ru.otus.java.hw24.http.server.processors.RequestProcessor;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class GetItemsRequestProcessor implements RequestProcessor {
    private ItemService itemService;

    public GetItemsRequestProcessor(ItemService itemService) {
        this.itemService = itemService;
    }

    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {
        //GET /api/v1/items
        Gson gson = new Gson();
        GetItemsDtoRs allPaymentsDtoRs = new GetItemsDtoRs(itemService.getAllItems());
        String response = "" + "HTTP/1.1 200 OK\r\n" +
                "Content-Type: application/json\r\n" +
                "\r\n" + gson.toJson(allPaymentsDtoRs);
        outputStream.write(response.getBytes(StandardCharsets.UTF_8));
    }
}
