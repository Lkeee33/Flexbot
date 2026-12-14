package com.scandit.datacapture.id.internal.module.data;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeDuration {

    @DjinniGenerated
    public static final class CppProxy extends NativeDuration {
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

        private native int native_getDays(long j2);

        private native int native_getMonths(long j2);

        private native int native_getYears(long j2);

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDuration
        public int getDays() {
            return native_getDays(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDuration
        public int getMonths() {
            return native_getMonths(this.nativeRef);
        }

        @Override // com.scandit.datacapture.id.internal.module.data.NativeDuration
        public int getYears() {
            return native_getYears(this.nativeRef);
        }
    }

    public static native NativeDuration create(int i2, int i3, int i4);

    public abstract int getDays();

    public abstract int getMonths();

    public abstract int getYears();
}
