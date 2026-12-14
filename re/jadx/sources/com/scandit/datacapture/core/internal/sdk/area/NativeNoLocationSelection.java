package com.scandit.datacapture.core.internal.sdk.area;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeNoLocationSelection {

    @DjinniGenerated
    public static final class CppProxy extends NativeNoLocationSelection {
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

        private native NativeLocationSelection native_asLocationSelection(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.core.internal.sdk.area.NativeNoLocationSelection
        public NativeLocationSelection asLocationSelection() {
            return native_asLocationSelection(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.area.NativeNoLocationSelection
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public static native NativeNoLocationSelection create();

    public abstract NativeLocationSelection asLocationSelection();

    public abstract String toJson();
}
