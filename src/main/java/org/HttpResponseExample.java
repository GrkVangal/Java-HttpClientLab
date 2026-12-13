package org;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpResponseExample {
    public static void main (String[] args) throws  Exception{

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://www.youtube.com"))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        System.out.println("HTTP status:");
        System.out.println(response.statusCode());

        System.out.println("Http Headers:");
        System.out.println(response.headers().map());

        System.out.println("Responce Body :");
        System.out.println(response.body());


    }
}
