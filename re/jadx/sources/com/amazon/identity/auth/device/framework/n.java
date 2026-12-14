package com.amazon.identity.auth.device.framework;

import android.content.Context;
import com.amazon.identity.auth.device.n5;
import com.amazon.identity.auth.device.o7;
import com.amazon.identity.auth.device.wc;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class n {
    public static HttpURLConnection a(URL url, RetryLogic retryLogic, wc wcVar, Context context) throws IOException {
        if (url == null) {
            throw new IllegalArgumentException("Must Specify a URL");
        }
        URLConnection uRLConnectionA = n5.a(url);
        if (uRLConnectionA instanceof HttpsURLConnection) {
            return new m(url, retryLogic, wcVar, context);
        }
        if (!(uRLConnectionA instanceof HttpURLConnection)) {
            throw new IllegalArgumentException("Url must be an Https Url");
        }
        o7.a("RetryableURLConnection", "RetryableURLConnection no longer supports HTTP URLs, switch to HTTPS.", "OpenConnection:Failed");
        throw new IllegalArgumentException("Must Use Https Url");
    }
}
