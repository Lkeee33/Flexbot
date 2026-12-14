package com.withpersona.sdk2.camera.camera2;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: Camera2Utils.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/camera/camera2/ExtraCameraOptions;", "", "camera_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ExtraCameraOptions {
    public final long dynamicRange;
    public final boolean previewStabilization;

    public ExtraCameraOptions() {
        this(0);
    }

    public /* synthetic */ ExtraCameraOptions(int i2) {
        this(1L, false);
    }

    public ExtraCameraOptions(long j2, boolean z2) {
        this.dynamicRange = j2;
        this.previewStabilization = z2;
    }

    public static ExtraCameraOptions copy$default(ExtraCameraOptions extraCameraOptions, long j2, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = extraCameraOptions.dynamicRange;
        }
        if ((i2 & 2) != 0) {
            z2 = extraCameraOptions.previewStabilization;
        }
        extraCameraOptions.getClass();
        return new ExtraCameraOptions(j2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtraCameraOptions)) {
            return false;
        }
        ExtraCameraOptions extraCameraOptions = (ExtraCameraOptions) obj;
        return this.dynamicRange == extraCameraOptions.dynamicRange && this.previewStabilization == extraCameraOptions.previewStabilization;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.previewStabilization) + (Long.hashCode(this.dynamicRange) * 31);
    }

    public final String toString() {
        return "ExtraCameraOptions(dynamicRange=" + this.dynamicRange + ", previewStabilization=" + this.previewStabilization + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
