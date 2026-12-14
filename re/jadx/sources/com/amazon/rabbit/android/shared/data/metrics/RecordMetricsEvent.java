package com.amazon.rabbit.android.shared.data.metrics;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda54;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordMetricsContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005HÆ\u0003JC\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/shared/data/metrics/RecordMetricsEvent;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", MessageBusConstant.ATTRIBUTES, "", "Lcom/amazon/rabbitmobilemetrics/keys/EventAttributes;", "metrics", "Lcom/amazon/rabbitmobilemetrics/keys/EventMetrics;", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "getEventName", "()Ljava/lang/String;", "getAttributes", "()Ljava/util/Map;", "getMetrics", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecordMetricsEvent {
    public static final int $stable = 8;
    private final Map<EventAttributes, String> attributes;
    private final String eventName;
    private final Map<EventMetrics, Integer> metrics;

    public RecordMetricsEvent(String eventName, Map<EventAttributes, String> map, Map<EventMetrics, Integer> map2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.attributes = map;
        this.metrics = map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecordMetricsEvent copy$default(RecordMetricsEvent recordMetricsEvent, String str, Map map, Map map2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recordMetricsEvent.eventName;
        }
        if ((i2 & 2) != 0) {
            map = recordMetricsEvent.attributes;
        }
        if ((i2 & 4) != 0) {
            map2 = recordMetricsEvent.metrics;
        }
        return recordMetricsEvent.copy(str, map, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    public final Map<EventAttributes, String> component2() {
        return this.attributes;
    }

    public final Map<EventMetrics, Integer> component3() {
        return this.metrics;
    }

    public final RecordMetricsEvent copy(String eventName, Map<EventAttributes, String> attributes, Map<EventMetrics, Integer> metrics) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return new RecordMetricsEvent(eventName, attributes, metrics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordMetricsEvent)) {
            return false;
        }
        RecordMetricsEvent recordMetricsEvent = (RecordMetricsEvent) other;
        return Intrinsics.areEqual(this.eventName, recordMetricsEvent.eventName) && Intrinsics.areEqual(this.attributes, recordMetricsEvent.attributes) && Intrinsics.areEqual(this.metrics, recordMetricsEvent.metrics);
    }

    public final Map<EventAttributes, String> getAttributes() {
        return this.attributes;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final Map<EventMetrics, Integer> getMetrics() {
        return this.metrics;
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        Map<EventAttributes, String> map = this.attributes;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<EventMetrics, Integer> map2 = this.metrics;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.metrics, NativeModuleInitializer$$ExternalSyntheticLambda54.m("RecordMetricsEvent(eventName=", this.eventName, ", attributes=", ", metrics=", this.attributes));
    }
}
