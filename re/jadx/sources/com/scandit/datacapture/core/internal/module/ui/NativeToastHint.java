package com.scandit.datacapture.core.internal.module.ui;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeToastHint {

    @DjinniGenerated
    public static final class CppProxy extends NativeToastHint {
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

        private native String native_getTag(long j2);

        private native String native_getText(long j2);

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeToastHint
        public NativeHintStyle getHintStyle() {
            return native_getHintStyle(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeToastHint
        public String getTag() {
            return native_getTag(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.ui.NativeToastHint
        public String getText() {
            return native_getText(this.nativeRef);
        }
    }

    public static native void applyToastHintStyle(NativeToastHintStyle nativeToastHintStyle, NativeHintStyleBuilder nativeHintStyleBuilder);

    public static native NativeToastHint create(NativeToastHintStyle nativeToastHintStyle, String str, String str2, boolean z2);

    public static native NativeToastHint createWithHintStyle(NativeHintStyle nativeHintStyle, String str, String str2);

    public abstract NativeHintStyle getHintStyle();

    public abstract String getTag();

    public abstract String getText();
}
