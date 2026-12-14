package com.scandit.datacapture.core.internal.module.framesave;

import com.scandit.datacapture.core.framesave.FileFormat;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBurstFrameSaveConfiguration {

    @DjinniGenerated
    public static final class CppProxy extends NativeBurstFrameSaveConfiguration {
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

    public static native NativeBurstFrameSaveConfiguration forLocalStorage(String str, int i2, FileFormat fileFormat, String str2);

    public static native NativeBurstFrameSaveConfiguration forRemoteStagingStorage(int i2, FileFormat fileFormat, String str);

    public static native NativeBurstFrameSaveConfiguration forRemoteStorage(int i2, FileFormat fileFormat, String str);
}
