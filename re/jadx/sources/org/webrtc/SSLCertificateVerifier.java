package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
public interface SSLCertificateVerifier {
    @CalledByNative
    boolean verify(byte[] bArr);
}
