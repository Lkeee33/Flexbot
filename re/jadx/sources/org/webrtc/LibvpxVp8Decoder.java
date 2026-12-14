package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
public class LibvpxVp8Decoder extends WrappedNativeVideoDecoder {
    public static native long nativeCreateDecoder(long j2);

    @Override // org.webrtc.WrappedNativeVideoDecoder, org.webrtc.VideoDecoder
    public long createNative(long j2) {
        return nativeCreateDecoder(j2);
    }
}
