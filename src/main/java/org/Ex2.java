package org;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Ex2 {

    public static void main(String[] args) throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://www.youtube.com/"))
                .GET()
                .build();

        System.out.println("Connecting to server...\n");

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        System.out.println("HTTP Status: " + response.statusCode());

        if (response.statusCode() == 200) {
            System.out.println("Success!");
        } else {
            System.out.println("Request was not successful.");
        }
    }
}
