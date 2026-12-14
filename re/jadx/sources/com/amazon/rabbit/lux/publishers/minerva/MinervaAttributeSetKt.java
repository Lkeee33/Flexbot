package com.amazon.rabbit.lux.publishers.minerva;

import com.amazon.minerva.client.thirdparty.api.MetricEvent;
import com.amazon.minerva.client.thirdparty.api.Predefined;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinervaAttributeSet.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"addPredefined", "", "Lcom/amazon/minerva/client/thirdparty/api/MetricEvent;", "shouldAdd", "", "value", "Lcom/amazon/minerva/client/thirdparty/api/Predefined;", "RabbitAndroidLuxCore_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class MinervaAttributeSetKt {
    public static final void addPredefined(MetricEvent metricEvent, boolean z2, Predefined value) {
        Intrinsics.checkNotNullParameter(metricEvent, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (z2) {
            metricEvent.addPredefined(value);
        }
    }
}
