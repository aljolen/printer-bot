package io.github.aljolen.bot;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class PrinterServiceClient {

    private final HttpClient httpClient;
    private final String host;

    public PrinterServiceClient(HttpClient httpClient, String host) {
        this.httpClient = httpClient;
        this.host = host;
    }

    public void createJob(InputStream document){
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(new URI(host+"/printers/pdf/jobs?copies=1&name=doc"))
                    .POST(HttpRequest.BodyPublishers.ofInputStream(() -> document))
                    .build();

            httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        } catch (IOException | InterruptedException | URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
}
