package org.apache.http.client;

import java.io.IOException;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpRequestBase;

/* JADX INFO: loaded from: classes20.dex */
public interface HttpClient {
    HttpResponse execute(HttpRequestBase httpRequestBase) throws IOException;
}
