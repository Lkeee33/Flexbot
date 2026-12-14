package com.amazon.nebulasdk.metrics;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.platform.MessageBusConstant;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: NebulaEvent.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/amazon/nebulasdk/metrics/NebulaEvent;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", "<init>", "(Ljava/lang/String;)V", "getEventName", "()Ljava/lang/String;", MessageBusConstant.ATTRIBUTES, "", "metrics", "", "metricTimers", "", "startTimer", "", "metricName", "stopAndRecordTimer", "", "addSuccessMetric", "addFailureMetric", "Companion", "NebulaSDKApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NebulaEvent {
    public static final double FAILURE = 0.0d;
    public static final double SUCCESS = 1.0d;
    public final Map<String, String> attributes;
    private final String eventName;
    private final Map<String, Long> metricTimers;
    public final Map<String, Double> metrics;

    public NebulaEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.attributes = new HashMap();
        this.metrics = new HashMap();
        this.metricTimers = new HashMap();
    }

    public final void addFailureMetric() {
        Map<String, Double> map = this.metrics;
        String string = EventMetrics.SUCCESS.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        map.put(string, Double.valueOf(0.0d));
    }

    public final void addSuccessMetric() {
        Map<String, Double> map = this.metrics;
        String string = EventMetrics.SUCCESS.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        map.put(string, Double.valueOf(1.0d));
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final void startTimer(String metricName) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        if (this.metricTimers.containsKey(metricName)) {
            return;
        }
        this.metricTimers.put(metricName, Long.valueOf(DateTime.now().getMillis()));
    }

    public final boolean stopAndRecordTimer(String metricName) {
        Intrinsics.checkNotNullParameter(metricName, "metricName");
        if (!this.metricTimers.containsKey(metricName)) {
            return false;
        }
        Long l2 = this.metricTimers.get(metricName);
        DateTime dateTimeNow = DateTime.now();
        Intrinsics.checkNotNull(l2);
        this.metrics.put(metricName, Double.valueOf(dateTimeNow.minus(l2.longValue()).getMillis()));
        this.metricTimers.remove(metricName);
        return true;
    }
}
