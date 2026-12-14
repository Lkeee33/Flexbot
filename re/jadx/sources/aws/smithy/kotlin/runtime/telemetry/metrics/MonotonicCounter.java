package aws.smithy.kotlin.runtime.telemetry.metrics;

import aws.smithy.kotlin.runtime.collections.Attributes;
import aws.smithy.kotlin.runtime.collections.AttributesKt;
import aws.smithy.kotlin.runtime.telemetry.context.Context;
import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;

/* JADX INFO: compiled from: MonotonicCounter.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface MonotonicCounter {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MonotonicCounter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/metrics/MonotonicCounter$Companion;", "", "<init>", "()V", StandardDeliveryMetrics.NONE, "Laws/smithy/kotlin/runtime/telemetry/metrics/MonotonicCounter;", "getNone", "()Laws/smithy/kotlin/runtime/telemetry/metrics/MonotonicCounter;", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final MonotonicCounter None = new AbstractMonotonicCounter() { // from class: aws.smithy.kotlin.runtime.telemetry.metrics.MonotonicCounter$Companion$None$1
        };

        private Companion() {
        }

        public static MonotonicCounter getNone() {
            return None;
        }
    }

    static /* synthetic */ void add$default(MonotonicCounter monotonicCounter, long j2, Attributes attributes, Context context, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: add");
        }
        if ((i2 & 2) != 0) {
            attributes = AttributesKt.emptyAttributes();
        }
        monotonicCounter.add(attributes);
    }

    void add(Attributes attributes);
}
