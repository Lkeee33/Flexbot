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
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ@\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonEventData;", "", "Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonType;", "type", "", "buttonName", "stepName", "Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;", "metadata", "<init>", "(Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonType;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)V", "copy", "(Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonType;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/tracking/model/TrackingMetadata;)Lcom/withpersona/sdk2/inquiry/tracking/model/UiStepButtonEventData;", "tracking-events_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class UiStepButtonEventData {
    public final String buttonName;
    public final TrackingMetadata metadata;
    public final String stepName;
    public final UiStepButtonType type;

    public UiStepButtonEventData() {
        this(null, null, null, null, 15, null);
    }

    public UiStepButtonEventData(UiStepButtonType uiStepButtonType, @Json(name = "button_name") String str, @Json(name = "step_name") String str2, TrackingMetadata trackingMetadata) {
        this.type = uiStepButtonType;
        this.buttonName = str;
        this.stepName = str2;
        this.metadata = trackingMetadata;
    }

    public /* synthetic */ UiStepButtonEventData(UiStepButtonType uiStepButtonType, String str, String str2, TrackingMetadata trackingMetadata, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : uiStepButtonType, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? null : trackingMetadata);
    }

    public static /* synthetic */ UiStepButtonEventData copy$default(UiStepButtonEventData uiStepButtonEventData, UiStepButtonType uiStepButtonType, String str, String str2, TrackingMetadata trackingMetadata, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            uiStepButtonType = uiStepButtonEventData.type;
        }
        if ((i2 & 2) != 0) {
            str = uiStepButtonEventData.buttonName;
        }
        if ((i2 & 4) != 0) {
            str2 = uiStepButtonEventData.stepName;
        }
        if ((i2 & 8) != 0) {
            trackingMetadata = uiStepButtonEventData.metadata;
        }
        return uiStepButtonEventData.copy(uiStepButtonType, str, str2, trackingMetadata);
    }

    public final UiStepButtonEventData copy(UiStepButtonType type, @Json(name = "button_name") String buttonName, @Json(name = "step_name") String stepName, TrackingMetadata metadata) {
        return new UiStepButtonEventData(type, buttonName, stepName, metadata);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UiStepButtonEventData)) {
            return false;
        }
        UiStepButtonEventData uiStepButtonEventData = (UiStepButtonEventData) obj;
        return this.type == uiStepButtonEventData.type && Intrinsics.areEqual(this.buttonName, uiStepButtonEventData.buttonName) && Intrinsics.areEqual(this.stepName, uiStepButtonEventData.stepName) && Intrinsics.areEqual(this.metadata, uiStepButtonEventData.metadata);
    }

    public final int hashCode() {
        UiStepButtonType uiStepButtonType = this.type;
        int iHashCode = (uiStepButtonType == null ? 0 : uiStepButtonType.hashCode()) * 31;
        String str = this.buttonName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.stepName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        TrackingMetadata trackingMetadata = this.metadata;
        return iHashCode3 + (trackingMetadata != null ? trackingMetadata.hashCode() : 0);
    }

    public final String toString() {
        return "UiStepButtonEventData(type=" + this.type + ", buttonName=" + this.buttonName + ", stepName=" + this.stepName + ", metadata=" + this.metadata + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
