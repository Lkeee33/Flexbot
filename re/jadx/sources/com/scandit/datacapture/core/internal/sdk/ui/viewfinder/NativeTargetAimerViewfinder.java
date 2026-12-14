package com.scandit.datacapture.core.internal.sdk.ui.viewfinder;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeTargetAimerViewfinder {

    @DjinniGenerated
    public static final class CppProxy extends NativeTargetAimerViewfinder {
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

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeTargetAimerViewfinder
        public NativeViewfinder asViewfinder() {
            return native_asViewfinder(this.nativeRef);
        }
    }

    public static native NativeTargetAimerViewfinder create();

    public abstract NativeViewfinder asViewfinder();
}
