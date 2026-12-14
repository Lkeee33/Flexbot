package com.scandit.datacapture.core.internal.module.ui;

import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeColor;
import com.scandit.datacapture.core.internal.sdk.ui.overlay.NativeDataCaptureOverlay;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeColorFillOverlay {

    @DjinniGenerated
    public static final class CppProxy extends NativeColorFillOverlay {
        static final /* synthetic */ boolean $assertionsDisabled = false;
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

        private native NativeDataCaptureOverlay native_asDataCaptureOverlay(long j2);

        private native NativeColor native_getColor(long j2);

        private native void native_setColor(long j2, NativeColor nativeColor);

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeColorFillOverlay
        public NativeDataCaptureOverlay asDataCaptureOverlay() {
            return native_asDataCaptureOverlay(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeColorFillOverlay
        public NativeColor getColor() {
            return native_getColor(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeColorFillOverlay
        public void setColor(NativeColor nativeColor) {
            native_setColor(this.nativeRef, nativeColor);
        }
    }

    public static native NativeColorFillOverlay create(NativeColor nativeColor);

    public abstract NativeDataCaptureOverlay asDataCaptureOverlay();

    public abstract NativeColor getColor();

    public abstract void setColor(NativeColor nativeColor);
}
