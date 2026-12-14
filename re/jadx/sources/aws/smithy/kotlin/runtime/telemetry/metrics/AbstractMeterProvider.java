package aws.smithy.kotlin.runtime.telemetry.metrics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractMeterProvider.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/metrics/AbstractMeterProvider;", "Laws/smithy/kotlin/runtime/telemetry/metrics/MeterProvider;", "<init>", "()V", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractMeterProvider implements MeterProvider {
    @Override // aws.smithy.kotlin.runtime.telemetry.metrics.MeterProvider
    public final Meter getOrCreateMeter(String scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Meter.Companion.getClass();
        return Meter.Companion.getNone();
    }
}
