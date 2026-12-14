package com.withpersona.sdk2.inquiry.tracking.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ2\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/PhishingSignalEventData;", "", "", "strictness", "stepName", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "metadata", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)Lcom/withpersona/sdk2/inquiry/tracking/model/PhishingSignalEventData;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PhishingSignalEventData {
    public final TrackingMetadata metadata;
    public final String stepName;
    public final String strictness;

    public PhishingSignalEventData(@Json(name = "strictness") String str, @Json(name = "step_name") String str2, TrackingMetadata trackingMetadata) {
        str.getClass();
        this.strictness = str;
        this.stepName = str2;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ PhishingSignalEventData(String str, String str2, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : trackingMetadata);
    }

    public static /* synthetic */ PhishingSignalEventData copy$default(PhishingSignalEventData phishingSignalEventData, String str, String str2, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = phishingSignalEventData.strictness;
        }
        if ((i2 & 2) != 0) {
            str2 = phishingSignalEventData.stepName;
        }
        if ((i2 & 4) != 0) {
            trackingMetadata = phishingSignalEventData.metadata;
        }
        return phishingSignalEventData.copy(str, str2, trackingMetadata);
    }

    public final PhishingSignalEventData copy(@Json(name = "strictness") String strictness, @Json(name = "step_name") String stepName, TrackingMetadata metadata) {
        strictness.getClass();
        return new PhishingSignalEventData(strictness, stepName, metadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhishingSignalEventData)) {
            return false;
        }
        PhishingSignalEventData phishingSignalEventData = (PhishingSignalEventData) obj;
        return Intrinsics.areEqual(this.strictness, phishingSignalEventData.strictness) && Intrinsics.areEqual(this.stepName, phishingSignalEventData.stepName) && Intrinsics.areEqual(this.metadata, phishingSignalEventData.metadata);
    }

    public final int hashCode() {
        int iHashCode = this.strictness.hashCode() * 31;
        String str = this.stepName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TrackingMetadata trackingMetadata = this.metadata;
        return iHashCode2 + (trackingMetadata != null ? trackingMetadata.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PhishingSignalEventData(strictness=", this.strictness, ", stepName=", this.stepName, ", metadata=");
        sbM.append(this.metadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
