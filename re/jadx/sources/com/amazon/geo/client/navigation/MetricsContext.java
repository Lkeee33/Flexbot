package com.amazon.geo.client.navigation;

import com.snapchat.djinni.NativeObjectManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes24.dex */
public abstract class MetricsContext {

    public static final class CppProxy extends MetricsContext {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private CppProxy(long j2) {
            if (j2 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j2;
            NativeObjectManager.register(this, j2);
        }

        public static native void nativeDestroy(long j2);

        private native MetricEmitterListener native_getMetricEmitterListener(long j2);

        private native MetricsConfig native_getMetricsConfig(long j2);

        @Override // com.amazon.geo.client.navigation.MetricsContext
        public MetricEmitterListener getMetricEmitterListener() {
            return native_getMetricEmitterListener(this.nativeRef);
        }

        @Override // com.amazon.geo.client.navigation.MetricsContext
        public MetricsConfig getMetricsConfig() {
            return native_getMetricsConfig(this.nativeRef);
        }
    }

    public static native MetricsContext createMetricsContext(MetricEmitterListener metricEmitterListener, MetricsConfig metricsConfig);

    public abstract MetricEmitterListener getMetricEmitterListener();

    public abstract MetricsConfig getMetricsConfig();
}
