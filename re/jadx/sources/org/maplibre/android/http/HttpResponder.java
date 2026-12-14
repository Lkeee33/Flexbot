package org.maplibre.android.http;

/* JADX INFO: loaded from: classes21.dex */
public interface HttpResponder {
    void handleFailure(int i2, String str);

    void onResponse(int i2, String str, String str2, String str3, String str4, String str5, String str6, byte[] bArr);
}
