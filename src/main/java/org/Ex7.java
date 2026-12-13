package org;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Ex7 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        HttpClient client = HttpClient.newHttpClient();

        System.out.println("Java HTTP Client");
        System.out.println("----------------");

        while (true) {

            System.out.println("\nEnter website URL or write exit:");

            String url = scanner.nextLine();

            if (url.trim().equalsIgnoreCase("exit")) {
                System.out.println("Program terminated.");
                break;
            }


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
            } else {
                System.out.println("Request was not successful");
            }

            System.out.println(response.body());
        }
    }
}
