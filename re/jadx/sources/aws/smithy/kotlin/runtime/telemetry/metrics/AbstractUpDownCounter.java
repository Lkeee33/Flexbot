package aws.smithy.kotlin.runtime.telemetry.metrics;

import aws.smithy.kotlin.runtime.collections.Attributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractUpDownCounter.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/metrics/AbstractUpDownCounter;", "Laws/smithy/kotlin/runtime/telemetry/metrics/UpDownCounter;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractUpDownCounter implements UpDownCounter {
    @Override // aws.smithy.kotlin.runtime.telemetry.metrics.UpDownCounter
    public final void add(Attributes attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
    }
}
