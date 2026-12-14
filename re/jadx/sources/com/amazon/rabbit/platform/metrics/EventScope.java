package com.amazon.rabbit.platform.metrics;

import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.google.gson.annotations.JsonAdapter;
import kotlin.Metadata;

/* JADX INFO: compiled from: EventScope.kt */
/* JADX INFO: loaded from: classes26.dex */
@JsonAdapter(EventScopeAdapter.class)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\ba\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/EventScope;", "", "getOrCreateEvent", "Lcom/amazon/rabbit/android/metrics/IRabbitEvent;", "context", "Lcom/amazon/rabbit/platform/metrics/MetricContext;", "eventManager", "Lcom/amazon/rabbit/platform/metrics/PlatformEventManager;", "attributeName", "", "identifier", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface EventScope {

    /* JADX INFO: compiled from: EventScope.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ IRabbitEvent getOrCreateEvent$default(EventScope eventScope, MetricContext metricContext, PlatformEventManager platformEventManager, String str, String str2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOrCreateEvent");
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        return eventScope.getOrCreateEvent(metricContext, platformEventManager, str, str2);
    }

    IRabbitEvent getOrCreateEvent(MetricContext context, PlatformEventManager eventManager, String attributeName, String identifier);
}
