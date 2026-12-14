package com.squareup.okhttp.internal.http;

import com.amazon.rabbit.android.dvic.business.photostore.PhotoHTTPURLNetworking;

/* JADX INFO: loaded from: classes19.dex */
public final class HttpMethod {
    private HttpMethod() {
    }

    public static boolean invalidatesCache(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals(PhotoHTTPURLNetworking.UPLOAD_REQUEST_METHOD) || str.equals("DELETE");
    }

    public static boolean permitsRequestBody(String str) {
        return requiresRequestBody(str) || str.equals("DELETE");
    }

    public static boolean requiresRequestBody(String str) {
        return str.equals("POST") || str.equals(PhotoHTTPURLNetworking.UPLOAD_REQUEST_METHOD) || str.equals("PATCH");
    }
}
