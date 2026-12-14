package com.amazon.identity.auth.request;

import android.net.Uri;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public abstract class a<T extends HttpURLConnection> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f3064a;

    public a(T t2) {
        this.f3064a = t2;
    }

    public abstract byte[] getBody();

    public String getHeader(String str) {
        return this.f3064a.getRequestProperty(str);
    }

    public Map<String, List<String>> getHeaders() {
        return this.f3064a.getRequestProperties();
    }

    public String getHttpVerb() {
        return this.f3064a.getRequestMethod();
    }

    public Uri getUri() {
        return Uri.parse(this.f3064a.getURL().toString());
    }

    public T getUrlConnection() {
        return this.f3064a;
    }

    public void setHeader(String str, String str2) {
        this.f3064a.setRequestProperty(str, str2);
    }
}
