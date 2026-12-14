package com.amazon.geo.client.navigation;

import java.util.HashMap;

/* JADX INFO: loaded from: classes24.dex */
public abstract class Http {
    public abstract void cancelRequest(long j2);

    public abstract long getUrl(String str, HashMap<String, String> map, HttpCallback httpCallback, NetworkService networkService);

    public abstract long postUrl(String str, String str2, HashMap<String, String> map, HttpCallback httpCallback, NetworkService networkService, boolean z2);

    public abstract long retryableGetUrl(String str, HashMap<String, String> map, HttpCallback httpCallback, NetworkService networkService, byte b2, int i2, int i3, float f2);

    public abstract long retryablePostUrl(String str, String str2, HashMap<String, String> map, HttpCallback httpCallback, NetworkService networkService, boolean z2, byte b2, int i2, int i3, float f2);
}
