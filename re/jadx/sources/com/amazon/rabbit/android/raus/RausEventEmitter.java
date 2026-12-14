package com.amazon.rabbit.android.raus;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.android.raus.model.RausEvent;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RausEventEmitter.kt */
/* JADX INFO: loaded from: classes10.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tJ\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tJ\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/raus/RausEventEmitter;", "", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "clientInstanceUuid", "", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;Ljava/lang/String;)V", "createTriggerAssetUpdateEvent", "Lcom/amazon/rabbit/android/raus/model/RausEvent;", "createAppRetrievedAssetEvent", "createAppMadeNetworkcallEvent", "createAppDownloadedAssetEvent", "createAppUpdatedAssetEvent", "createAppPreloadedAssetEvent", "createTimedEvent", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "Lcom/amazon/rabbitmobilemetrics/keys/EventNames;", "emitEvent", "", "event", "emitWithSuccess", "emitWithFailure", "RabbitAssetsUpdateService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RausEventEmitter {
    private final String clientInstanceUuid;
    private final IRabbitEventClient eventClient;

    public RausEventEmitter(IRabbitEventClient eventClient, String clientInstanceUuid) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        Intrinsics.checkNotNullParameter(clientInstanceUuid, "clientInstanceUuid");
        this.eventClient = eventClient;
        this.clientInstanceUuid = clientInstanceUuid;
    }

    public final RausEvent createAppDownloadedAssetEvent() {
        return createTimedEvent(EventNames.APP_DOWNLOADED_CONTENT);
    }

    public final RausEvent createAppMadeNetworkcallEvent() {
        return createTimedEvent(EventNames.APP_MADE_NETWORKCALL);
    }

    public final RausEvent createAppPreloadedAssetEvent() {
        return createTimedEvent(EventNames.APP_PRELOADED_ASSET);
    }

    public final RausEvent createAppRetrievedAssetEvent() {
        return createTimedEvent(EventNames.APP_RETRIEVED_ASSET);
    }

    public final RausEvent createAppUpdatedAssetEvent() {
        return createTimedEvent(EventNames.APP_UPDATED_ASSET);
    }

    public final RausEvent createTimedEvent(EventNames eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        RausEvent rausEvent = new RausEvent(eventName);
        rausEvent.startUptimeTimer(EventMetrics.DURATION);
        rausEvent.startRealtimeTimer(EventMetrics.WAIT_DURATION);
        return rausEvent;
    }

    public final RausEvent createTriggerAssetUpdateEvent() {
        return createTimedEvent(EventNames.APP_REQUESTED_ASSET);
    }

    public final void emitEvent(RausEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.incrementMetric(EventMetrics.EVENT_COUNT, 1);
        event.stopTimers();
        IRabbitEvent iRabbitEventCreate = this.eventClient.create(event.getEventType());
        Intrinsics.checkNotNullExpressionValue(iRabbitEventCreate, "create(...)");
        iRabbitEventCreate.addAttributes(event.getAttributes());
        iRabbitEventCreate.addMetrics(event.getMetrics());
        iRabbitEventCreate.addAttribute(EventAttributes.SENTINEL_UUID, this.clientInstanceUuid);
        this.eventClient.record(iRabbitEventCreate);
    }

    public final void emitWithFailure(RausEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.addMetric(EventMetrics.SUCCESS, 0);
        emitEvent(event);
    }

    public final void emitWithSuccess(RausEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        event.addMetric(EventMetrics.SUCCESS, 1);
        emitEvent(event);
    }
}
