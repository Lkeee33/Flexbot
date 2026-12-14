package io.fotoapparat.hardware.metering;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import io.fotoapparat.parameter.Resolution;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FocalRequest.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class FocalRequest {
    public final PointF point;
    public final Resolution previewResolution;

    public FocalRequest(PointF point, Resolution previewResolution) {
        Intrinsics.checkParameterIsNotNull(point, "point");
        Intrinsics.checkParameterIsNotNull(previewResolution, "previewResolution");
        this.point = point;
        this.previewResolution = previewResolution;
    }

    public static FocalRequest copy$default(FocalRequest focalRequest, PointF point, Resolution previewResolution, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            point = focalRequest.point;
        }
        if ((i2 & 2) != 0) {
            previewResolution = focalRequest.previewResolution;
        }
        focalRequest.getClass();
        Intrinsics.checkParameterIsNotNull(point, "point");
        Intrinsics.checkParameterIsNotNull(previewResolution, "previewResolution");
        return new FocalRequest(point, previewResolution);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FocalRequest)) {
            return false;
        }
        FocalRequest focalRequest = (FocalRequest) obj;
        return Intrinsics.areEqual(this.point, focalRequest.point) && Intrinsics.areEqual(this.previewResolution, focalRequest.previewResolution);
    }

    public final int hashCode() {
        PointF pointF = this.point;
        int iHashCode = (pointF != null ? pointF.hashCode() : 0) * 31;
        Resolution resolution = this.previewResolution;
        return iHashCode + (resolution != null ? resolution.hashCode() : 0);
    }

    public final String toString() {
        return "FocalRequest(point=" + this.point + ", previewResolution=" + this.previewResolution + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
