package com.amazon.flex.scheduling.lux;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lux.api.LuxEnvelopeCollector;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlexSchedulingEnvelopeCollector.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\r"}, d2 = {"Lcom/amazon/flex/scheduling/lux/FlexSchedulingEnvelopeCollector;", "Lcom/amazon/lux/api/LuxEnvelopeCollector;", "Lcom/amazon/flex/scheduling/lux/FlexSchedulingMetric;", "<init>", "()V", "collectSessionId", "", "sessionId", "", "attributeSet", "collectRootSessionId", "rootSessionId", "collect", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FlexSchedulingEnvelopeCollector implements LuxEnvelopeCollector<FlexSchedulingMetric> {
    public static final int $stable = 0;

    @Override // com.amazon.lux.api.LuxCollector
    public void collect(FlexSchedulingMetric attributeSet) {
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        attributeSet.setPredefinedSoftwareVersion(true);
        attributeSet.setPredefinedPlatform(true);
        attributeSet.setPredefinedHardware(true);
        attributeSet.setPredefinedModel(true);
        attributeSet.setPredefinedCustomerId(true);
        attributeSet.setPredefinedCountryOfResidence(true);
    }

    @Override // com.amazon.lux.api.LuxEnvelopeCollector
    public void collectRootSessionId(String rootSessionId, FlexSchedulingMetric attributeSet) {
        Intrinsics.checkNotNullParameter(rootSessionId, "rootSessionId");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        attributeSet.setRootSessionId(rootSessionId);
    }

    @Override // com.amazon.lux.api.LuxEnvelopeCollector
    public void collectSessionId(String sessionId, FlexSchedulingMetric attributeSet) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        attributeSet.setSessionId(sessionId);
    }
}
