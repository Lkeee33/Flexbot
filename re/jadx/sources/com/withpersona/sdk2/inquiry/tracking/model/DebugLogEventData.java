package com.withpersona.sdk2.inquiry.tracking.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.JsonClass;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/DebugLogEventData;", "", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DebugLogEventData {
    public final String category;
    public final String message;
    public final TrackingMetadata metadata;

    public DebugLogEventData() {
        this(null, null, null, 7, null);
    }

    public DebugLogEventData(String str, String str2, TrackingMetadata trackingMetadata) {
        this.category = str;
        this.message = str2;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ DebugLogEventData(String str, String str2, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : trackingMetadata);
    }

    public static DebugLogEventData copy$default(DebugLogEventData debugLogEventData, String str, String str2, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = debugLogEventData.category;
        }
        if ((i2 & 2) != 0) {
            str2 = debugLogEventData.message;
        }
        if ((i2 & 4) != 0) {
            trackingMetadata = debugLogEventData.metadata;
        }
        debugLogEventData.getClass();
        return new DebugLogEventData(str, str2, trackingMetadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DebugLogEventData)) {
            return false;
        }
        DebugLogEventData debugLogEventData = (DebugLogEventData) obj;
        return Intrinsics.areEqual(this.category, debugLogEventData.category) && Intrinsics.areEqual(this.message, debugLogEventData.message) && Intrinsics.areEqual(this.metadata, debugLogEventData.metadata);
    }

    public final int hashCode() {
        String str = this.category;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TrackingMetadata trackingMetadata = this.metadata;
        return iHashCode2 + (trackingMetadata != null ? trackingMetadata.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("DebugLogEventData(category=", this.category, ", message=", this.message, ", metadata=");
        sbM.append(this.metadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
