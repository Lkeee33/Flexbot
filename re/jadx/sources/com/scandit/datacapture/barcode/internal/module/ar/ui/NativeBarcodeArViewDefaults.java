package com.scandit.datacapture.barcode.internal.module.ar.ui;

import com.scandit.datacapture.core.common.geometry.Anchor;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeBarcodeArViewDefaults {

    @DjinniGenerated
    public static final class CppProxy extends NativeBarcodeArViewDefaults {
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

    public static native Anchor defaultCameraSwitchControlPosition();

    public static native boolean defaultShouldShowCameraSwitchControl();

    public static native boolean defaultShouldShowTorchControl();

    public static native boolean defaultShouldShowZoomControl();

    public static native Anchor defaultTorchControlPosition();

    public static native Anchor defaultZoomControlPosition();
}
