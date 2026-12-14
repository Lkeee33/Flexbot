package com.scandit.datacapture.core.internal.sdk.area;

import com.scandit.datacapture.core.common.geometry.FloatWithUnit;
import com.scandit.datacapture.core.internal.sdk.common.geometry.NativeSizeWithUnitAndAspect;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeRectangularLocationSelection {

    @DjinniGenerated
    public static final class CppProxy extends NativeRectangularLocationSelection {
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

        private native NativeSizeWithUnitAndAspect native_getSizeWithUnitAndAspect(long j2);

        private native void native_setHeightAndAspectRatio(long j2, FloatWithUnit floatWithUnit, float f2);

        private native void native_setWidthAndAspectRatio(long j2, FloatWithUnit floatWithUnit, float f2);

        private native void native_setWidthAndHeight(long j2, FloatWithUnit floatWithUnit, FloatWithUnit floatWithUnit2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.core.internal.sdk.area.NativeRectangularLocationSelection
        public NativeLocationSelection asLocationSelection() {
            return native_asLocationSelection(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.area.NativeRectangularLocationSelection
        public NativeSizeWithUnitAndAspect getSizeWithUnitAndAspect() {
            return native_getSizeWithUnitAndAspect(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.area.NativeRectangularLocationSelection
        public void setHeightAndAspectRatio(FloatWithUnit floatWithUnit, float f2) {
            native_setHeightAndAspectRatio(this.nativeRef, floatWithUnit, f2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.area.NativeRectangularLocationSelection
        public void setWidthAndAspectRatio(FloatWithUnit floatWithUnit, float f2) {
            native_setWidthAndAspectRatio(this.nativeRef, floatWithUnit, f2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.area.NativeRectangularLocationSelection
        public void setWidthAndHeight(FloatWithUnit floatWithUnit, FloatWithUnit floatWithUnit2) {
            native_setWidthAndHeight(this.nativeRef, floatWithUnit, floatWithUnit2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.area.NativeRectangularLocationSelection
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public static native NativeRectangularLocationSelection create();

    public abstract NativeLocationSelection asLocationSelection();

    public abstract NativeSizeWithUnitAndAspect getSizeWithUnitAndAspect();

    public abstract void setHeightAndAspectRatio(FloatWithUnit floatWithUnit, float f2);

    public abstract void setWidthAndAspectRatio(FloatWithUnit floatWithUnit, float f2);

    public abstract void setWidthAndHeight(FloatWithUnit floatWithUnit, FloatWithUnit floatWithUnit2);

    public abstract String toJson();
}
