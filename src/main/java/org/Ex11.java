package org;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Ex11 {

    public static void main(String[] args)throws Exception{

        Scanner scanner = new Scanner(System.in);

        HttpClient client = HttpClient.newHttpClient();

        String url = "http://127.0.0.1:8080/api/echo";

        System.out.println("Enter your message:");
        String message = scanner.nextLine();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type","text/plain")
                .GET()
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
//- POST: Στέλνει δεδομένα στο σώμα του HTTP request.
//- GET: Χρησιμοποιείται για την ανάκτηση πληροφοριών και δεν στέλνει εδώ το μήνυμα στο request body.
//- Το endpoint /api/echo περιμένει δεδομένα για να επιστρέψει το μήνυμα.
//Επομένως, ο server μπορεί να επιστρέψει HTTP 200, αλλά το σώμα της απάντησης να είναι κενό.