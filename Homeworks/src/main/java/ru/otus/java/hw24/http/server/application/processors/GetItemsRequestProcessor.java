package ru.otus.java.hw24.http.server.application.processors;

import com.google.gson.Gson;
import ru.otus.java.hw24.http.server.HttpRequest;
import ru.otus.java.hw24.http.server.HttpResponse;
import ru.otus.java.hw24.http.server.application.dtos.GetItemsDtoRs;
import ru.otus.java.hw24.http.server.application.dtos.ItemDtoRs;
import ru.otus.java.hw24.http.server.application.services.ItemService;
import ru.otus.java.hw24.http.server.exceptions.BadRequestException;
import ru.otus.java.hw24.http.server.processors.RequestProcessor;

import java.io.IOException;
import java.io.OutputStream;

public class GetItemsRequestProcessor implements RequestProcessor {
    private ItemService itemService;

    public GetItemsRequestProcessor(ItemService itemService) {
        this.itemService = itemService;
    }

    @Override
    public void process(HttpRequest httpRequest, OutputStream outputStream) throws IOException {
        //GET /api/v1/items?id=1
        Gson gson = new Gson();
        HttpResponse httpResponse;
        if (httpRequest.containsParameter("id")) {
            Long id;
            try {
                id = Long.parseLong(httpRequest.getParam("id"));
            } catch (NumberFormatException e) {
                throw new BadRequestException("Неправильный формат параметра 'id'");
            }
            ItemDtoRs oneItemDtoRs = itemService.getItemById(id);
            if (oneItemDtoRs == null) {

                httpResponse = new HttpResponse(
                        404,
                        "Not Found",
                        "text/plain",
                        "Товар с id " + id + " не найден"
                );
            } else {
                httpResponse = new HttpResponse(
                        200,
                        "OK",
                        oneItemDtoRs
                );
            }
        }//GET /api/v1/items
        else {
            GetItemsDtoRs allPaymentsDtoRs = new GetItemsDtoRs(itemService.getAllItems());

            httpResponse = new HttpResponse(
                    200,
                    "OK",
                    allPaymentsDtoRs
            );
        }
        httpResponse.send(outputStream);
    }
}
