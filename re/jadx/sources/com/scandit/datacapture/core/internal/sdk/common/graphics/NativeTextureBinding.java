package com.scandit.datacapture.core.internal.sdk.common.graphics;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.error.ErrorCode;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeTextureBinding {
    final int target;
    final int texture;

    public NativeTextureBinding(int i2, int i3) {
        this.target = i2;
        this.texture = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof NativeTextureBinding)) {
            return false;
        }
        NativeTextureBinding nativeTextureBinding = (NativeTextureBinding) obj;
        return this.target == nativeTextureBinding.target && this.texture == nativeTextureBinding.texture;
    }

    public int getTarget() {
        return this.target;
    }

    public int getTexture() {
        return this.texture;
    }

    public int hashCode() {
        return ((this.target + ErrorCode.SYNC_EES) * 31) + this.texture;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeTextureBinding{target=");
        sb.append(this.target);
        sb.append(",texture=");
        return ExifInterface$$ExternalSyntheticOutline0.m(VectorFormat.DEFAULT_SUFFIX, this.texture, sb);
    }
}
