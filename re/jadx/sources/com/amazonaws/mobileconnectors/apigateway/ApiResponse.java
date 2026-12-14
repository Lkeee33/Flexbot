package com.amazonaws.mobileconnectors.apigateway;

import com.amazonaws.http.HttpResponse;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public class ApiResponse {
    private final HttpResponse response;

    public ApiResponse(HttpResponse httpResponse) {
        this.response = httpResponse;
    }

    public InputStream getContent() throws IOException {
        return this.response.getContent();
    }

    public Map<String, String> getHeaders() {
        return this.response.getHeaders();
    }

    public InputStream getRawContent() throws IOException {
        return this.response.getRawContent();
    }

    public int getStatusCode() {
        return this.response.getStatusCode();
    }

    public String getStatusText() {
        return this.response.getStatusText();
    }
}
