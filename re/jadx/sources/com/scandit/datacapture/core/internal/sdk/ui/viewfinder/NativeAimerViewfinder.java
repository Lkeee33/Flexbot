package com.scandit.datacapture.core.internal.sdk.ui.viewfinder;

import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeColor;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeAimerViewfinder {

    @DjinniGenerated
    public static final class CppProxy extends NativeAimerViewfinder {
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

        private native NativeViewfinder native_asViewfinder(long j2);

        private native NativeColor native_getDotColor(long j2);

        private native NativeColor native_getFrameColor(long j2);

        private native void native_setDotColor(long j2, NativeColor nativeColor);

        private native void native_setFrameColor(long j2, NativeColor nativeColor);

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeAimerViewfinder
        public NativeViewfinder asViewfinder() {
            return native_asViewfinder(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeAimerViewfinder
        public NativeColor getDotColor() {
            return native_getDotColor(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeAimerViewfinder
        public NativeColor getFrameColor() {
            return native_getFrameColor(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeAimerViewfinder
        public void setDotColor(NativeColor nativeColor) {
            native_setDotColor(this.nativeRef, nativeColor);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeAimerViewfinder
        public void setFrameColor(NativeColor nativeColor) {
            native_setFrameColor(this.nativeRef, nativeColor);
        }
    }

    public static native NativeAimerViewfinder create();

    public static native NativeColor getDotColorDefault();

    public static native NativeColor getFrameColorDefault();

    public abstract NativeViewfinder asViewfinder();

    public abstract NativeColor getDotColor();

    public abstract NativeColor getFrameColor();

    public abstract void setDotColor(NativeColor nativeColor);

    public abstract void setFrameColor(NativeColor nativeColor);
}
