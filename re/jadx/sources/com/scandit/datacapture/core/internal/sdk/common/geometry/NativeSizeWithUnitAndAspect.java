package com.scandit.datacapture.core.internal.sdk.common.geometry;

import com.scandit.datacapture.core.common.geometry.FloatWithUnit;
import com.scandit.datacapture.core.common.geometry.SizeWithAspect;
import com.scandit.datacapture.core.common.geometry.SizeWithUnit;
import com.scandit.datacapture.core.common.geometry.SizingMode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeSizeWithUnitAndAspect {

    @DjinniGenerated
    public static final class CppProxy extends NativeSizeWithUnitAndAspect {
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

        private native SizeWithAspect native_getHeightWithAspect(long j2);

        private native SizeWithAspect native_getShorterDimensionWithAspect(long j2);

        private native SizingMode native_getSizingMode(long j2);

        private native SizeWithUnit native_getWidthAndHeight(long j2);

        private native SizeWithAspect native_getWidthWithAspect(long j2);

        private native String native_toJson(long j2);

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeSizeWithUnitAndAspect
        public SizeWithAspect getHeightWithAspect() {
            return native_getHeightWithAspect(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeSizeWithUnitAndAspect
        public SizeWithAspect getShorterDimensionWithAspect() {
            return native_getShorterDimensionWithAspect(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeSizeWithUnitAndAspect
        public SizingMode getSizingMode() {
            return native_getSizingMode(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeSizeWithUnitAndAspect
        public SizeWithUnit getWidthAndHeight() {
            return native_getWidthAndHeight(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeSizeWithUnitAndAspect
        public SizeWithAspect getWidthWithAspect() {
            return native_getWidthWithAspect(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeSizeWithUnitAndAspect
        public String toJson() {
            return native_toJson(this.nativeRef);
        }
    }

    public static native NativeSizeWithUnitAndAspect createWithHeightAndAspectRatio(FloatWithUnit floatWithUnit, float f2);

    public static native NativeSizeWithUnitAndAspect createWithShorterDimensionAndAspectRatio(float f2, float f3);

    public static native NativeSizeWithUnitAndAspect createWithWidthAndAspectRatio(FloatWithUnit floatWithUnit, float f2);

    public static native NativeSizeWithUnitAndAspect createWithWidthAndHeight(SizeWithUnit sizeWithUnit);

    public abstract SizeWithAspect getHeightWithAspect();

    public abstract SizeWithAspect getShorterDimensionWithAspect();

    public abstract SizingMode getSizingMode();

    public abstract SizeWithUnit getWidthAndHeight();

    public abstract SizeWithAspect getWidthWithAspect();

    public abstract String toJson();
}
