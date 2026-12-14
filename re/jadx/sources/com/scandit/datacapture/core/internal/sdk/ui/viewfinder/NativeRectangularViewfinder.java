package com.scandit.datacapture.core.internal.sdk.ui.viewfinder;

import com.scandit.datacapture.core.common.geometry.FloatWithUnit;
import com.scandit.datacapture.core.internal.sdk.common.geometry.NativeSizeWithUnitAndAspect;
import com.scandit.datacapture.core.internal.sdk.common.graphics.NativeColor;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeRectangularViewfinder {

    @DjinniGenerated
    public static final class CppProxy extends NativeRectangularViewfinder {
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

        private native NativeRectangularViewfinderAnimation native_getAnimation(long j2);

        private native NativeColor native_getColor(long j2);

        private native float native_getDimming(long j2);

        private native NativeColor native_getDisabledColor(long j2);

        private native float native_getDisabledDimming(long j2);

        private native NativeRectangularViewfinderLineStyle native_getLineStyle(long j2);

        private native NativeSizeWithUnitAndAspect native_getSizeWithUnitAndAspect(long j2);

        private native NativeRectangularViewfinderStyle native_getStyle(long j2);

        private native void native_setAnimation(long j2, NativeRectangularViewfinderAnimation nativeRectangularViewfinderAnimation);

        private native void native_setColor(long j2, NativeColor nativeColor);

        private native void native_setDimming(long j2, float f2);

        private native void native_setDisabledColor(long j2, NativeColor nativeColor);

        private native void native_setDisabledDimming(long j2, float f2);

        private native void native_setHeightAndAspectRatio(long j2, FloatWithUnit floatWithUnit, float f2);

        private native void native_setShorterDimensionAndAspectRatio(long j2, float f2, float f3);

        private native void native_setWidthAndAspectRatio(long j2, FloatWithUnit floatWithUnit, float f2);

        private native void native_setWidthAndHeight(long j2, FloatWithUnit floatWithUnit, FloatWithUnit floatWithUnit2);

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public NativeViewfinder asViewfinder() {
            return native_asViewfinder(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public NativeRectangularViewfinderAnimation getAnimation() {
            return native_getAnimation(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public NativeColor getColor() {
            return native_getColor(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public float getDimming() {
            return native_getDimming(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public NativeColor getDisabledColor() {
            return native_getDisabledColor(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public float getDisabledDimming() {
            return native_getDisabledDimming(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public NativeRectangularViewfinderLineStyle getLineStyle() {
            return native_getLineStyle(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public NativeSizeWithUnitAndAspect getSizeWithUnitAndAspect() {
            return native_getSizeWithUnitAndAspect(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public NativeRectangularViewfinderStyle getStyle() {
            return native_getStyle(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public void setAnimation(NativeRectangularViewfinderAnimation nativeRectangularViewfinderAnimation) {
            native_setAnimation(this.nativeRef, nativeRectangularViewfinderAnimation);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public void setColor(NativeColor nativeColor) {
            native_setColor(this.nativeRef, nativeColor);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public void setDimming(float f2) {
            native_setDimming(this.nativeRef, f2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public void setDisabledColor(NativeColor nativeColor) {
            native_setDisabledColor(this.nativeRef, nativeColor);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public void setDisabledDimming(float f2) {
            native_setDisabledDimming(this.nativeRef, f2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public void setHeightAndAspectRatio(FloatWithUnit floatWithUnit, float f2) {
            native_setHeightAndAspectRatio(this.nativeRef, floatWithUnit, f2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public void setShorterDimensionAndAspectRatio(float f2, float f3) {
            native_setShorterDimensionAndAspectRatio(this.nativeRef, f2, f3);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public void setWidthAndAspectRatio(FloatWithUnit floatWithUnit, float f2) {
            native_setWidthAndAspectRatio(this.nativeRef, floatWithUnit, f2);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.ui.viewfinder.NativeRectangularViewfinder
        public void setWidthAndHeight(FloatWithUnit floatWithUnit, FloatWithUnit floatWithUnit2) {
            native_setWidthAndHeight(this.nativeRef, floatWithUnit, floatWithUnit2);
        }
    }

    public static native NativeRectangularViewfinder create();

    public static native NativeRectangularViewfinder createForStyles(NativeRectangularViewfinderStyle nativeRectangularViewfinderStyle, NativeRectangularViewfinderLineStyle nativeRectangularViewfinderLineStyle);

    public abstract NativeViewfinder asViewfinder();

    public abstract NativeRectangularViewfinderAnimation getAnimation();

    public abstract NativeColor getColor();

    public abstract float getDimming();

    public abstract NativeColor getDisabledColor();

    public abstract float getDisabledDimming();

    public abstract NativeRectangularViewfinderLineStyle getLineStyle();

    public abstract NativeSizeWithUnitAndAspect getSizeWithUnitAndAspect();

    public abstract NativeRectangularViewfinderStyle getStyle();

    public abstract void setAnimation(NativeRectangularViewfinderAnimation nativeRectangularViewfinderAnimation);

    public abstract void setColor(NativeColor nativeColor);

    public abstract void setDimming(float f2);

    public abstract void setDisabledColor(NativeColor nativeColor);

    public abstract void setDisabledDimming(float f2);

    public abstract void setHeightAndAspectRatio(FloatWithUnit floatWithUnit, float f2);

    public abstract void setShorterDimensionAndAspectRatio(float f2, float f3);

    public abstract void setWidthAndAspectRatio(FloatWithUnit floatWithUnit, float f2);

    public abstract void setWidthAndHeight(FloatWithUnit floatWithUnit, FloatWithUnit floatWithUnit2);
}
