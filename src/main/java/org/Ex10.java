package org;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Ex10 {

    public static void main(String[] args)throws Exception{

        Scanner scanner = new Scanner(System.in);

        HttpClient client = HttpClient.newHttpClient();

        String url = "http://127.0.0.1:8080/api/echo";

        System.out.println("Enter your message:");
        String message = scanner.nextLine();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type","text/plain")
                .POST(HttpRequest.BodyPublishers.ofString(message))
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("Status: " +response.statusCode());
        System.out.println("Server response:" + response.body());

        scanner.close();
    }
}
