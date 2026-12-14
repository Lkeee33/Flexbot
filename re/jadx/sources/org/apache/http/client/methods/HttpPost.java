package org.apache.http.client.methods;

import org.apache.http.annotation.NotThreadSafe;

/* JADX INFO: loaded from: classes20.dex */
@NotThreadSafe
public class HttpPost extends HttpEntityEnclosingRequestBase {
    public static final String METHOD_NAME = "POST";

    @Override // org.apache.http.client.methods.HttpRequestBase
    public final String getMethod() {
        return "POST";
    }
}
