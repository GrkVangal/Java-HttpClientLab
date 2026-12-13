
package org;

import com.sun.net.httpserver.HttpServer;

import java.net.InetSocketAddress;
import java.io.IOException;
import java.io.OutputStream;

public class ApiServer {

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8080), 0);

        server.createContext("/api/students", exchange -> {

            String json = """
                    [
                        {"id":1,"name":"Aggelos","age":22},
                        {"id":2,"name":"Maria","age":21},
                        {"id":3,"name":"Nikos","age":23}
                    ]
                    """;

            exchange.getResponseHeaders().set(
                    "Content-Type", "application/json; charset=UTF-8");

            exchange.sendResponseHeaders(
                    200, json.getBytes(java.nio.charset.StandardCharsets.UTF_8).length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(json.getBytes(java.nio.charset.StandardCharsets.UTF_8));
            }
        });

        server.start();

        System.out.println("API Server started!");
        System.out.println("URL: http://127.0.0.1:8080/api/students");
    }
}
