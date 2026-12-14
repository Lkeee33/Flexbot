package aws.smithy.kotlin.runtime.telemetry.metrics;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import aws.smithy.kotlin.runtime.telemetry.context.Context;
import java.lang.Number;
import kotlin.Metadata;

/* JADX INFO: compiled from: Histogram.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Histogram<T extends Number> {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Histogram.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\f\u0012\u0004\u0012\u00020\u000b0\u0005j\u0002`\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u000e"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/metrics/Histogram$Companion;", "", "<init>", "()V", "DoubleNone", "Laws/smithy/kotlin/runtime/telemetry/metrics/Histogram;", "", "Laws/smithy/kotlin/runtime/telemetry/metrics/DoubleHistogram;", "getDoubleNone", "()Laws/smithy/kotlin/runtime/telemetry/metrics/Histogram;", "LongNone", "", "Laws/smithy/kotlin/runtime/telemetry/metrics/LongHistogram;", "getLongNone", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Histogram<Double> DoubleNone = new AbstractHistogram<Double>() { // from class: aws.smithy.kotlin.runtime.telemetry.metrics.Histogram$Companion$DoubleNone$1
        };
        private static final Histogram<Long> LongNone = new AbstractHistogram<Long>() { // from class: aws.smithy.kotlin.runtime.telemetry.metrics.Histogram$Companion$LongNone$1
        };

        private Companion() {
        }

        public static Histogram getDoubleNone() {
            return DoubleNone;
        }

        public static Histogram getLongNone() {
            return LongNone;
        }
    }

    static /* synthetic */ void record$default(Histogram histogram, Number number, Attributes attributes, Context context, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: record");
        }
        if ((i2 & 2) != 0) {
            attributes = AttributesKt.emptyAttributes();
        }
        histogram.record(number, attributes);
    }

    void record(Number number, Attributes attributes);
}
