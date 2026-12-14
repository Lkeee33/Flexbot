package org.webrtc;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes21.dex */
public class JniCommon {
    public static native void nativeAddRef(long j2);

    public static native ByteBuffer nativeAllocateByteBuffer(int i2);

    public static native void nativeFreeByteBuffer(ByteBuffer byteBuffer);

    public static native void nativeReleaseRef(long j2);
}
