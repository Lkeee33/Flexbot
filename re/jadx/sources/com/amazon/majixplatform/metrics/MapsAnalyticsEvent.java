package com.amazon.majixplatform.metrics;

import com.amazon.mapsmetrics.keys.EventNames;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MapsAnalyticsEvent.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\nJ\u001d\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/majixplatform/metrics/MapsAnalyticsEvent;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "Lcom/amazon/mapsmetrics/keys/EventNames;", "<init>", "(Lcom/amazon/mapsmetrics/keys/EventNames;)V", "getEventName", "()Lcom/amazon/mapsmetrics/keys/EventNames;", "stringMap", "", "", "getStringMap", "()Ljava/util/Map;", "doubleMap", "", "getDoubleMap", "addString", "key", "value", "addDouble", "(Ljava/lang/String;Ljava/lang/Double;)Lcom/amazon/majixplatform/metrics/MapsAnalyticsEvent;", "toFullString", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class MapsAnalyticsEvent {
    private final Map<String, Double> doubleMap;
    private final EventNames eventName;
    private final Map<String, String> stringMap;

    public MapsAnalyticsEvent(EventNames eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        this.stringMap = new ConcurrentHashMap();
        this.doubleMap = new ConcurrentHashMap();
    }

    public final MapsAnalyticsEvent addDouble(String key, Double value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (value != null) {
            this.doubleMap.put(key, Double.valueOf(value.doubleValue()));
        }
        return this;
    }

    public final MapsAnalyticsEvent addString(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (value != null) {
            this.stringMap.put(key, value);
        }
        return this;
    }

    public final Map<String, Double> getDoubleMap() {
        return this.doubleMap;
    }

    public final EventNames getEventName() {
        return this.eventName;
    }

    public final Map<String, String> getStringMap() {
        return this.stringMap;
    }

    public final String toFullString() {
        return this.eventName.name() + " " + this.stringMap + " " + this.doubleMap;
    }
}
