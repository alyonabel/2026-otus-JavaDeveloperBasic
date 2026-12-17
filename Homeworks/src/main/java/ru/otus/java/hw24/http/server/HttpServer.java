package ru.otus.java.hw24.http.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HttpServer {

    private final int port;
    private final Dispatcher dispatcher;
    private final ExecutorService executorService = Executors.newFixedThreadPool(5);

    public HttpServer(int port) {
        this.port = port;
        this.dispatcher = new Dispatcher();
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Сервер запущен на порту: " + port);
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Клиент подключился");
                executorService.execute(() -> {
                    try (socket) {
                        System.out.println("Начало обработки, имя потока: "
                                + Thread.currentThread().getName());
                        byte[] buffer = new byte[8192];
                        int n = socket.getInputStream().read(buffer);
                        if (n < 1) {
                            System.out.println(
                                    "Получен пустой запрос, длина: " + n);
                            return;
                        }

                        String rawRequest = new String(buffer, 0, n);
                        HttpRequest request = new HttpRequest(rawRequest);
                        request.info(true);

                        //Возврат ответа на запрос клиента (браузера)
                        dispatcher.execute(request, socket.getOutputStream());

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            executorService.shutdown();
        }
    }
}


