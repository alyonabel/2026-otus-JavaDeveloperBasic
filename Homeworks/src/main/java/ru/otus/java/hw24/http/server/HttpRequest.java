package ru.otus.java.hw24.http.server;

import java.security.PublicKey;
import java.util.HashMap;
import java.util.Map;

public class HttpRequest {

    private String rawRequest;
    private String method;
    private String uri;
    private String body;
    private Map<String, String> params;

    public boolean containsParameter (String key) {
        return params.containsKey(key);
    }

    public String getParam (String key){
        return params.get(key);
    }

    public String getUri() {
        return uri;
    }

    public String getBody() {
        return body;
    }

    public String getRoutingKey(){ //ключа маршрутизация, извлекает тип запроса и ресурс (GET calculate, POST...)
            return method + " " + uri;
    }

    public HttpRequest(String rawRequest){
        this.rawRequest=rawRequest;
        this.params = new HashMap<>();
        this.parse();
    }

    public void info(boolean showRarRequest){
        System.out.println("Method:" + method);
        System.out.println("URI:" + uri);
        System.out.println("Parameters: " + params);
        if(showRarRequest){
            System.out.println(rawRequest);
        }
    }

    private void parse(){
        int start = rawRequest.indexOf(' ');
        int end =  rawRequest.indexOf(' ', start +1);
        method = rawRequest.substring(0,start);
        uri = rawRequest.substring(start+1, end);
        if(uri.contains("?")){
            String [] tokens = uri.split("[?]");
            uri = tokens[0];
            String[]keyValues = tokens[1].split("&");
            for(String o: keyValues){
                String [] keyValue = o.split("=");
                params.put(keyValue[0],keyValue[1]);
            }
        }
       body = rawRequest.substring(rawRequest.indexOf("\r\n\r\n") + 4); ; //Однозанчное место где закончились Header и можно вычитывать body

    }
}
