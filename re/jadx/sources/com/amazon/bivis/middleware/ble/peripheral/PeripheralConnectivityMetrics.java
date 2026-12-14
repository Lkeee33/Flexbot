package com.amazon.bivis.middleware.ble.peripheral;

import com.amazon.bivis.middleware.metric.MiddlewareMetric;
import com.amazon.bivis.middleware.metric.MiddlewareMetricConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PeripheralConnectivityMetrics.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/PeripheralConnectivityMetrics;", "", "<init>", "()V", "NAMESPACE", "", "Metrics", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PeripheralConnectivityMetrics {
    public static final PeripheralConnectivityMetrics INSTANCE = new PeripheralConnectivityMetrics();
    private static final String NAMESPACE = "peripheral_connectivity_manager";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: PeripheralConnectivityMetrics.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0005\u001a\u00020\u0006H&j\u0002\b\u0004¨\u0006\u0007"}, d2 = {"Lcom/amazon/bivis/middleware/ble/peripheral/PeripheralConnectivityMetrics$Metrics;", "", "<init>", "(Ljava/lang/String;I)V", "HANDSHAKE_TIMEOUT", "getMiddlewareMetric", "Lcom/amazon/bivis/middleware/metric/MiddlewareMetric;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static abstract class Metrics {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Metrics[] $VALUES;
        public static final Metrics HANDSHAKE_TIMEOUT = new HANDSHAKE_TIMEOUT("HANDSHAKE_TIMEOUT", 0);

        /* JADX INFO: compiled from: PeripheralConnectivityMetrics.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/amazon/bivis/middleware/ble/peripheral/PeripheralConnectivityMetrics.Metrics.HANDSHAKE_TIMEOUT", "Lcom/amazon/bivis/middleware/ble/peripheral/PeripheralConnectivityMetrics$Metrics;", "getMiddlewareMetric", "Lcom/amazon/bivis/middleware/metric/MiddlewareMetric;", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
        public static final class HANDSHAKE_TIMEOUT extends Metrics {
            public HANDSHAKE_TIMEOUT(String str, int i2) {
                super(str, i2, null);
            }

            @Override // com.amazon.bivis.middleware.ble.peripheral.PeripheralConnectivityMetrics.Metrics
            public MiddlewareMetric getMiddlewareMetric() {
                return new MiddlewareMetric(MiddlewareMetricConstants.HANDSHAKE_TIMEOUT, PeripheralConnectivityMetrics.NAMESPACE, null, null, null, null, 60, null);
            }
        }

        private static final /* synthetic */ Metrics[] $values() {
            return new Metrics[]{HANDSHAKE_TIMEOUT};
        }

        static {
            Metrics[] metricsArr$values = $values();
            $VALUES = metricsArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(metricsArr$values);
        }

        private Metrics(String str, int i2) {
            super(str, i2);
        }

        public /* synthetic */ Metrics(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i2);
        }

        public static EnumEntries<Metrics> getEntries() {
            return $ENTRIES;
        }

        public static Metrics valueOf(String str) {
            return (Metrics) Enum.valueOf(Metrics.class, str);
        }

        public static Metrics[] values() {
            return (Metrics[]) $VALUES.clone();
        }

        public abstract MiddlewareMetric getMiddlewareMetric();
    }

    private PeripheralConnectivityMetrics() {
    }
}
