package com.scandit.datacapture.core.internal.module.source;

import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.scandit.datacapture.core.common.geometry.Size2;
import com.scandit.datacapture.core.internal.sdk.data.NativeFloatRange;
import com.scandit.datacapture.internal.sdk.annotations.DjinniGenerated;
import java.util.ArrayList;
import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: loaded from: classes19.dex */
@DjinniGenerated
public final class NativeCameraInfo {
    final ArrayList<Size2> availableFrameResolutions;
    final NativeFloatRange availableZoomRange;

    public NativeCameraInfo(NativeFloatRange nativeFloatRange, ArrayList<Size2> arrayList) {
        this.availableZoomRange = nativeFloatRange;
        this.availableFrameResolutions = arrayList;
    }

    public ArrayList<Size2> getAvailableFrameResolutions() {
        return this.availableFrameResolutions;
    }

    public NativeFloatRange getAvailableZoomRange() {
        return this.availableZoomRange;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NativeCameraInfo{availableZoomRange=");
        sb.append(this.availableZoomRange);
        sb.append(",availableFrameResolutions=");
        return SavedStateReader$$ExternalSyntheticOutline0.m(sb, this.availableFrameResolutions, VectorFormat.DEFAULT_SUFFIX);
    }
}
