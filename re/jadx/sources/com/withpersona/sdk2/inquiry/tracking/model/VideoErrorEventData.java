package com.withpersona.sdk2.inquiry.tracking.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJX\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/VideoErrorEventData;", "", "", "stepName", "pageName", "captureMethod", "errorName", "errorReason", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "metadata", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)Lcom/withpersona/sdk2/inquiry/tracking/model/VideoErrorEventData;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoErrorEventData {
    public final String captureMethod;
    public final String errorName;
    public final String errorReason;
    public final TrackingMetadata metadata;
    public final String pageName;
    public final String stepName;

    public VideoErrorEventData(@Json(name = "step_name") String str, @Json(name = "page_name") String str2, @Json(name = "capture_method") String str3, @Json(name = "error_name") String str4, @Json(name = "error_reason") String str5, TrackingMetadata trackingMetadata) {
        this.stepName = str;
        this.pageName = str2;
        this.captureMethod = str3;
        this.errorName = str4;
        this.errorReason = str5;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ VideoErrorEventData(String str, String str2, String str3, String str4, String str5, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : trackingMetadata);
    }

    public static /* synthetic */ VideoErrorEventData copy$default(VideoErrorEventData videoErrorEventData, String str, String str2, String str3, String str4, String str5, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = videoErrorEventData.stepName;
        }
        if ((i2 & 2) != 0) {
            str2 = videoErrorEventData.pageName;
        }
        if ((i2 & 4) != 0) {
            str3 = videoErrorEventData.captureMethod;
        }
        if ((i2 & 8) != 0) {
            str4 = videoErrorEventData.errorName;
        }
        if ((i2 & 16) != 0) {
            str5 = videoErrorEventData.errorReason;
        }
        if ((i2 & 32) != 0) {
            trackingMetadata = videoErrorEventData.metadata;
        }
        String str6 = str5;
        TrackingMetadata trackingMetadata2 = trackingMetadata;
        return videoErrorEventData.copy(str, str2, str3, str4, str6, trackingMetadata2);
    }

    public final VideoErrorEventData copy(@Json(name = "step_name") String stepName, @Json(name = "page_name") String pageName, @Json(name = "capture_method") String captureMethod, @Json(name = "error_name") String errorName, @Json(name = "error_reason") String errorReason, TrackingMetadata metadata) {
        return new VideoErrorEventData(stepName, pageName, captureMethod, errorName, errorReason, metadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoErrorEventData)) {
            return false;
        }
        VideoErrorEventData videoErrorEventData = (VideoErrorEventData) obj;
        return Intrinsics.areEqual(this.stepName, videoErrorEventData.stepName) && Intrinsics.areEqual(this.pageName, videoErrorEventData.pageName) && Intrinsics.areEqual(this.captureMethod, videoErrorEventData.captureMethod) && Intrinsics.areEqual(this.errorName, videoErrorEventData.errorName) && Intrinsics.areEqual(this.errorReason, videoErrorEventData.errorReason) && Intrinsics.areEqual(this.metadata, videoErrorEventData.metadata);
    }

    public final int hashCode() {
        String str = this.stepName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.captureMethod;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.errorName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.errorReason;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        TrackingMetadata trackingMetadata = this.metadata;
        return iHashCode5 + (trackingMetadata != null ? trackingMetadata.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("VideoErrorEventData(stepName=", this.stepName, ", pageName=", this.pageName, ", captureMethod=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, this.captureMethod, ", errorName=", this.errorName, ", errorReason=");
        sbM.append(this.errorReason);
        sbM.append(", metadata=");
        sbM.append(this.metadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
