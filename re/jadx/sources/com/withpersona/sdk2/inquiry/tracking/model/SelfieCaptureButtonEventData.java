package com.withpersona.sdk2.inquiry.tracking.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureButtonEventData;", "", "Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureButtonType;", "selfieCaptureButtonType", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "metadata", "<init>", "(Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureButtonType;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)V", "copy", "(Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureButtonType;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)Lcom/withpersona/sdk2/inquiry/tracking/model/SelfieCaptureButtonEventData;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SelfieCaptureButtonEventData {
    public final TrackingMetadata metadata;
    public final SelfieCaptureButtonType selfieCaptureButtonType;

    public SelfieCaptureButtonEventData(@Json(name = "type") SelfieCaptureButtonType selfieCaptureButtonType, TrackingMetadata trackingMetadata) {
        selfieCaptureButtonType.getClass();
        this.selfieCaptureButtonType = selfieCaptureButtonType;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ SelfieCaptureButtonEventData(SelfieCaptureButtonType selfieCaptureButtonType, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(selfieCaptureButtonType, (i2 & 2) != 0 ? null : trackingMetadata);
    }

    public static /* synthetic */ SelfieCaptureButtonEventData copy$default(SelfieCaptureButtonEventData selfieCaptureButtonEventData, SelfieCaptureButtonType selfieCaptureButtonType, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            selfieCaptureButtonType = selfieCaptureButtonEventData.selfieCaptureButtonType;
        }
        if ((i2 & 2) != 0) {
            trackingMetadata = selfieCaptureButtonEventData.metadata;
        }
        return selfieCaptureButtonEventData.copy(selfieCaptureButtonType, trackingMetadata);
    }

    public final SelfieCaptureButtonEventData copy(@Json(name = "type") SelfieCaptureButtonType selfieCaptureButtonType, TrackingMetadata metadata) {
        selfieCaptureButtonType.getClass();
        return new SelfieCaptureButtonEventData(selfieCaptureButtonType, metadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelfieCaptureButtonEventData)) {
            return false;
        }
        SelfieCaptureButtonEventData selfieCaptureButtonEventData = (SelfieCaptureButtonEventData) obj;
        return this.selfieCaptureButtonType == selfieCaptureButtonEventData.selfieCaptureButtonType && Intrinsics.areEqual(this.metadata, selfieCaptureButtonEventData.metadata);
    }

    public final int hashCode() {
        int iHashCode = this.selfieCaptureButtonType.hashCode() * 31;
        TrackingMetadata trackingMetadata = this.metadata;
        return iHashCode + (trackingMetadata == null ? 0 : trackingMetadata.hashCode());
    }

    public final String toString() {
        return "SelfieCaptureButtonEventData(selfieCaptureButtonType=" + this.selfieCaptureButtonType + ", metadata=" + this.metadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
