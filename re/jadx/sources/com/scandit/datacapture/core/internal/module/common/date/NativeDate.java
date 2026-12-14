package com.scandit.datacapture.core.internal.module.common.date;

import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeDate {

    @DjinniGenerated
    public static final class CppProxy extends NativeDate {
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

        private native int native_day(long j2);

        private native int native_month(long j2);

        private native long native_secondsSinceEpochUInt64(long j2);

        private native int native_year(long j2);

        @Override // com.scandit.datacapture.core.internal.module.common.date.NativeDate
        public int day() {
            return native_day(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.common.date.NativeDate
        public int month() {
            return native_month(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.common.date.NativeDate
        public long secondsSinceEpochUInt64() {
            return native_secondsSinceEpochUInt64(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.module.common.date.NativeDate
        public int year() {
            return native_year(this.nativeRef);
        }
    }

    public static native NativeDate create(int i2, int i3, int i4);

    public abstract int day();

    public abstract int month();

    public abstract long secondsSinceEpochUInt64();

    public abstract int year();
}
