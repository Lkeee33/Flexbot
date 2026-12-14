package aws.smithy.kotlin.runtime.telemetry.metrics;

import com.amazon.rabbit.android.delivery.util.StandardDeliveryMetrics;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Meter.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface Meter {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: Meter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Laws/smithy/kotlin/runtime/telemetry/metrics/Meter$Companion;", "", "<init>", "()V", StandardDeliveryMetrics.NONE, "Laws/smithy/kotlin/runtime/telemetry/metrics/Meter;", "getNone", "()Laws/smithy/kotlin/runtime/telemetry/metrics/Meter;", "telemetry-api"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Meter None = new AbstractMeter() { // from class: aws.smithy.kotlin.runtime.telemetry.metrics.Meter$Companion$None$1
        };

        private Companion() {
        }

        public static Meter getNone() {
            return None;
        }
    }

    static /* synthetic */ AsyncMeasurementHandle createAsyncUpDownCounter$default(Meter meter, String str, Function1 function1, String str2, String str3, int i2, Object obj) {
        if (obj == null) {
            return meter.createAsyncUpDownCounter(str, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createAsyncUpDownCounter");
    }

    static /* synthetic */ AsyncMeasurementHandle createDoubleGauge$default(Meter meter, String str, Function1 function1, String str2, String str3, int i2, Object obj) {
        if (obj == null) {
            return meter.createDoubleGauge(str, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDoubleGauge");
    }

    static /* synthetic */ Histogram createDoubleHistogram$default(Meter meter, String str, String str2, String str3, int i2, Object obj) {
        if (obj == null) {
            return meter.createDoubleHistogram(str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDoubleHistogram");
    }

    static /* synthetic */ AsyncMeasurementHandle createLongGauge$default(Meter meter, String str, Function1 function1, String str2, String str3, int i2, Object obj) {
        if (obj == null) {
            return meter.createLongGauge(str, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLongGauge");
    }

    static /* synthetic */ Histogram createLongHistogram$default(Meter meter, String str, String str2, String str3, int i2, Object obj) {
        if (obj == null) {
            return meter.createLongHistogram(str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLongHistogram");
    }

    static /* synthetic */ MonotonicCounter createMonotonicCounter$default(Meter meter, String str, String str2, String str3, int i2, Object obj) {
        if (obj == null) {
            return meter.createMonotonicCounter(str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createMonotonicCounter");
    }

    static /* synthetic */ UpDownCounter createUpDownCounter$default(Meter meter, String str, String str2, String str3, int i2, Object obj) {
        if (obj == null) {
            return meter.createUpDownCounter(str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createUpDownCounter");
    }

    AsyncMeasurementHandle createAsyncUpDownCounter(String str, Function1 function1);

    AsyncMeasurementHandle createDoubleGauge(String str, Function1 function1);

    Histogram createDoubleHistogram(String str);

    AsyncMeasurementHandle createLongGauge(String str, Function1 function1);

    Histogram createLongHistogram(String str);

    MonotonicCounter createMonotonicCounter(String str);

    UpDownCounter createUpDownCounter(String str);
}
