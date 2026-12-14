package com.android.volley;

/* JADX INFO: loaded from: classes26.dex */
public class VolleyError extends Exception {
    public final NetworkResponse networkResponse;
    public long networkTimeMs;

    public VolleyError() {
        this.networkResponse = null;
    }

    public VolleyError(NetworkResponse networkResponse) {
        this.networkResponse = networkResponse;
    }

    public VolleyError(Exception exc) {
        super(exc);
        this.networkResponse = null;
    }
}
