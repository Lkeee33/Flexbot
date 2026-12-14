package com.amazon.rabbit.android.eventbus.base;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.SimpleBasePlayer$$ExternalSyntheticLambda39;
import com.facebook.react.animated.NativeAnimatedNodesManager$$ExternalSyntheticLambda0;
import com.squareup.otto.Bus;
import com.squareup.otto.ThreadEnforcer;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetricsEventBus.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\u000f\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/eventbus/base/MetricsEventBus;", "Lcom/squareup/otto/Bus;", "metricsBusThread", "Landroid/os/HandlerThread;", "<init>", "(Landroid/os/HandlerThread;)V", "handler", "Landroid/os/Handler;", "post", "", "event", "", "register", "object", "unregister", "MetricsBusThreadEnforcer", "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetricsEventBus extends Bus {
    private static final String METRICS_BUS_THREAD_NAME = "MetricsBusThread";
    private static volatile MetricsEventBus instance;
    private final Handler handler;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MetricsEventBus.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\u0007H\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001H\u0007J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001H\u0007J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0001H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/eventbus/base/MetricsEventBus$Companion;", "", "<init>", "()V", "METRICS_BUS_THREAD_NAME", "", "instance", "Lcom/amazon/rabbit/android/eventbus/base/MetricsEventBus;", "getInstance", "registerMetricsSubscriber", "", "subscriber", "unregisterMetricsSubscriber", "postEvent", "event", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final MetricsEventBus getInstance() {
            MetricsEventBus metricsEventBus;
            MetricsEventBus metricsEventBus2 = MetricsEventBus.instance;
            if (metricsEventBus2 != null) {
                return metricsEventBus2;
            }
            synchronized (this) {
                metricsEventBus = MetricsEventBus.instance;
                if (metricsEventBus == null) {
                    HandlerThread handlerThread = new HandlerThread(MetricsEventBus.METRICS_BUS_THREAD_NAME);
                    handlerThread.start();
                    MetricsEventBus metricsEventBus3 = new MetricsEventBus(handlerThread, null);
                    MetricsEventBus.instance = metricsEventBus3;
                    metricsEventBus = metricsEventBus3;
                }
            }
            return metricsEventBus;
        }

        @JvmStatic
        public final void postEvent(Object event) {
            Intrinsics.checkNotNullParameter(event, "event");
            getInstance().post(event);
        }

        @JvmStatic
        public final void registerMetricsSubscriber(Object subscriber) {
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            getInstance().register(subscriber);
        }

        @JvmStatic
        public final void unregisterMetricsSubscriber(Object subscriber) {
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            getInstance().unregister(subscriber);
        }
    }

    /* JADX INFO: compiled from: MetricsEventBus.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/amazon/rabbit/android/eventbus/base/MetricsEventBus$MetricsBusThreadEnforcer;", "Lcom/squareup/otto/ThreadEnforcer;", "requiredLooper", "Landroid/os/Looper;", "<init>", "(Landroid/os/Looper;)V", "enforce", "", "bus", "Lcom/squareup/otto/Bus;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class MetricsBusThreadEnforcer implements ThreadEnforcer {
        private final Looper requiredLooper;

        public MetricsBusThreadEnforcer(Looper requiredLooper) {
            Intrinsics.checkNotNullParameter(requiredLooper, "requiredLooper");
            this.requiredLooper = requiredLooper;
        }

        @Override // com.squareup.otto.ThreadEnforcer
        public void enforce(Bus bus) {
            Intrinsics.checkNotNullParameter(bus, "bus");
            if (Intrinsics.areEqual(Looper.myLooper(), this.requiredLooper)) {
                return;
            }
            throw new IllegalStateException(("Event bus " + bus + " accessed from invalid thread " + Looper.myLooper()).toString());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private MetricsEventBus(HandlerThread handlerThread) {
        Looper looper = handlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        super(new MetricsBusThreadEnforcer(looper), METRICS_BUS_THREAD_NAME);
        this.handler = new Handler(handlerThread.getLooper());
    }

    public /* synthetic */ MetricsEventBus(HandlerThread handlerThread, DefaultConstructorMarker defaultConstructorMarker) {
        this(handlerThread);
    }

    @JvmStatic
    public static final MetricsEventBus getInstance() {
        return INSTANCE.getInstance();
    }

    @JvmStatic
    public static final void postEvent(Object obj) {
        INSTANCE.postEvent(obj);
    }

    @JvmStatic
    public static final void registerMetricsSubscriber(Object obj) {
        INSTANCE.registerMetricsSubscriber(obj);
    }

    @JvmStatic
    public static final void unregisterMetricsSubscriber(Object obj) {
        INSTANCE.unregisterMetricsSubscriber(obj);
    }

    @Override // com.squareup.otto.Bus
    public void post(Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.handler.post(new SimpleBasePlayer$$ExternalSyntheticLambda39(2, this, event));
    }

    @Override // com.squareup.otto.Bus
    public void register(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        this.handler.post(new MetricsEventBus$$ExternalSyntheticLambda0(0, this, object));
    }

    @Override // com.squareup.otto.Bus
    public void unregister(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        this.handler.post(new NativeAnimatedNodesManager$$ExternalSyntheticLambda0(1, this, object));
    }
}
