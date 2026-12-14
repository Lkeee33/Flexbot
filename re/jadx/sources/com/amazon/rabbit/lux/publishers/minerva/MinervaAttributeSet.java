package com.amazon.rabbit.lux.publishers.minerva;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.minerva.client.thirdparty.api.MetricEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinervaAttributeSet.kt */
/* JADX INFO: loaded from: classes16.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/amazon/rabbit/lux/publishers/minerva/MinervaAttributeSet;", "", "mMetricGroupId", "", "mSchemaId", "samplingRate", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "metricEvent", "Lcom/amazon/minerva/client/thirdparty/api/MetricEvent;", "getMetricEvent", "()Lcom/amazon/minerva/client/thirdparty/api/MetricEvent;", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MinervaAttributeSet {
    public static final int $stable = 8;
    private final MetricEvent metricEvent;

    public MinervaAttributeSet(String mMetricGroupId, String mSchemaId, int i2) {
        Intrinsics.checkNotNullParameter(mMetricGroupId, "mMetricGroupId");
        Intrinsics.checkNotNullParameter(mSchemaId, "mSchemaId");
        this.metricEvent = new MetricEvent(mMetricGroupId, mSchemaId, i2);
    }

    public final MetricEvent getMetricEvent() {
        return this.metricEvent;
    }
}
