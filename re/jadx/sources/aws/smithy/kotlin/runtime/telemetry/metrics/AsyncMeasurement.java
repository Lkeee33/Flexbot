package aws.smithy.kotlin.runtime.telemetry.metrics;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import aws.smithy.kotlin.runtime.telemetry.context.Context;
import java.lang.Number;

/* JADX INFO: compiled from: Gauge.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface AsyncMeasurement<T extends Number> {
    static /* synthetic */ void record$default(AsyncMeasurement asyncMeasurement, Number number, Attributes attributes, Context context, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: record");
        }
        if ((i2 & 2) != 0) {
            AttributesKt.emptyAttributes();
        }
        asyncMeasurement.record();
    }

    void record();
}
