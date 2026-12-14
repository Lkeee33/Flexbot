package com.withpersona.sdk2.inquiry.tracking.model;

import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0001\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJN\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseDetectEventData;", "", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseType;", "intendedPose", "actualPose", "", "pitch", "yaw", "roll", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "metadata", "<init>", "(Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseType;Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseType;FFFLcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)V", "copy", "(Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseType;Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseType;FFFLcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)Lcom/withpersona/sdk2/inquiry/tracking/model/SelfiePoseDetectEventData;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SelfiePoseDetectEventData {
    public final SelfiePoseType actualPose;
    public final SelfiePoseType intendedPose;
    public final TrackingMetadata metadata;
    public final float pitch;
    public final float roll;
    public final float yaw;

    public SelfiePoseDetectEventData(@Json(name = "intended_pose") SelfiePoseType selfiePoseType, @Json(name = "actual_pose") SelfiePoseType selfiePoseType2, @Json(name = "pitch") float f2, @Json(name = "yaw") float f3, @Json(name = "roll") float f4, TrackingMetadata trackingMetadata) {
        selfiePoseType.getClass();
        selfiePoseType2.getClass();
        this.intendedPose = selfiePoseType;
        this.actualPose = selfiePoseType2;
        this.pitch = f2;
        this.yaw = f3;
        this.roll = f4;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ SelfiePoseDetectEventData(SelfiePoseType selfiePoseType, SelfiePoseType selfiePoseType2, float f2, float f3, float f4, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(selfiePoseType, selfiePoseType2, f2, f3, f4, (i2 & 32) != 0 ? null : trackingMetadata);
    }

    public static /* synthetic */ SelfiePoseDetectEventData copy$default(SelfiePoseDetectEventData selfiePoseDetectEventData, SelfiePoseType selfiePoseType, SelfiePoseType selfiePoseType2, float f2, float f3, float f4, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            selfiePoseType = selfiePoseDetectEventData.intendedPose;
        }
        if ((i2 & 2) != 0) {
            selfiePoseType2 = selfiePoseDetectEventData.actualPose;
        }
        if ((i2 & 4) != 0) {
            f2 = selfiePoseDetectEventData.pitch;
        }
        if ((i2 & 8) != 0) {
            f3 = selfiePoseDetectEventData.yaw;
        }
        if ((i2 & 16) != 0) {
            f4 = selfiePoseDetectEventData.roll;
        }
        if ((i2 & 32) != 0) {
            trackingMetadata = selfiePoseDetectEventData.metadata;
        }
        float f5 = f4;
        TrackingMetadata trackingMetadata2 = trackingMetadata;
        return selfiePoseDetectEventData.copy(selfiePoseType, selfiePoseType2, f2, f3, f5, trackingMetadata2);
    }

    public final SelfiePoseDetectEventData copy(@Json(name = "intended_pose") SelfiePoseType intendedPose, @Json(name = "actual_pose") SelfiePoseType actualPose, @Json(name = "pitch") float pitch, @Json(name = "yaw") float yaw, @Json(name = "roll") float roll, TrackingMetadata metadata) {
        intendedPose.getClass();
        actualPose.getClass();
        return new SelfiePoseDetectEventData(intendedPose, actualPose, pitch, yaw, roll, metadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelfiePoseDetectEventData)) {
            return false;
        }
        SelfiePoseDetectEventData selfiePoseDetectEventData = (SelfiePoseDetectEventData) obj;
        return this.intendedPose == selfiePoseDetectEventData.intendedPose && this.actualPose == selfiePoseDetectEventData.actualPose && Float.compare(this.pitch, selfiePoseDetectEventData.pitch) == 0 && Float.compare(this.yaw, selfiePoseDetectEventData.yaw) == 0 && Float.compare(this.roll, selfiePoseDetectEventData.roll) == 0 && Intrinsics.areEqual(this.metadata, selfiePoseDetectEventData.metadata);
    }

    public final int hashCode() {
        int iM = MetricSchema$$ExternalSyntheticOutline1.m(this.roll, MetricSchema$$ExternalSyntheticOutline1.m(this.yaw, MetricSchema$$ExternalSyntheticOutline1.m(this.pitch, (this.actualPose.hashCode() + (this.intendedPose.hashCode() * 31)) * 31, 31), 31), 31);
        TrackingMetadata trackingMetadata = this.metadata;
        return iM + (trackingMetadata == null ? 0 : trackingMetadata.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelfiePoseDetectEventData(intendedPose=");
        sb.append(this.intendedPose);
        sb.append(", actualPose=");
        sb.append(this.actualPose);
        sb.append(", pitch=");
        GraphLocation$$ExternalSyntheticOutline0.m(sb, this.pitch, ", yaw=", this.yaw, ", roll=");
        sb.append(this.roll);
        sb.append(", metadata=");
        sb.append(this.metadata);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
