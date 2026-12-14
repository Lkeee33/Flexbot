package org.webrtc;

/* JADX INFO: loaded from: classes21.dex */
public interface RefCounted {
    @CalledByNative
    void release();

    @CalledByNative
    void retain();
}
