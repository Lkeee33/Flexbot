package com.scandit.datacapture.core.internal.sdk.area;

import com.scandit.datacapture.core.common.geometry.FloatWithUnit;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeRadiusLocationSelection {

    @DjinniGenerated
    public static final class CppProxy extends NativeRadiusLocationSelection {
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

        private native FloatWithUnit native_getRadius(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.core.internal.sdk.area.NativeRadiusLocationSelection
        public NativeLocationSelection asLocationSelection() {
            return native_asLocationSelection(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.area.NativeRadiusLocationSelection
        public FloatWithUnit getRadius() {
            return native_getRadius(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.area.NativeRadiusLocationSelection
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public static native NativeRadiusLocationSelection create(FloatWithUnit floatWithUnit);

    public abstract NativeLocationSelection asLocationSelection();

    public abstract FloatWithUnit getRadius();

    public abstract String toJson();
}
