package com.amazon.geo.mapsv2.metrics.rendering;

import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.TimersKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.maplibre.android.maps.RenderingStats;

/* JADX INFO: compiled from: RenderingMetricTracker.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001c\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0011\u001a\u00020\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eJ\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010\u001a\u001a\u00020\u0010H\u0002J\b\u0010\u001b\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/amazon/geo/mapsv2/metrics/rendering/RenderingMetricTracker;", "", "<init>", "()V", "encodingTime", "Lcom/amazon/geo/mapsv2/metrics/rendering/RenderingMetric;", "numDrawCalls", "memBuffers", "intervalEncodingTime", "intervalNumDrawCalls", "intervalMemBuffers", "reportTimer", "Ljava/util/Timer;", "reportListener", "Lkotlin/Function1;", "Lcom/amazon/geo/mapsv2/metrics/rendering/RenderingMetricTracker$AggregatedRenderingMetrics;", "", "setReportListener", "listener", "startReports", "interval", "", "stopReports", "addFrame", "frameStats", "Lorg/maplibre/android/maps/RenderingStats;", AttestationMetricValue.FLOW_RESET, "resetInterval", "AggregatedRenderingMetrics", "Companion", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RenderingMetricTracker {
    private static final long RENDERING_INTERVAL_MULTIPLIER = 1000;
    public static final long RENDERING_METRIC_REPORTING_INTERVAL = 300;
    private Function1<? super AggregatedRenderingMetrics, Unit> reportListener;
    private Timer reportTimer;
    private RenderingMetric encodingTime = new RenderingMetric();
    private RenderingMetric numDrawCalls = new RenderingMetric();
    private RenderingMetric memBuffers = new RenderingMetric();
    private RenderingMetric intervalEncodingTime = new RenderingMetric();
    private RenderingMetric intervalNumDrawCalls = new RenderingMetric();
    private RenderingMetric intervalMemBuffers = new RenderingMetric();

    /* JADX INFO: compiled from: RenderingMetricTracker.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/amazon/geo/mapsv2/metrics/rendering/RenderingMetricTracker$AggregatedRenderingMetrics;", "", "encodingTime", "Lcom/amazon/geo/mapsv2/metrics/rendering/RenderingMetric;", "numDrawCalls", "memBuffers", "<init>", "(Lcom/amazon/geo/mapsv2/metrics/rendering/RenderingMetric;Lcom/amazon/geo/mapsv2/metrics/rendering/RenderingMetric;Lcom/amazon/geo/mapsv2/metrics/rendering/RenderingMetric;)V", "getEncodingTime", "()Lcom/amazon/geo/mapsv2/metrics/rendering/RenderingMetric;", "getNumDrawCalls", "getMemBuffers", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AggregatedRenderingMetrics {
        private final RenderingMetric encodingTime;
        private final RenderingMetric memBuffers;
        private final RenderingMetric numDrawCalls;

        public AggregatedRenderingMetrics(RenderingMetric encodingTime, RenderingMetric numDrawCalls, RenderingMetric memBuffers) {
            Intrinsics.checkNotNullParameter(encodingTime, "encodingTime");
            Intrinsics.checkNotNullParameter(numDrawCalls, "numDrawCalls");
            Intrinsics.checkNotNullParameter(memBuffers, "memBuffers");
            this.encodingTime = encodingTime;
            this.numDrawCalls = numDrawCalls;
            this.memBuffers = memBuffers;
        }

        public static /* synthetic */ AggregatedRenderingMetrics copy$default(AggregatedRenderingMetrics aggregatedRenderingMetrics, RenderingMetric renderingMetric, RenderingMetric renderingMetric2, RenderingMetric renderingMetric3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                renderingMetric = aggregatedRenderingMetrics.encodingTime;
            }
            if ((i2 & 2) != 0) {
                renderingMetric2 = aggregatedRenderingMetrics.numDrawCalls;
            }
            if ((i2 & 4) != 0) {
                renderingMetric3 = aggregatedRenderingMetrics.memBuffers;
            }
            return aggregatedRenderingMetrics.copy(renderingMetric, renderingMetric2, renderingMetric3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RenderingMetric getEncodingTime() {
            return this.encodingTime;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final RenderingMetric getNumDrawCalls() {
            return this.numDrawCalls;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final RenderingMetric getMemBuffers() {
            return this.memBuffers;
        }

        public final AggregatedRenderingMetrics copy(RenderingMetric encodingTime, RenderingMetric numDrawCalls, RenderingMetric memBuffers) {
            Intrinsics.checkNotNullParameter(encodingTime, "encodingTime");
            Intrinsics.checkNotNullParameter(numDrawCalls, "numDrawCalls");
            Intrinsics.checkNotNullParameter(memBuffers, "memBuffers");
            return new AggregatedRenderingMetrics(encodingTime, numDrawCalls, memBuffers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AggregatedRenderingMetrics)) {
                return false;
            }
            AggregatedRenderingMetrics aggregatedRenderingMetrics = (AggregatedRenderingMetrics) other;
            return Intrinsics.areEqual(this.encodingTime, aggregatedRenderingMetrics.encodingTime) && Intrinsics.areEqual(this.numDrawCalls, aggregatedRenderingMetrics.numDrawCalls) && Intrinsics.areEqual(this.memBuffers, aggregatedRenderingMetrics.memBuffers);
        }

        public final RenderingMetric getEncodingTime() {
            return this.encodingTime;
        }

        public final RenderingMetric getMemBuffers() {
            return this.memBuffers;
        }

        public final RenderingMetric getNumDrawCalls() {
            return this.numDrawCalls;
        }

        public int hashCode() {
            return this.memBuffers.hashCode() + ((this.numDrawCalls.hashCode() + (this.encodingTime.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "AggregatedRenderingMetrics(encodingTime=" + this.encodingTime + ", numDrawCalls=" + this.numDrawCalls + ", memBuffers=" + this.memBuffers + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private final void reset() {
        this.encodingTime = new RenderingMetric();
        this.numDrawCalls = new RenderingMetric();
        this.memBuffers = new RenderingMetric();
        resetInterval();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetInterval() {
        this.intervalEncodingTime = new RenderingMetric();
        this.intervalNumDrawCalls = new RenderingMetric();
        this.intervalMemBuffers = new RenderingMetric();
    }

    public final synchronized void addFrame(RenderingStats frameStats) {
        Intrinsics.checkNotNullParameter(frameStats, "frameStats");
        this.encodingTime.addFrame(frameStats.encodingTime);
        this.numDrawCalls.addFrame(frameStats.numDrawCalls);
        this.memBuffers.addFrame(frameStats.memBuffers);
        this.intervalEncodingTime.addFrame(frameStats.encodingTime);
        this.intervalNumDrawCalls.addFrame(frameStats.numDrawCalls);
        this.intervalMemBuffers.addFrame(frameStats.memBuffers);
    }

    public final synchronized void setReportListener(Function1<? super AggregatedRenderingMetrics, Unit> listener) {
        this.reportListener = listener;
    }

    public final synchronized void startReports(long interval) {
        reset();
        long j2 = interval * 1000;
        Timer timer = TimersKt.timer("RenderingMetricReportTimer", false);
        timer.scheduleAtFixedRate(new TimerTask() { // from class: com.amazon.geo.mapsv2.metrics.rendering.RenderingMetricTracker$startReports$$inlined$fixedRateTimer$default$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Function1 function1 = this.this$0.reportListener;
                if (function1 != null) {
                    function1.invoke(new RenderingMetricTracker.AggregatedRenderingMetrics(this.this$0.intervalEncodingTime, this.this$0.intervalNumDrawCalls, this.this$0.intervalMemBuffers));
                }
                this.this$0.resetInterval();
            }
        }, j2, j2);
        this.reportTimer = timer;
    }

    public final synchronized void stopReports() {
        try {
            Function1<? super AggregatedRenderingMetrics, Unit> function1 = this.reportListener;
            if (function1 != null) {
                function1.invoke(new AggregatedRenderingMetrics(this.encodingTime, this.numDrawCalls, this.memBuffers));
            }
            Timer timer = this.reportTimer;
            if (timer != null) {
                timer.cancel();
            }
            this.reportTimer = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
