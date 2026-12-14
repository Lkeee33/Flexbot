package com.amazon.rabbitmessagebroker;

/* JADX INFO: loaded from: classes17.dex */
public class ClaimCheckPayload {
    String compression;
    String id;

    public ClaimCheckPayload(String str, String str2) {
        this.id = str;
        this.compression = str2;
    }
}
