package com.withpersona.sdk2.camera;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;

/* JADX INFO: compiled from: FrameMetadata.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class FrameMetadata {
    public final int height;
    public final int rotation;
    public final int width;

    public FrameMetadata(int i2, int i3, int i4) {
        this.width = i2;
        this.height = i3;
        this.rotation = i4;
    }

    public static FrameMetadata copy$default(FrameMetadata frameMetadata, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = frameMetadata.width;
        }
        if ((i5 & 2) != 0) {
            i3 = frameMetadata.height;
        }
        if ((i5 & 4) != 0) {
            i4 = frameMetadata.rotation;
        }
        frameMetadata.getClass();
        return new FrameMetadata(i2, i3, i4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameMetadata)) {
            return false;
        }
        FrameMetadata frameMetadata = (FrameMetadata) obj;
        return this.width == frameMetadata.width && this.height == frameMetadata.height && this.rotation == frameMetadata.rotation;
    }

    public final int hashCode() {
        return Integer.hashCode(this.rotation) + F$$ExternalSyntheticOutline0.m(this.height, Integer.hashCode(this.width) * 31, 31);
    }

    public final String toString() {
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.rotation, Camera2CapturePipeline$$ExternalSyntheticOutline0.m("FrameMetadata(width=", this.width, ", height=", this.height, ", rotation="));
    }
}
