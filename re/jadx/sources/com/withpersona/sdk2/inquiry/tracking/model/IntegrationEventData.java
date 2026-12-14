package com.withpersona.sdk2.inquiry.tracking.model;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-f1f3cb9fd0b6ebe31cc80c1915ead8e2b4ae35a9d093a3007c151f066f974b29 */
/* JADX INFO: loaded from: classes19.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/IntegrationEventData;", "", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class IntegrationEventData {
    public final Boolean isAuthTabEnabled;
    public final TrackingMetadata metadata;
    public final IntegrationState state;
    public final String url;

    public IntegrationEventData() {
        this(null, null, null, null, 15, null);
    }

    public IntegrationEventData(IntegrationState integrationState, String str, Boolean bool, TrackingMetadata trackingMetadata) {
        this.state = integrationState;
        this.url = str;
        this.isAuthTabEnabled = bool;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ IntegrationEventData(IntegrationState integrationState, String str, Boolean bool, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : integrationState, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : bool, (i2 & 8) != 0 ? null : trackingMetadata);
    }

    public static IntegrationEventData copy$default(IntegrationEventData integrationEventData, IntegrationState integrationState, String str, Boolean bool, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            integrationState = integrationEventData.state;
        }
        if ((i2 & 2) != 0) {
            str = integrationEventData.url;
        }
        if ((i2 & 4) != 0) {
            bool = integrationEventData.isAuthTabEnabled;
        }
        if ((i2 & 8) != 0) {
            trackingMetadata = integrationEventData.metadata;
        }
        integrationEventData.getClass();
        return new IntegrationEventData(integrationState, str, bool, trackingMetadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntegrationEventData)) {
            return false;
        }
        IntegrationEventData integrationEventData = (IntegrationEventData) obj;
        return this.state == integrationEventData.state && Intrinsics.areEqual(this.url, integrationEventData.url) && Intrinsics.areEqual(this.isAuthTabEnabled, integrationEventData.isAuthTabEnabled) && Intrinsics.areEqual(this.metadata, integrationEventData.metadata);
    }

    public final int hashCode() {
        IntegrationState integrationState = this.state;
        int iHashCode = (integrationState == null ? 0 : integrationState.hashCode()) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isAuthTabEnabled;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        TrackingMetadata trackingMetadata = this.metadata;
        return iHashCode3 + (trackingMetadata != null ? trackingMetadata.hashCode() : 0);
    }

    public final String toString() {
        return "IntegrationEventData(state=" + this.state + ", url=" + this.url + ", isAuthTabEnabled=" + this.isAuthTabEnabled + ", metadata=" + this.metadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
