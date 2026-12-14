package com.amazon.rabbit.android.securedelivery.initaccesspointdata;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitAccessPointDataContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/MetricValues;", "", "commonAttributes", "", "", "<init>", "(Ljava/util/Map;)V", "getCommonAttributes", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MetricValues {
    private final Map<String, String> commonAttributes;

    /* JADX WARN: Multi-variable type inference failed */
    public MetricValues() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public MetricValues(Map<String, String> commonAttributes) {
        Intrinsics.checkNotNullParameter(commonAttributes, "commonAttributes");
        this.commonAttributes = commonAttributes;
    }

    public /* synthetic */ MetricValues(Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MapsKt__MapsKt.emptyMap() : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MetricValues copy$default(MetricValues metricValues, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = metricValues.commonAttributes;
        }
        return metricValues.copy(map);
    }

    public final Map<String, String> component1() {
        return this.commonAttributes;
    }

    public final MetricValues copy(Map<String, String> commonAttributes) {
        Intrinsics.checkNotNullParameter(commonAttributes, "commonAttributes");
        return new MetricValues(commonAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MetricValues) && Intrinsics.areEqual(this.commonAttributes, ((MetricValues) other).commonAttributes);
    }

    public final Map<String, String> getCommonAttributes() {
        return this.commonAttributes;
    }

    public int hashCode() {
        return this.commonAttributes.hashCode();
    }

    public String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("MetricValues(commonAttributes=", CrashDetailKeys.CLOSED_PARENTHESIS, this.commonAttributes);
    }
}
