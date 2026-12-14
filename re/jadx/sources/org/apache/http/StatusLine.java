package org.apache.http;

/* JADX INFO: loaded from: classes20.dex */
public interface StatusLine {
    ProtocolVersion getProtocolVersion();

    String getReasonPhrase();

    int getStatusCode();
}
