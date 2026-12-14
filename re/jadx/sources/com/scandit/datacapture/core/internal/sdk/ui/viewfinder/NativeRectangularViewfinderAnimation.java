package com.scandit.datacapture.core.internal.sdk.ui.viewfinder;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeRectangularViewfinderAnimation {

    @DjinniGenerated
    public static final class CppProxy extends NativeRectangularViewfinderAnimation {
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

        private native boolean native_isLooping(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinderAnimation
        public boolean isLooping() {
            return native_isLooping(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinderAnimation
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public static native NativeRectangularViewfinderAnimation create(boolean z2);

    public abstract boolean isLooping();

    public abstract String toJson();
}
