package org;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) throws Exception{
        Scanner scanner = new Scanner(System.in);

        System.out.println("Java HTTP Client");
        System.out.println("----------------");
        System.out.println("Enter website URL: ");

        String url = scanner.nextLine();

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString());

        System.out.println("Request completed.");
        System.out.println("HTTP Status: " + response.statusCode());

        if (response.statusCode() >= 200 &&
            response.statusCode() <= 299) {
            System.out.println("Request Successful!");
        }else {
            System.out.println("Request was not successful");
        }

        System.out.println(response.body());
    }
}
