package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
public final class IceCandidateErrorEvent {
    public final String address;
    public final int errorCode;
    public final String errorText;
    public final int port;
    public final String url;

    @CalledByNative
    public IceCandidateErrorEvent(String str, int i2, String str2, int i3, String str3) {
        this.address = str;
        this.port = i2;
        this.url = str2;
        this.errorCode = i3;
        this.errorText = str3;
    }
}
