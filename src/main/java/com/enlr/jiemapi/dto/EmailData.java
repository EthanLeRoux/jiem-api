package com.enlr.jiemapi.dto;

import lombok.Getter;

import java.util.Map;

@Getter
public class EmailData {
    private final String id;
    private final String snippet;
    private final Map<String, String> headers;
    private final String body;

    public EmailData(String id, String snippet, Map<String, String> headers, String body) {
        this.id = id;
        this.snippet = snippet;
        this.headers = headers;
        this.body = body;
    }

    // helper to fetch a specific header like "Subject" or "From"
    public String getHeader(String headerName) {
        return headers.getOrDefault(headerName.toLowerCase(), "");
    }
}