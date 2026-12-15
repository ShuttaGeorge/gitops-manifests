package com.example.hello;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class HelloTest {

    @Test
    void testServerRespondsWithHelloWorld() throws IOException, InterruptedException {
        Hello instance = new Hello();
        assertNotNull(instance);

        HttpServer server = Hello.startServer(0);
        try {
            int port = server.getAddress().getPort();
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://127.0.0.1:" + port + "/"))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8)
            );

            assertEquals(200, response.statusCode());
            assertEquals("Hello, GitOps!\n", response.body());
        } finally {
            server.stop(0);
        }
    }
}
