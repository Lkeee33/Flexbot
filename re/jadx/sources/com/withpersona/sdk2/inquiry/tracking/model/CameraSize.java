package com.withpersona.sdk2.inquiry.tracking.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/CameraSize;", "", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CameraSize {
    public final Integer height;
    public final Integer width;

    /* JADX WARN: Multi-variable type inference failed */
    public CameraSize() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public CameraSize(Integer num, Integer num2) {
        this.width = num;
        this.height = num2;
    }

    public /* synthetic */ CameraSize(Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? null : num2);
    }

    public static CameraSize copy$default(CameraSize cameraSize, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            num = cameraSize.width;
        }
        if ((i2 & 2) != 0) {
            num2 = cameraSize.height;
        }
        cameraSize.getClass();
        return new CameraSize(num, num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraSize)) {
            return false;
        }
        CameraSize cameraSize = (CameraSize) obj;
        return Intrinsics.areEqual(this.width, cameraSize.width) && Intrinsics.areEqual(this.height, cameraSize.height);
    }

    public final int hashCode() {
        Integer num = this.width;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.height;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "CameraSize(width=" + this.width + ", height=" + this.height + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
