package com.example.sharedu;

import org.springframework.web.client.RestClient;

/**
 * Tiny HTTP client wrapper to create realistic cross-repo call edges.
 * Uses Spring 6 RestClient (available via spring-web dependency).
 */
public class ExternalQuoteClient {
    private final RestClient restClient;

    public ExternalQuoteClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public String fetchQuote() {
        // Free, simple endpoint; safe even if offline (we fall back in consumer-service).
        return restClient.get()
                .uri("https://api.quotable.io/random")
                .retrieve()
                .body(String.class);
    }
}
