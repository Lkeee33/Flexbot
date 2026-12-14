package com.scandit.datacapture.core.internal.module.ui;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeGuidanceHint {

    @DjinniGenerated
    public static final class CppProxy extends NativeGuidanceHint {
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

        private native NativeHintStyle native_getHintStyle(long j2);

        private native String native_getText(long j2);

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeGuidanceHint
        public NativeHintStyle getHintStyle() {
            return native_getHintStyle(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeGuidanceHint
        public String getText() {
            return native_getText(this.nativeRef);
        }
    }

    public static native NativeGuidanceHint create(NativeGuidanceHintStyle nativeGuidanceHintStyle, String str, NativeGuidanceHintAnchor nativeGuidanceHintAnchor);

    public static native NativeGuidanceHint createFull(NativeGuidanceHintStyle nativeGuidanceHintStyle, String str, NativeGuidanceHintAnchor nativeGuidanceHintAnchor, NativeGuidanceHintLayout nativeGuidanceHintLayout, NativeGuidanceHintIcon nativeGuidanceHintIcon, String str2, boolean z2);

    public abstract NativeHintStyle getHintStyle();

    public abstract String getText();
}
