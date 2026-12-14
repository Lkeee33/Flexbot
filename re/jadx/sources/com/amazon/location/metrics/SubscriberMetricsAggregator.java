package com.amazon.location.metrics;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.geo.mapsv2.internal.mapbox.IMetricRecorder;
import com.amazon.majixplatform.log.MLog;
import com.amazon.mapsmetrics.keys.EventNames;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.Date;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubscriberMetricsAggregator.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 !2\u00020\u0001:\u0003\u001f !B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0002J(\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/amazon/location/metrics/SubscriberMetricsAggregator;", "", "metricRecorder", "Lcom/amazon/geo/mapsv2/internal/mapbox/IMetricRecorder;", "aggregationWindowMs", "", "<init>", "(Lcom/amazon/geo/mapsv2/internal/mapbox/IMetricRecorder;J)V", "metricsData", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/amazon/location/metrics/SubscriberMetricsAggregator$MetricKey;", "Lcom/amazon/location/metrics/SubscriberMetricsAggregator$MetricData;", "lastAggregationTime", "Ljava/util/concurrent/atomic/AtomicLong;", "aggregationLock", "Ljava/util/concurrent/locks/ReentrantLock;", "recordSubscriptionMetric", "", "listenerClassName", "", "providerClassName", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "Lcom/amazon/mapsmetrics/keys/EventNames;", "aggregateAndEmitMetrics", "emitAggregatedMetric", "key", "itemCount", "", "timeBegan", "Ljava/util/Date;", "timeEnded", "MetricKey", "MetricData", "Companion", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubscriberMetricsAggregator {
    private static final long DEFAULT_AGGREGATION_WINDOW_MS = 300000;
    private static final String LOG_TAG = "SubscriberMetricsAggregator";
    private final ReentrantLock aggregationLock;
    private final long aggregationWindowMs;
    private final AtomicLong lastAggregationTime;
    private final IMetricRecorder metricRecorder;
    private final ConcurrentHashMap<MetricKey, MetricData> metricsData;

    /* JADX INFO: compiled from: SubscriberMetricsAggregator.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u000fJ\t\u0010\u0010\u001a\u00020\u0003HÂ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\rHÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/amazon/location/metrics/SubscriberMetricsAggregator$MetricData;", "", "count", "Ljava/util/concurrent/atomic/AtomicInteger;", Extras.INSTANT_OFFER_START_TIME, "Ljava/util/Date;", "<init>", "(Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/Date;)V", "getStartTime", "()Ljava/util/Date;", "setStartTime", "(Ljava/util/Date;)V", "addValue", "", "getCountAndReset", "Lkotlin/Pair;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class MetricData {
        private final AtomicInteger count;
        private Date startTime;

        /* JADX WARN: Multi-variable type inference failed */
        public MetricData() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public MetricData(AtomicInteger count, Date startTime) {
            Intrinsics.checkNotNullParameter(count, "count");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            this.count = count;
            this.startTime = startTime;
        }

        public /* synthetic */ MetricData(AtomicInteger atomicInteger, Date date, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? new AtomicInteger(0) : atomicInteger, (i2 & 2) != 0 ? new Date() : date);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        private final AtomicInteger getCount() {
            return this.count;
        }

        public static /* synthetic */ MetricData copy$default(MetricData metricData, AtomicInteger atomicInteger, Date date, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                atomicInteger = metricData.count;
            }
            if ((i2 & 2) != 0) {
                date = metricData.startTime;
            }
            return metricData.copy(atomicInteger, date);
        }

        public final int addValue() {
            return this.count.incrementAndGet();
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Date getStartTime() {
            return this.startTime;
        }

        public final MetricData copy(AtomicInteger count, Date startTime) {
            Intrinsics.checkNotNullParameter(count, "count");
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            return new MetricData(count, startTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MetricData)) {
                return false;
            }
            MetricData metricData = (MetricData) other;
            return Intrinsics.areEqual(this.count, metricData.count) && Intrinsics.areEqual(this.startTime, metricData.startTime);
        }

        public final Pair<Integer, Date> getCountAndReset() {
            int andSet = this.count.getAndSet(0);
            Date date = this.startTime;
            this.startTime = new Date();
            return new Pair<>(Integer.valueOf(andSet), date);
        }

        public final Date getStartTime() {
            return this.startTime;
        }

        public int hashCode() {
            return this.startTime.hashCode() + (this.count.hashCode() * 31);
        }

        public final void setStartTime(Date date) {
            Intrinsics.checkNotNullParameter(date, "<set-?>");
            this.startTime = date;
        }

        public String toString() {
            return "MetricData(count=" + this.count + ", startTime=" + this.startTime + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: SubscriberMetricsAggregator.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/location/metrics/SubscriberMetricsAggregator$MetricKey;", "", "listenerClassName", "", "providerClassName", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "Lcom/amazon/mapsmetrics/keys/EventNames;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/mapsmetrics/keys/EventNames;)V", "getListenerClassName", "()Ljava/lang/String;", "getProviderClassName", "getEventName", "()Lcom/amazon/mapsmetrics/keys/EventNames;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "LocationAndroidSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class MetricKey {
        private final EventNames eventName;
        private final String listenerClassName;
        private final String providerClassName;

        public MetricKey(String listenerClassName, String providerClassName, EventNames eventName) {
            Intrinsics.checkNotNullParameter(listenerClassName, "listenerClassName");
            Intrinsics.checkNotNullParameter(providerClassName, "providerClassName");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            this.listenerClassName = listenerClassName;
            this.providerClassName = providerClassName;
            this.eventName = eventName;
        }

        public static /* synthetic */ MetricKey copy$default(MetricKey metricKey, String str, String str2, EventNames eventNames, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = metricKey.listenerClassName;
            }
            if ((i2 & 2) != 0) {
                str2 = metricKey.providerClassName;
            }
            if ((i2 & 4) != 0) {
                eventNames = metricKey.eventName;
            }
            return metricKey.copy(str, str2, eventNames);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getListenerClassName() {
            return this.listenerClassName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getProviderClassName() {
            return this.providerClassName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final EventNames getEventName() {
            return this.eventName;
        }

        public final MetricKey copy(String listenerClassName, String providerClassName, EventNames eventName) {
            Intrinsics.checkNotNullParameter(listenerClassName, "listenerClassName");
            Intrinsics.checkNotNullParameter(providerClassName, "providerClassName");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            return new MetricKey(listenerClassName, providerClassName, eventName);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MetricKey)) {
                return false;
            }
            MetricKey metricKey = (MetricKey) other;
            return Intrinsics.areEqual(this.listenerClassName, metricKey.listenerClassName) && Intrinsics.areEqual(this.providerClassName, metricKey.providerClassName) && this.eventName == metricKey.eventName;
        }

        public final EventNames getEventName() {
            return this.eventName;
        }

        public final String getListenerClassName() {
            return this.listenerClassName;
        }

        public final String getProviderClassName() {
            return this.providerClassName;
        }

        public int hashCode() {
            return this.eventName.hashCode() + c$$ExternalSyntheticOutline0.m(this.listenerClassName.hashCode() * 31, 31, this.providerClassName);
        }

        public String toString() {
            String str = this.listenerClassName;
            String str2 = this.providerClassName;
            EventNames eventNames = this.eventName;
            StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("MetricKey(listenerClassName=", str, ", providerClassName=", str2, ", eventName=");
            sbM.append(eventNames);
            sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
            return sbM.toString();
        }
    }

    public SubscriberMetricsAggregator(IMetricRecorder iMetricRecorder, long j2) {
        this.metricRecorder = iMetricRecorder;
        this.aggregationWindowMs = j2;
        this.metricsData = new ConcurrentHashMap<>();
        this.lastAggregationTime = new AtomicLong(System.currentTimeMillis());
        this.aggregationLock = new ReentrantLock();
    }

    public /* synthetic */ SubscriberMetricsAggregator(IMetricRecorder iMetricRecorder, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iMetricRecorder, (i2 & 2) != 0 ? 300000L : j2);
    }

    private final void aggregateAndEmitMetrics() {
        if (this.metricsData.isEmpty()) {
            MLog mLog = MLog.INSTANCE;
            return;
        }
        MLog mLog2 = MLog.INSTANCE;
        this.metricsData.size();
        Date date = new Date();
        for (Map.Entry<MetricKey, MetricData> entry : this.metricsData.entrySet()) {
            MetricKey key = entry.getKey();
            Pair<Integer, Date> countAndReset = entry.getValue().getCountAndReset();
            int iIntValue = countAndReset.first.intValue();
            Date date2 = countAndReset.second;
            if (iIntValue > 0) {
                emitAggregatedMetric(key, iIntValue, date2, date);
            }
        }
    }

    private final void emitAggregatedMetric(MetricKey key, int itemCount, Date timeBegan, Date timeEnded) {
        IMetricRecorder iMetricRecorder = this.metricRecorder;
        if (iMetricRecorder == null) {
            MLog.w$default(MLog.INSTANCE, LOG_TAG, "MetricRecorder is null, cannot emit metrics", null, null, 12, null);
            return;
        }
        iMetricRecorder.recordAggregatedEventListener(key.getEventName(), key.getProviderClassName(), key.getListenerClassName(), itemCount, timeBegan, timeEnded);
        MLog mLog = MLog.INSTANCE;
        EventNames eventName = key.getEventName();
        key.getListenerClassName();
        key.getProviderClassName();
        timeEnded.getTime();
        timeBegan.getTime();
        Objects.toString(eventName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final MetricData recordSubscriptionMetric$lambda$0(MetricKey it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new MetricData(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MetricData recordSubscriptionMetric$lambda$1(Function1 function1, Object obj) {
        return (MetricData) function1.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.concurrent.locks.ReentrantLock] */
    public final void recordSubscriptionMetric(String listenerClassName, String providerClassName, EventNames eventName) {
        Intrinsics.checkNotNullParameter(listenerClassName, "listenerClassName");
        Intrinsics.checkNotNullParameter(providerClassName, "providerClassName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ConcurrentHashMap<MetricKey, MetricData> concurrentHashMap = this.metricsData;
        MetricKey metricKey = new MetricKey(listenerClassName, providerClassName, eventName);
        final SubscriberMetricsAggregator$$ExternalSyntheticLambda0 subscriberMetricsAggregator$$ExternalSyntheticLambda0 = new SubscriberMetricsAggregator$$ExternalSyntheticLambda0();
        concurrentHashMap.computeIfAbsent(metricKey, new Function() { // from class: com.amazon.location.metrics.SubscriberMetricsAggregator$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return SubscriberMetricsAggregator.recordSubscriptionMetric$lambda$1(subscriberMetricsAggregator$$ExternalSyntheticLambda0, obj);
            }
        }).addValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastAggregationTime.get() >= this.aggregationWindowMs) {
            try {
                if (this.aggregationLock.tryLock()) {
                    try {
                        aggregateAndEmitMetrics();
                        this.lastAggregationTime.set(jCurrentTimeMillis);
                    } catch (Exception e2) {
                        MLog.e$default(MLog.INSTANCE, LOG_TAG, "Exception when aggregating and emitting metric", e2, null, 8, null);
                    }
                }
            } finally {
                this.aggregationLock.unlock();
            }
        }
    }
}
