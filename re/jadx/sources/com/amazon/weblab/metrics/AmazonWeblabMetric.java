package com.amazon.weblab.metrics;

import a.F$$ExternalSyntheticOutline1;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetricsWriter.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/amazon/weblab/metrics/AmazonWeblabMetric;", "", "metricType", "", "value", "", "dimensions", "", "(Ljava/lang/String;JLjava/util/Map;)V", "getDimensions", "()Ljava/util/Map;", "setDimensions", "(Ljava/util/Map;)V", "getMetricType", "()Ljava/lang/String;", "setMetricType", "(Ljava/lang/String;)V", "getValue", "()J", "setValue", "(J)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "WeblabAndroidClient_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AmazonWeblabMetric {
    private Map<String, String> dimensions;
    private String metricType;
    private long value;

    public AmazonWeblabMetric(String metricType, long j2, Map<String, String> dimensions) {
        Intrinsics.checkNotNullParameter(metricType, "metricType");
        Intrinsics.checkNotNullParameter(dimensions, "dimensions");
        this.metricType = metricType;
        this.value = j2;
        this.dimensions = dimensions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AmazonWeblabMetric copy$default(AmazonWeblabMetric amazonWeblabMetric, String str, long j2, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = amazonWeblabMetric.metricType;
        }
        if ((i2 & 2) != 0) {
            j2 = amazonWeblabMetric.value;
        }
        if ((i2 & 4) != 0) {
            map = amazonWeblabMetric.dimensions;
        }
        return amazonWeblabMetric.copy(str, j2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMetricType() {
        return this.metricType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getValue() {
        return this.value;
    }

    public final Map<String, String> component3() {
        return this.dimensions;
    }

    public final AmazonWeblabMetric copy(String metricType, long value, Map<String, String> dimensions) {
        Intrinsics.checkNotNullParameter(metricType, "metricType");
        Intrinsics.checkNotNullParameter(dimensions, "dimensions");
        return new AmazonWeblabMetric(metricType, value, dimensions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AmazonWeblabMetric)) {
            return false;
        }
        AmazonWeblabMetric amazonWeblabMetric = (AmazonWeblabMetric) other;
        return Intrinsics.areEqual(this.metricType, amazonWeblabMetric.metricType) && this.value == amazonWeblabMetric.value && Intrinsics.areEqual(this.dimensions, amazonWeblabMetric.dimensions);
    }

    public final Map<String, String> getDimensions() {
        return this.dimensions;
    }

    public final String getMetricType() {
        return this.metricType;
    }

    public final long getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.dimensions.hashCode() + F$$ExternalSyntheticOutline1.m(this.metricType.hashCode() * 31, 31, this.value);
    }

    public final void setDimensions(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.dimensions = map;
    }

    public final void setMetricType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.metricType = str;
    }

    public final void setValue(long j2) {
        this.value = j2;
    }

    public String toString() {
        String str = this.metricType;
        long j2 = this.value;
        Map<String, String> map = this.dimensions;
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "AmazonWeblabMetric(metricType=", str, ", value=");
        sbM.append(", dimensions=");
        sbM.append(map);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
