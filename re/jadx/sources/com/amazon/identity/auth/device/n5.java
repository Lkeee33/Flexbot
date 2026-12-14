package com.amazon.identity.auth.device;

import com.amazon.identity.auth.device.env.EnvironmentUtils;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
public final class n5 {
    public static URLConnection a(URL url) throws IOException {
        if (url == null) {
            throw new IllegalArgumentException("Null url is not allowed");
        }
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (EnvironmentUtils.isCurrentEnvironmentProd() && (uRLConnectionOpenConnection instanceof HttpsURLConnection)) {
            ((HttpsURLConnection) uRLConnectionOpenConnection).setSSLSocketFactory(m5.f2087a);
        }
        return uRLConnectionOpenConnection;
    }
}
