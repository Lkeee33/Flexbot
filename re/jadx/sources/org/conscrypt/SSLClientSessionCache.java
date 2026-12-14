package org.conscrypt;

import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes21.dex */
public interface SSLClientSessionCache {
    byte[] getSessionData(String str, int i2);

    void putSessionData(SSLSession sSLSession, byte[] bArr);
}
