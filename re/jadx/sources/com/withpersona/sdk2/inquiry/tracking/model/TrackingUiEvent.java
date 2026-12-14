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
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingUiEvent;", "", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TrackingUiEvent {
    public final TrackingMetadata metadata;
    public final String pageName;
    public final String stepName;

    public TrackingUiEvent(String str, String str2, TrackingMetadata trackingMetadata) {
        this.pageName = str;
        this.stepName = str2;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ TrackingUiEvent(String str, String str2, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : trackingMetadata);
    }

    public static TrackingUiEvent copy$default(TrackingUiEvent trackingUiEvent, String str, String str2, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = trackingUiEvent.pageName;
        }
        if ((i2 & 2) != 0) {
            str2 = trackingUiEvent.stepName;
        }
        if ((i2 & 4) != 0) {
            trackingMetadata = trackingUiEvent.metadata;
        }
        trackingUiEvent.getClass();
        return new TrackingUiEvent(str, str2, trackingMetadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackingUiEvent)) {
            return false;
        }
        TrackingUiEvent trackingUiEvent = (TrackingUiEvent) obj;
        return Intrinsics.areEqual(this.pageName, trackingUiEvent.pageName) && Intrinsics.areEqual(this.stepName, trackingUiEvent.stepName) && Intrinsics.areEqual(this.metadata, trackingUiEvent.metadata);
    }

    public final int hashCode() {
        String str = this.pageName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stepName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        TrackingMetadata trackingMetadata = this.metadata;
        return iHashCode2 + (trackingMetadata != null ? trackingMetadata.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("TrackingUiEvent(pageName=", this.pageName, ", stepName=", this.stepName, ", metadata=");
        sbM.append(this.metadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
