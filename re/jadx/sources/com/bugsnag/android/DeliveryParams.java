package com.bugsnag.android;

import java.util.Map;

/* JADX INFO: compiled from: DeliveryParams.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class DeliveryParams {
    public final String endpoint;
    public final Map<String, String> headers;

    public DeliveryParams(String str, Map<String, String> map) {
        this.endpoint = str;
        this.headers = map;
    }
}
