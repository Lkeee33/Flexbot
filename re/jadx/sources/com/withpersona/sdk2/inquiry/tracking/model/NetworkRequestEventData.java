package com.withpersona.sdk2.inquiry.tracking.model;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.texmexconfig.models.Constants;
import com.squareup.moshi.Json;
import com.squareup.moshi.JsonClass;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ<\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/NetworkRequestEventData;", "", "", "requestId", Constants.TEXMEX_ENDPOINT_KEY_PREFIX, "method", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "metadata", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)Lcom/withpersona/sdk2/inquiry/tracking/model/NetworkRequestEventData;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class NetworkRequestEventData {
    public final String endpoint;
    public final TrackingMetadata metadata;
    public final String method;
    public final String requestId;

    public NetworkRequestEventData(@Json(name = "request_id") String str, String str2, String str3, TrackingMetadata trackingMetadata) {
        str.getClass();
        str2.getClass();
        this.requestId = str;
        this.endpoint = str2;
        this.method = str3;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ NetworkRequestEventData(String str, String str2, String str3, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : trackingMetadata);
    }

    public static /* synthetic */ NetworkRequestEventData copy$default(NetworkRequestEventData networkRequestEventData, String str, String str2, String str3, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = networkRequestEventData.requestId;
        }
        if ((i2 & 2) != 0) {
            str2 = networkRequestEventData.endpoint;
        }
        if ((i2 & 4) != 0) {
            str3 = networkRequestEventData.method;
        }
        if ((i2 & 8) != 0) {
            trackingMetadata = networkRequestEventData.metadata;
        }
        return networkRequestEventData.copy(str, str2, str3, trackingMetadata);
    }

    public final NetworkRequestEventData copy(@Json(name = "request_id") String requestId, String endpoint, String method, TrackingMetadata metadata) {
        requestId.getClass();
        endpoint.getClass();
        return new NetworkRequestEventData(requestId, endpoint, method, metadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkRequestEventData)) {
            return false;
        }
        NetworkRequestEventData networkRequestEventData = (NetworkRequestEventData) obj;
        return Intrinsics.areEqual(this.requestId, networkRequestEventData.requestId) && Intrinsics.areEqual(this.endpoint, networkRequestEventData.endpoint) && Intrinsics.areEqual(this.method, networkRequestEventData.method) && Intrinsics.areEqual(this.metadata, networkRequestEventData.metadata);
    }

    public final int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.requestId.hashCode() * 31, 31, this.endpoint);
        String str = this.method;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        TrackingMetadata trackingMetadata = this.metadata;
        return iHashCode + (trackingMetadata != null ? trackingMetadata.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("NetworkRequestEventData(requestId=", this.requestId, ", endpoint=", this.endpoint, ", method=");
        sbM.append(this.method);
        sbM.append(", metadata=");
        sbM.append(this.metadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
