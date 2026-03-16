package com.kaffeeautomat;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;

public class SupabaseClient {

    private final boolean configured;
    private final String restPrefix;
    private final String serviceKey;

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public SupabaseClient() {
        String url = System.getenv("SUPABASE_URL");
        String key = System.getenv("SUPABASE_SERVICE_ROLE_KEY");

        if (url == null || url.isBlank() || key == null || key.isBlank()) {
            this.configured = false;
            this.restPrefix = null;
            this.serviceKey = null;
            System.err.println("Supabase configuration missing. Please set SUPABASE_URL and SUPABASE_SERVICE_ROLE_KEY.");
        } else {
            this.configured = true;
            this.restPrefix = ensureRestPrefix(url);
            this.serviceKey = key;
        }
    }

    public boolean saveSale(String produkt, double preis, double cashPayment, double cardPayment) {
        if (!configured) {
            System.err.println("Supabase not configured, sale is not recorded.");
            return false;
        }

        ObjectNode payload = objectMapper.createObjectNode();
        payload.put("produkt", produkt);
        payload.put("preis", preis);
        payload.put("barzahlung", cashPayment);
        payload.put("kartenzahlung", cardPayment);
        payload.put("zeitstempel", Instant.now().toString());

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(tableUrl("verkaeufe")))
                .header("apikey", serviceKey)
                .header("Authorization", "Bearer " + serviceKey)
                .header("Content-Type", "application/json")
                .header("Prefer", "return=minimal")
                .POST(HttpRequest.BodyPublishers.ofString(payload.toString()))
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                return true;
            }
            System.err.printf("Supabase saveSale failed (status=%d) response=%s%n", response.statusCode(), response.body());
        } catch (IOException e) {
            System.err.println("Supabase saveSale failed: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Supabase saveSale interrupted");
        }
        return false;
    }

    private static String ensureRestPrefix(String url) {
        String normalized = url;
        if (normalized.endsWith("/rest/v1/")) {
            return normalized;
        }
        if (normalized.endsWith("/rest/v1")) {
            return normalized + "/";
        }
        if (normalized.endsWith("/")) {
            normalized = normalized.substring(0, normalized.length() - 1);
        }
        return normalized + "/rest/v1/";
    }

    private String tableUrl(String table) {
        return restPrefix + table;
    }
    public boolean isConfigured() {
        return configured;
    }
}

