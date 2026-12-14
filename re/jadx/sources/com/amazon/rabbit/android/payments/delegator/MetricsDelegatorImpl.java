package com.amazon.rabbit.android.payments.delegator;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.metrics.AnalyticsEvent;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetricsDelegatorImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tH\u0097\u0001J\u0019\u0010\u000b\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tH\u0097\u0001J\u0019\u0010\f\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\r0\rH\u0097\u0001J\u0019\u0010\u000e\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\r0\rH\u0097\u0001J!\u0010\u000f\u001a\n \n*\u0004\u0018\u00010\u00100\u00102\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\u00110\u0011H\u0096\u0001J!\u0010\u0012\u001a\n \n*\u0004\u0018\u00010\t0\t2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\r0\rH\u0097\u0001J!\u0010\u0013\u001a\n \n*\u0004\u0018\u00010\t0\t2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\r0\rH\u0097\u0001J\u0019\u0010\u0014\u001a\u00020\u00152\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\r0\rH\u0097\u0001J\u0019\u0010\u0016\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\u00100\u0010H\u0096\u0001J\u0019\u0010\u0017\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tH\u0097\u0001J\u0019\u0010\u0018\u001a\u00020\u00072\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\r0\rH\u0097\u0001J!\u0010\u0019\u001a\n \n*\u0004\u0018\u00010\t0\t2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\r0\rH\u0097\u0001J1\u0010\u0019\u001a\n \n*\u0004\u0018\u00010\t0\t2\u000e\u0010\b\u001a\n \n*\u0004\u0018\u00010\r0\r2\u000e\u0010\u001a\u001a\n \n*\u0004\u0018\u00010\r0\rH\u0097\u0001J\t\u0010\u001b\u001a\u00020\u0007H\u0096\u0001R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/amazon/rabbit/android/payments/delegator/MetricsDelegatorImpl;", "Lcom/amazon/rabbit/android/payments/delegator/MetricsDelegator;", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "delegate", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "addFailureMetric", "", "p0", "Lcom/amazon/rabbit/android/metrics/AnalyticsEvent;", "kotlin.jvm.PlatformType", "addSuccessMetric", "clearTimer", "", "continueOrStartTimer", "create", "Lcom/amazon/rabbit/android/metrics/IRabbitEvent;", "Lcom/amazon/rabbitmobilemetrics/keys/EventNames;", "createEvent", "createEventWithDefaultAttributesAndMetrics", "isTimerRunning", "", "record", "recordEvent", "startTimer", "stopTimerAndCreateEvent", "p1", "submitEvents", "PaymentSDKModule_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MetricsDelegatorImpl implements MetricsDelegator, MobileAnalyticsHelper {
    private final MobileAnalyticsHelper delegate;

    @Inject
    public MetricsDelegatorImpl(MobileAnalyticsHelper delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper
    @Deprecated
    public void addFailureMetric(AnalyticsEvent p0) {
        this.delegate.addFailureMetric(p0);
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper
    @Deprecated
    public void addSuccessMetric(AnalyticsEvent p0) {
        this.delegate.addSuccessMetric(p0);
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper
    @Deprecated
    public void clearTimer(String p0) {
        this.delegate.clearTimer(p0);
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper
    @Deprecated
    public void continueOrStartTimer(String p0) {
        this.delegate.continueOrStartTimer(p0);
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEventClient
    public IRabbitEvent create(EventNames p0) {
        return this.delegate.create(p0);
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper
    @Deprecated
    public AnalyticsEvent createEvent(String p0) {
        return this.delegate.createEvent(p0);
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper
    @Deprecated
    public AnalyticsEvent createEventWithDefaultAttributesAndMetrics(String p0) {
        return this.delegate.createEventWithDefaultAttributesAndMetrics(p0);
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper
    @Deprecated
    public boolean isTimerRunning(String p0) {
        return this.delegate.isTimerRunning(p0);
    }

    @Override // com.amazon.rabbit.android.payments.delegator.MetricsDelegator, com.amazon.rabbit.android.metrics.IRabbitEventClient
    public void record(IRabbitEvent p0) {
        Intrinsics.checkNotNullParameter(p0, "rabbitEvent");
        this.delegate.record(p0);
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper
    @Deprecated
    public void recordEvent(AnalyticsEvent p0) {
        this.delegate.recordEvent(p0);
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper
    @Deprecated
    public void startTimer(String p0) {
        this.delegate.startTimer(p0);
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper
    @Deprecated
    public AnalyticsEvent stopTimerAndCreateEvent(String p0) {
        return this.delegate.stopTimerAndCreateEvent(p0);
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper
    @Deprecated
    public AnalyticsEvent stopTimerAndCreateEvent(String p0, String p1) {
        return this.delegate.stopTimerAndCreateEvent(p0, p1);
    }

    @Override // com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper, com.amazon.rabbit.android.metrics.IRabbitEventClient
    public void submitEvents() {
        this.delegate.submitEvents();
    }
}
