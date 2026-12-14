package com.amazon.rabbit.android.securedelivery.recordsecuredeliverymetrics;

import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.react.NativeModuleInitializer$$ExternalSyntheticLambda54;
import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordSecureDeliveryMetricsContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0013\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0014J\u001c\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0016J\u001c\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u0018J\u001c\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u001aJ\u001c\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u001cJs\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\"\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006$"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/recordsecuredeliverymetrics/RecordSecureDeliveryMetricsContract;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", MessageBusConstant.ATTRIBUTES, "", "metrics", "", "commonAttributes", "commonMetrics", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getEventName$RabbitAndroidSecureDelivery_release", "()Ljava/lang/String;", "getAttributes$RabbitAndroidSecureDelivery_release", "()Ljava/util/Map;", "getMetrics$RabbitAndroidSecureDelivery_release", "getCommonAttributes$RabbitAndroidSecureDelivery_release", "getCommonMetrics$RabbitAndroidSecureDelivery_release", "component1", "component1$RabbitAndroidSecureDelivery_release", "component2", "component2$RabbitAndroidSecureDelivery_release", "component3", "component3$RabbitAndroidSecureDelivery_release", "component4", "component4$RabbitAndroidSecureDelivery_release", "component5", "component5$RabbitAndroidSecureDelivery_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecordSecureDeliveryMetricsContract {
    private final Map<String, String> attributes;
    private final Map<String, String> commonAttributes;
    private final Map<String, Number> commonMetrics;
    private final String eventName;
    private final Map<String, Number> metrics;

    /* JADX WARN: Multi-variable type inference failed */
    public RecordSecureDeliveryMetricsContract(String eventName, Map<String, String> map, Map<String, ? extends Number> map2, Map<String, String> map3, Map<String, ? extends Number> map4) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.attributes = map;
        this.metrics = map2;
        this.commonAttributes = map3;
        this.commonMetrics = map4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecordSecureDeliveryMetricsContract copy$default(RecordSecureDeliveryMetricsContract recordSecureDeliveryMetricsContract, String str, Map map, Map map2, Map map3, Map map4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = recordSecureDeliveryMetricsContract.eventName;
        }
        if ((i2 & 2) != 0) {
            map = recordSecureDeliveryMetricsContract.attributes;
        }
        if ((i2 & 4) != 0) {
            map2 = recordSecureDeliveryMetricsContract.metrics;
        }
        if ((i2 & 8) != 0) {
            map3 = recordSecureDeliveryMetricsContract.commonAttributes;
        }
        if ((i2 & 16) != 0) {
            map4 = recordSecureDeliveryMetricsContract.commonMetrics;
        }
        Map map5 = map4;
        Map map6 = map2;
        return recordSecureDeliveryMetricsContract.copy(str, map, map6, map3, map5);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidSecureDelivery_release, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    public final Map<String, String> component2$RabbitAndroidSecureDelivery_release() {
        return this.attributes;
    }

    public final Map<String, Number> component3$RabbitAndroidSecureDelivery_release() {
        return this.metrics;
    }

    public final Map<String, String> component4$RabbitAndroidSecureDelivery_release() {
        return this.commonAttributes;
    }

    public final Map<String, Number> component5$RabbitAndroidSecureDelivery_release() {
        return this.commonMetrics;
    }

    public final RecordSecureDeliveryMetricsContract copy(String eventName, Map<String, String> attributes, Map<String, ? extends Number> metrics, Map<String, String> commonAttributes, Map<String, ? extends Number> commonMetrics) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return new RecordSecureDeliveryMetricsContract(eventName, attributes, metrics, commonAttributes, commonMetrics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordSecureDeliveryMetricsContract)) {
            return false;
        }
        RecordSecureDeliveryMetricsContract recordSecureDeliveryMetricsContract = (RecordSecureDeliveryMetricsContract) other;
        return Intrinsics.areEqual(this.eventName, recordSecureDeliveryMetricsContract.eventName) && Intrinsics.areEqual(this.attributes, recordSecureDeliveryMetricsContract.attributes) && Intrinsics.areEqual(this.metrics, recordSecureDeliveryMetricsContract.metrics) && Intrinsics.areEqual(this.commonAttributes, recordSecureDeliveryMetricsContract.commonAttributes) && Intrinsics.areEqual(this.commonMetrics, recordSecureDeliveryMetricsContract.commonMetrics);
    }

    public final Map<String, String> getAttributes$RabbitAndroidSecureDelivery_release() {
        return this.attributes;
    }

    public final Map<String, String> getCommonAttributes$RabbitAndroidSecureDelivery_release() {
        return this.commonAttributes;
    }

    public final Map<String, Number> getCommonMetrics$RabbitAndroidSecureDelivery_release() {
        return this.commonMetrics;
    }

    public final String getEventName$RabbitAndroidSecureDelivery_release() {
        return this.eventName;
    }

    public final Map<String, Number> getMetrics$RabbitAndroidSecureDelivery_release() {
        return this.metrics;
    }

    public int hashCode() {
        int iHashCode = this.eventName.hashCode() * 31;
        Map<String, String> map = this.attributes;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Number> map2 = this.metrics;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.commonAttributes;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, Number> map4 = this.commonMetrics;
        return iHashCode4 + (map4 != null ? map4.hashCode() : 0);
    }

    public String toString() {
        String str = this.eventName;
        Map<String, String> map = this.attributes;
        Map<String, Number> map2 = this.metrics;
        Map<String, String> map3 = this.commonAttributes;
        Map<String, Number> map4 = this.commonMetrics;
        StringBuilder sbM = NativeModuleInitializer$$ExternalSyntheticLambda54.m("RecordSecureDeliveryMetricsContract(eventName=", str, ", attributes=", ", metrics=", map);
        sbM.append(map2);
        sbM.append(", commonAttributes=");
        sbM.append(map3);
        sbM.append(", commonMetrics=");
        return AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, map4, sbM);
    }
}
