package com.amazon.rabbit.platform.metrics;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlatformEventManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H&J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/PlatformEventManager;", "", "getOrCreateEvent", "Lcom/amazon/rabbit/android/metrics/IRabbitEvent;", "identifier", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "Lcom/amazon/rabbitmobilemetrics/keys/EventNames;", "submitEvent", "", "launchId", "state", "removeEvent", "enableProdMetricsFor", "states", "", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PlatformEventManager {

    /* JADX INFO: compiled from: PlatformEventManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ IRabbitEvent getOrCreateEvent$default(PlatformEventManager platformEventManager, String str, EventNames eventNames, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOrCreateEvent");
        }
        if ((i2 & 2) != 0) {
            eventNames = null;
        }
        return platformEventManager.getOrCreateEvent(str, eventNames);
    }

    void enableProdMetricsFor(String launchId, Set<String> states);

    IRabbitEvent getOrCreateEvent(String identifier, EventNames eventName);

    void removeEvent(String identifier);

    void submitEvent(String identifier);

    void submitEvent(String identifier, String launchId, String state);
}
