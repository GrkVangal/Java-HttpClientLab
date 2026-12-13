package org;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpHeadersExample {

    public static void main(String[] args) throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://www.youtube.com"))
                .header("Accept", "text/html")
                .header("User-Agent", "JavaStudentClient/1.0")
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        System.out.println("Status: " + response.statusCode());

        String contentType = response.headers()
                .firstValue("Content-Type")
                .orElse("Unknown");

        System.out.println("Content Type: " + contentType);
    }
}

