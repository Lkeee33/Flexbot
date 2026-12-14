package com.amazon.rabbit.android.payments.sdk.delegator;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.MobileAnalyticsHelper;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.AnalyticsEvent;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RabbitMetricsDelegatorImpl.kt */
/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0019\u0010\n\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fH\u0097\u0001J\u0019\u0010\u000e\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fH\u0097\u0001J\u0019\u0010\u000f\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\u00100\u0010H\u0097\u0001J\u0019\u0010\u0011\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\u00100\u0010H\u0097\u0001J!\u0010\u0012\u001a\n \r*\u0004\u0018\u00010\u00130\u00132\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\u00140\u0014H\u0096\u0001J!\u0010\u0015\u001a\n \r*\u0004\u0018\u00010\f0\f2\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\u00100\u0010H\u0097\u0001J!\u0010\u0016\u001a\n \r*\u0004\u0018\u00010\f0\f2\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\u00100\u0010H\u0097\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\u00100\u0010H\u0097\u0001J\u0019\u0010\u0006\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\u00130\u0013H\u0096\u0001J\u0019\u0010\u0019\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fH\u0097\u0001J\u0019\u0010\u001a\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\u00100\u0010H\u0097\u0001J!\u0010\u001b\u001a\n \r*\u0004\u0018\u00010\f0\f2\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\u00100\u0010H\u0097\u0001J1\u0010\u001b\u001a\n \r*\u0004\u0018\u00010\f0\f2\u000e\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\u00100\u00102\u000e\u0010\u001c\u001a\n \r*\u0004\u0018\u00010\u00100\u0010H\u0097\u0001J\t\u0010\u001d\u001a\u00020\u0007H\u0096\u0001R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/payments/sdk/delegator/RabbitMetricsDelegatorImpl;", "Lcom/amazon/rabbit/android/payments/sdk/delegator/RabbitMetricsDelegator;", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;", "delegate", "<init>", "(Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/MobileAnalyticsHelper;)V", "record", "", "rabbitMetric", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "addFailureMetric", "p0", "Lcom/amazon/rabbit/android/metrics/AnalyticsEvent;", "kotlin.jvm.PlatformType", "addSuccessMetric", "clearTimer", "", "continueOrStartTimer", "create", "Lcom/amazon/rabbit/android/metrics/IRabbitEvent;", "Lcom/amazon/rabbitmobilemetrics/keys/EventNames;", "createEvent", "createEventWithDefaultAttributesAndMetrics", "isTimerRunning", "", "recordEvent", "startTimer", "stopTimerAndCreateEvent", "p1", "submitEvents", "RabbitPaymentsSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RabbitMetricsDelegatorImpl implements RabbitMetricsDelegator, MobileAnalyticsHelper {
    private final MobileAnalyticsHelper delegate;

    @Inject
    public RabbitMetricsDelegatorImpl(MobileAnalyticsHelper delegate) {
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

    @Override // com.amazon.rabbit.android.payments.sdk.delegator.RabbitMetricsDelegator
    public void record(RabbitMetric rabbitMetric) {
    }

    @Override // com.amazon.rabbit.android.metrics.IRabbitEventClient
    public void record(IRabbitEvent p0) {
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
