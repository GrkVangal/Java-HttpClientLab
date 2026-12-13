package org;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Ex8and9 {
    public static void main(String[] args) throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        String url = "http://127.0.0.1:8080/api/students";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );
        if (response.statusCode() == 200) {
            System.out.println("HTTP Status: "
                    + response.statusCode());

            System.out.println("Students:");

            System.out.println(response.body());
        } else {
                System.out.println("Unable to retrieve student data");
                }
    }

}
