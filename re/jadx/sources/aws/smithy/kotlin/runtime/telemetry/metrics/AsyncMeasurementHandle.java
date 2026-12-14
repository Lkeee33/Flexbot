package aws.smithy.kotlin.runtime.telemetry.metrics;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;

/* JADX INFO: compiled from: Gauge.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface AsyncMeasurementHandle {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Gauge.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/metrics/AsyncMeasurementHandle$Companion;", "", "<init>", "()V", StandardDeliveryMetrics.NONE, "Laws/smithy/kotlin/runtime/telemetry/metrics/AsyncMeasurementHandle;", "getNone", "()Laws/smithy/kotlin/runtime/telemetry/metrics/AsyncMeasurementHandle;", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final AsyncMeasurementHandle None = new AbstractAsyncMeasurementHandle() { // from class: aws.smithy.kotlin.runtime.telemetry.metrics.AsyncMeasurementHandle$Companion$None$1
        };

        private Companion() {
        }

        public static AsyncMeasurementHandle getNone() {
            return None;
        }
    }
}
