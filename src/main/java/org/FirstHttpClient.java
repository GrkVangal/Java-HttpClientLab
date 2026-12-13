package org;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class FirstHttpClient {
    public static  void  main(String[] args) throws IOException, URISyntaxException,InterruptedException {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest
                .newBuilder(new java.net.URI("https://www.youtube.com"))

                .GET()
                .build();
        HttpResponse<String>response=client
                .send(request,HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());

    }
}
