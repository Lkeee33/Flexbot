package com.scandit.datacapture.core.internal.sdk.common.geometry;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeAndroidImageBufferDecoder {

    @DjinniGenerated
    public static final class CppProxy extends NativeAndroidImageBufferDecoder {
        private final long nativeRef;

        private CppProxy(long j2) {
            new AtomicBoolean(false);
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);
    }

    public static native NativeImageBuffer toARGB32ImageBuffer(byte[] bArr, int i2, int i3, int i4);

    public static native NativeImageBuffer toBGRA32ImageBuffer(byte[] bArr, int i2, int i3, int i4);

    public static native NativeImageBuffer toNV21ImageBuffer(byte[] bArr, int i2, int i3);

    public static native NativeImageBuffer toRGBA32ImageBuffer(byte[] bArr, int i2, int i3, int i4);
}
