package com.withpersona.sdk2.inquiry.tracking.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ@\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndEventData;", "", "Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndReason;", "reason", "", MadsConstants.DURATION_MS, "", "errorDescription", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "metadata", "<init>", "(Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndReason;Ljava/lang/Long;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)V", "copy", "(Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndReason;Ljava/lang/Long;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)Lcom/withpersona/sdk2/inquiry/tracking/model/InquiryEndEventData;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InquiryEndEventData {
    public final Long durationMs;
    public final String errorDescription;
    public final TrackingMetadata metadata;
    public final InquiryEndReason reason;

    public InquiryEndEventData() {
        this(null, null, null, null, 15, null);
    }

    public InquiryEndEventData(InquiryEndReason inquiryEndReason, @Json(name = "duration_ms") Long l2, @Json(name = "error_description") String str, TrackingMetadata trackingMetadata) {
        this.reason = inquiryEndReason;
        this.durationMs = l2;
        this.errorDescription = str;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ InquiryEndEventData(InquiryEndReason inquiryEndReason, Long l2, String str, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : inquiryEndReason, (i2 & 2) != 0 ? null : l2, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : trackingMetadata);
    }

    public static /* synthetic */ InquiryEndEventData copy$default(InquiryEndEventData inquiryEndEventData, InquiryEndReason inquiryEndReason, Long l2, String str, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            inquiryEndReason = inquiryEndEventData.reason;
        }
        if ((i2 & 2) != 0) {
            l2 = inquiryEndEventData.durationMs;
        }
        if ((i2 & 4) != 0) {
            str = inquiryEndEventData.errorDescription;
        }
        if ((i2 & 8) != 0) {
            trackingMetadata = inquiryEndEventData.metadata;
        }
        return inquiryEndEventData.copy(inquiryEndReason, l2, str, trackingMetadata);
    }

    public final InquiryEndEventData copy(InquiryEndReason reason, @Json(name = "duration_ms") Long durationMs, @Json(name = "error_description") String errorDescription, TrackingMetadata metadata) {
        return new InquiryEndEventData(reason, durationMs, errorDescription, metadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InquiryEndEventData)) {
            return false;
        }
        InquiryEndEventData inquiryEndEventData = (InquiryEndEventData) obj;
        return this.reason == inquiryEndEventData.reason && Intrinsics.areEqual(this.durationMs, inquiryEndEventData.durationMs) && Intrinsics.areEqual(this.errorDescription, inquiryEndEventData.errorDescription) && Intrinsics.areEqual(this.metadata, inquiryEndEventData.metadata);
    }

    public final int hashCode() {
        InquiryEndReason inquiryEndReason = this.reason;
        int iHashCode = (inquiryEndReason == null ? 0 : inquiryEndReason.hashCode()) * 31;
        Long l2 = this.durationMs;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.errorDescription;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        TrackingMetadata trackingMetadata = this.metadata;
        return iHashCode3 + (trackingMetadata != null ? trackingMetadata.hashCode() : 0);
    }

    public final String toString() {
        return "InquiryEndEventData(reason=" + this.reason + ", durationMs=" + this.durationMs + ", errorDescription=" + this.errorDescription + ", metadata=" + this.metadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
