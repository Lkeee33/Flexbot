package com.withpersona.sdk2.inquiry.webrtc.impl;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageFrame.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class ImageFrame {
    public final int height;
    public final int rotation;
    public final ByteBuffer uBuffer;
    public final int uvPixelStride;
    public final int uvRowStride;
    public final ByteBuffer vBuffer;
    public final int width;
    public final ByteBuffer yPlaneBuffer;
    public final int yPlaneRowStride;

    public ImageFrame(int i2, int i3, ByteBuffer yPlaneBuffer, int i4, ByteBuffer uBuffer, ByteBuffer vBuffer, int i5, int i6, int i7) {
        Intrinsics.checkNotNullParameter(yPlaneBuffer, "yPlaneBuffer");
        Intrinsics.checkNotNullParameter(uBuffer, "uBuffer");
        Intrinsics.checkNotNullParameter(vBuffer, "vBuffer");
        this.width = i2;
        this.height = i3;
        this.yPlaneBuffer = yPlaneBuffer;
        this.yPlaneRowStride = i4;
        this.uBuffer = uBuffer;
        this.vBuffer = vBuffer;
        this.uvPixelStride = i5;
        this.uvRowStride = i6;
        this.rotation = i7;
    }

    public static ImageFrame copy$default(ImageFrame imageFrame, int i2, int i3, ByteBuffer yPlaneBuffer, int i4, ByteBuffer uBuffer, ByteBuffer vBuffer, int i5, int i6, int i7, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            i2 = imageFrame.width;
        }
        if ((i8 & 2) != 0) {
            i3 = imageFrame.height;
        }
        if ((i8 & 4) != 0) {
            yPlaneBuffer = imageFrame.yPlaneBuffer;
        }
        if ((i8 & 8) != 0) {
            i4 = imageFrame.yPlaneRowStride;
        }
        if ((i8 & 16) != 0) {
            uBuffer = imageFrame.uBuffer;
        }
        if ((i8 & 32) != 0) {
            vBuffer = imageFrame.vBuffer;
        }
        if ((i8 & 64) != 0) {
            i5 = imageFrame.uvPixelStride;
        }
        if ((i8 & 128) != 0) {
            i6 = imageFrame.uvRowStride;
        }
        if ((i8 & 256) != 0) {
            i7 = imageFrame.rotation;
        }
        int i9 = i7;
        imageFrame.getClass();
        Intrinsics.checkNotNullParameter(yPlaneBuffer, "yPlaneBuffer");
        Intrinsics.checkNotNullParameter(uBuffer, "uBuffer");
        Intrinsics.checkNotNullParameter(vBuffer, "vBuffer");
        int i10 = i6;
        ByteBuffer byteBuffer = vBuffer;
        int i11 = i5;
        ByteBuffer byteBuffer2 = uBuffer;
        ByteBuffer byteBuffer3 = yPlaneBuffer;
        return new ImageFrame(i2, i3, byteBuffer3, i4, byteBuffer2, byteBuffer, i11, i10, i9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageFrame)) {
            return false;
        }
        ImageFrame imageFrame = (ImageFrame) obj;
        return this.width == imageFrame.width && this.height == imageFrame.height && Intrinsics.areEqual(this.yPlaneBuffer, imageFrame.yPlaneBuffer) && this.yPlaneRowStride == imageFrame.yPlaneRowStride && Intrinsics.areEqual(this.uBuffer, imageFrame.uBuffer) && Intrinsics.areEqual(this.vBuffer, imageFrame.vBuffer) && this.uvPixelStride == imageFrame.uvPixelStride && this.uvRowStride == imageFrame.uvRowStride && this.rotation == imageFrame.rotation;
    }

    public final int hashCode() {
        return Integer.hashCode(this.rotation) + F$$ExternalSyntheticOutline0.m(this.uvRowStride, F$$ExternalSyntheticOutline0.m(this.uvPixelStride, (this.vBuffer.hashCode() + ((this.uBuffer.hashCode() + F$$ExternalSyntheticOutline0.m(this.yPlaneRowStride, (this.yPlaneBuffer.hashCode() + F$$ExternalSyntheticOutline0.m(this.height, Integer.hashCode(this.width) * 31, 31)) * 31, 31)) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("ImageFrame(width=", this.width, ", height=", this.height, ", yPlaneBuffer=");
        sbM.append(this.yPlaneBuffer);
        sbM.append(", yPlaneRowStride=");
        sbM.append(this.yPlaneRowStride);
        sbM.append(", uBuffer=");
        sbM.append(this.uBuffer);
        sbM.append(", vBuffer=");
        sbM.append(this.vBuffer);
        sbM.append(", uvPixelStride=");
        MetricSchema$$ExternalSyntheticOutline1.m(this.uvPixelStride, this.uvRowStride, ", uvRowStride=", ", rotation=", sbM);
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.rotation, sbM);
    }
}
