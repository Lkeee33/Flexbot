package com.amazon.identity.auth.device;

import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.net.Socket;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: DCP */
/* JADX INFO: loaded from: classes24.dex */
final class x0 {
    public static void a(Socket socket) {
        if (!(socket instanceof SSLSocket)) {
            throw new SecurityException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("SSLSocket is required, ", socket.getClass().getCanonicalName(), " is not supported"));
        }
        SSLSocket sSLSocket = (SSLSocket) socket;
        String[] supportedProtocols = sSLSocket.getSupportedProtocols();
        String[] strArr = new String[supportedProtocols.length];
        int i2 = 0;
        for (String str : supportedProtocols) {
            if ("TLSv1.2".equals(str) || "TLSv1.3".equals(str)) {
                strArr[i2] = str;
                i2++;
            }
        }
        if (i2 == 0) {
            throw new SecurityException("Device does not support TLS");
        }
        String[] strArr2 = new String[i2];
        System.arraycopy(strArr, 0, strArr2, 0, i2);
        sSLSocket.setEnabledProtocols(strArr2);
    }
}
