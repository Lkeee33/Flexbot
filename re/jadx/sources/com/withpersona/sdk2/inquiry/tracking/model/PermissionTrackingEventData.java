package com.withpersona.sdk2.inquiry.tracking.model;

import a.c$$ExternalSyntheticOutline0;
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/PermissionTrackingEventData;", "", "", "component", "state", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "metadata", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)V", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)Lcom/withpersona/sdk2/inquiry/tracking/model/PermissionTrackingEventData;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PermissionTrackingEventData {
    public final String component;
    public final TrackingMetadata metadata;
    public final String state;

    public PermissionTrackingEventData(@Json(name = "type") String str, @Json(name = "state") String str2, TrackingMetadata trackingMetadata) {
        str.getClass();
        str2.getClass();
        this.component = str;
        this.state = str2;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ PermissionTrackingEventData(String str, String str2, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : trackingMetadata);
    }

    public static /* synthetic */ PermissionTrackingEventData copy$default(PermissionTrackingEventData permissionTrackingEventData, String str, String str2, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = permissionTrackingEventData.component;
        }
        if ((i2 & 2) != 0) {
            str2 = permissionTrackingEventData.state;
        }
        if ((i2 & 4) != 0) {
            trackingMetadata = permissionTrackingEventData.metadata;
        }
        return permissionTrackingEventData.copy(str, str2, trackingMetadata);
    }

    public final PermissionTrackingEventData copy(@Json(name = "type") String component, @Json(name = "state") String state, TrackingMetadata metadata) {
        component.getClass();
        state.getClass();
        return new PermissionTrackingEventData(component, state, metadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PermissionTrackingEventData)) {
            return false;
        }
        PermissionTrackingEventData permissionTrackingEventData = (PermissionTrackingEventData) obj;
        return Intrinsics.areEqual(this.component, permissionTrackingEventData.component) && Intrinsics.areEqual(this.state, permissionTrackingEventData.state) && Intrinsics.areEqual(this.metadata, permissionTrackingEventData.metadata);
    }

    public final int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.component.hashCode() * 31, 31, this.state);
        TrackingMetadata trackingMetadata = this.metadata;
        return iM + (trackingMetadata == null ? 0 : trackingMetadata.hashCode());
    }

    public final String toString() {
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("PermissionTrackingEventData(component=", this.component, ", state=", this.state, ", metadata=");
        sbM.append(this.metadata);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
