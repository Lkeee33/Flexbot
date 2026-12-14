package com.scandit.datacapture.core.internal.sdk.common.geometry;

import com.scandit.datacapture.core.common.geometry.Rect;
import com.scandit.datacapture.core.common.graphic.ImagePlane;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import com.scandit.djinni.NativeObjectManager;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public abstract class NativeImageBuffer {

    @DjinniGenerated
    public static final class CppProxy extends NativeImageBuffer {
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

        private native NativeImageBuffer native_deepCopy(long j2);

        private native byte[] native_getBitmapRepresentationFromYUV(long j2, Rect rect);

        private native int native_getHeight(long j2);

        private native ArrayList<ImagePlane> native_getPlanes(long j2);

        private native int native_getWidth(long j2);

        private native byte[] native_toBitmap(long j2);

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer
        public NativeImageBuffer deepCopy() {
            return native_deepCopy(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer
        public byte[] getBitmapRepresentationFromYUV(Rect rect) {
            return native_getBitmapRepresentationFromYUV(this.nativeRef, rect);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer
        public int getHeight() {
            return native_getHeight(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer
        public ArrayList<ImagePlane> getPlanes() {
            return native_getPlanes(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer
        public int getWidth() {
            return native_getWidth(this.nativeRef);
        }

        @Override // com.scandit.datacapture.core.internal.sdk.common.geometry.NativeImageBuffer
        public byte[] toBitmap() {
            return native_toBitmap(this.nativeRef);
        }
    }

    public static native NativeImageBuffer create(int i2, int i3, ArrayList<ImagePlane> arrayList);

    public abstract NativeImageBuffer deepCopy();

    public abstract byte[] getBitmapRepresentationFromYUV(Rect rect);

    public abstract int getHeight();

    public abstract ArrayList<ImagePlane> getPlanes();

    public abstract int getWidth();

    public abstract byte[] toBitmap();
}
