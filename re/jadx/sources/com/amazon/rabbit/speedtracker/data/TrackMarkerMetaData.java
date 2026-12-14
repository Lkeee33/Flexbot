package com.amazon.rabbit.speedtracker.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.switchyard.mads.sdk.MadsConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrackMarkerMetaData.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J9\u0010\u0010\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\bHÖ\u0081\u0004R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/speedtracker/data/TrackMarkerMetaData;", "", "customMetrics", "", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "", MadsConstants.JSON_CUSTOM_ATTRIBUTES, "Lcom/amazon/rabbitmobilemetrics/keys/EventAttributes;", "", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getCustomMetrics", "()Ljava/util/Map;", "getCustomAttributes", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitSpeedTracker-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TrackMarkerMetaData {
    private final Map<EventAttributes, String> customAttributes;
    private final Map<EventMetrics, Number> customMetrics;

    /* JADX WARN: Multi-variable type inference failed */
    public TrackMarkerMetaData() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TrackMarkerMetaData(Map<EventMetrics, ? extends Number> map, Map<EventAttributes, String> map2) {
        this.customMetrics = map;
        this.customAttributes = map2;
    }

    public /* synthetic */ TrackMarkerMetaData(Map map, Map map2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : map, (i2 & 2) != 0 ? null : map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrackMarkerMetaData copy$default(TrackMarkerMetaData trackMarkerMetaData, Map map, Map map2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = trackMarkerMetaData.customMetrics;
        }
        if ((i2 & 2) != 0) {
            map2 = trackMarkerMetaData.customAttributes;
        }
        return trackMarkerMetaData.copy(map, map2);
    }

    public final Map<EventMetrics, Number> component1() {
        return this.customMetrics;
    }

    public final Map<EventAttributes, String> component2() {
        return this.customAttributes;
    }

    public final TrackMarkerMetaData copy(Map<EventMetrics, ? extends Number> customMetrics, Map<EventAttributes, String> customAttributes) {
        return new TrackMarkerMetaData(customMetrics, customAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackMarkerMetaData)) {
            return false;
        }
        TrackMarkerMetaData trackMarkerMetaData = (TrackMarkerMetaData) other;
        return Intrinsics.areEqual(this.customMetrics, trackMarkerMetaData.customMetrics) && Intrinsics.areEqual(this.customAttributes, trackMarkerMetaData.customAttributes);
    }

    public final Map<EventAttributes, String> getCustomAttributes() {
        return this.customAttributes;
    }

    public final Map<EventMetrics, Number> getCustomMetrics() {
        return this.customMetrics;
    }

    public int hashCode() {
        Map<EventMetrics, Number> map = this.customMetrics;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<EventAttributes, String> map2 = this.customAttributes;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "TrackMarkerMetaData(customMetrics=" + this.customMetrics + ", customAttributes=" + this.customAttributes + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
