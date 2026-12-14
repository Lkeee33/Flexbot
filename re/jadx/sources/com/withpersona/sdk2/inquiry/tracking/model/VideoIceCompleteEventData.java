package com.withpersona.sdk2.inquiry.tracking.model;

import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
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
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJL\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/VideoIceCompleteEventData;", "", "", "stepName", "pageName", "captureMethod", "", "numCandidates", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "metadata", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)Lcom/withpersona/sdk2/inquiry/tracking/model/VideoIceCompleteEventData;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class VideoIceCompleteEventData {
    public final String captureMethod;
    public final TrackingMetadata metadata;
    public final Integer numCandidates;
    public final String pageName;
    public final String stepName;

    public VideoIceCompleteEventData(@Json(name = "step_name") String str, @Json(name = "page_name") String str2, @Json(name = "capture_method") String str3, @Json(name = "num_candidates") Integer num, TrackingMetadata trackingMetadata) {
        this.stepName = str;
        this.pageName = str2;
        this.captureMethod = str3;
        this.numCandidates = num;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ VideoIceCompleteEventData(String str, String str2, String str3, Integer num, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : trackingMetadata);
    }

    public static /* synthetic */ VideoIceCompleteEventData copy$default(VideoIceCompleteEventData videoIceCompleteEventData, String str, String str2, String str3, Integer num, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = videoIceCompleteEventData.stepName;
        }
        if ((i2 & 2) != 0) {
            str2 = videoIceCompleteEventData.pageName;
        }
        if ((i2 & 4) != 0) {
            str3 = videoIceCompleteEventData.captureMethod;
        }
        if ((i2 & 8) != 0) {
            num = videoIceCompleteEventData.numCandidates;
        }
        if ((i2 & 16) != 0) {
            trackingMetadata = videoIceCompleteEventData.metadata;
        }
        TrackingMetadata trackingMetadata2 = trackingMetadata;
        String str4 = str3;
        return videoIceCompleteEventData.copy(str, str2, str4, num, trackingMetadata2);
    }

    public final VideoIceCompleteEventData copy(@Json(name = "step_name") String stepName, @Json(name = "page_name") String pageName, @Json(name = "capture_method") String captureMethod, @Json(name = "num_candidates") Integer numCandidates, TrackingMetadata metadata) {
        return new VideoIceCompleteEventData(stepName, pageName, captureMethod, numCandidates, metadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoIceCompleteEventData)) {
            return false;
        }
        VideoIceCompleteEventData videoIceCompleteEventData = (VideoIceCompleteEventData) obj;
        return Intrinsics.areEqual(this.stepName, videoIceCompleteEventData.stepName) && Intrinsics.areEqual(this.pageName, videoIceCompleteEventData.pageName) && Intrinsics.areEqual(this.captureMethod, videoIceCompleteEventData.captureMethod) && Intrinsics.areEqual(this.numCandidates, videoIceCompleteEventData.numCandidates) && Intrinsics.areEqual(this.metadata, videoIceCompleteEventData.metadata);
    }

    public final int hashCode() {
        String str = this.stepName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.captureMethod;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.numCandidates;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        TrackingMetadata trackingMetadata = this.metadata;
        return iHashCode4 + (trackingMetadata != null ? trackingMetadata.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("VideoIceCompleteEventData(stepName=", this.stepName, ", pageName=", this.pageName, ", captureMethod=");
        FtsTableInfo$$ExternalSyntheticOutline0.m(this.numCandidates, this.captureMethod, ", numCandidates=", ", metadata=", sbM);
        sbM.append(this.metadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
