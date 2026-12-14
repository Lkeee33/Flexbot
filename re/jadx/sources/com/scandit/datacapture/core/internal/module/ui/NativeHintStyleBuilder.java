package com.scandit.datacapture.core.internal.module.ui;

import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeColor;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeHintStyleBuilder {

    @DjinniGenerated
    public static final class CppProxy extends NativeHintStyleBuilder {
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

        private native NativeHintStyle native_build(long j2);

        private native void native_withBackgroundColor(long j2, NativeColor nativeColor);

        private native void native_withCanBeDismissed(long j2, boolean z2);

        private native void native_withScanditIcon(long j2, String str);

        private native void native_withTextColor(long j2, NativeColor nativeColor);

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintStyleBuilder
        public NativeHintStyle build() {
            return native_build(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintStyleBuilder
        public void withBackgroundColor(NativeColor nativeColor) {
            native_withBackgroundColor(this.nativeRef, nativeColor);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintStyleBuilder
        public void withCanBeDismissed(boolean z2) {
            native_withCanBeDismissed(this.nativeRef, z2);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintStyleBuilder
        public void withScanditIcon(String str) {
            native_withScanditIcon(this.nativeRef, str);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeHintStyleBuilder
        public void withTextColor(NativeColor nativeColor) {
            native_withTextColor(this.nativeRef, nativeColor);
        }
    }

    public static native NativeHintStyleBuilder create();

    public abstract NativeHintStyle build();

    public abstract void withBackgroundColor(NativeColor nativeColor);

    public abstract void withCanBeDismissed(boolean z2);

    public abstract void withScanditIcon(String str);

    public abstract void withTextColor(NativeColor nativeColor);
}
