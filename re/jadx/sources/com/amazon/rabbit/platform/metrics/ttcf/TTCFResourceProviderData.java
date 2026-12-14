package com.amazon.rabbit.platform.metrics.ttcf;

import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.communication.iris.media.previewmedia.PreviewMediaDialog$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.platform.context.ResourceProviderData;
import com.amazon.rabbit.platform.scope.StateMachineResourceProviderData;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventMetrics;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TTCFResourceProvider.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u0011J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0005J\u001a\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\b\u0010\u0019\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/ttcf/TTCFResourceProviderData;", "Lcom/amazon/rabbit/platform/context/ResourceProviderData;", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "scopeId", "", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;Ljava/lang/String;)V", "eventMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/amazon/rabbit/android/metrics/IRabbitEvent;", "getEventMap$RabbitPlatformIntegration_Android_release$annotations", "()V", "getEventMap$RabbitPlatformIntegration_Android_release", "()Ljava/util/concurrent/ConcurrentHashMap;", "createEvent", "identifier", "createEvent$RabbitPlatformIntegration_Android_release", "getEvent", "getEvent$RabbitPlatformIntegration_Android_release", "start", "", "stopAndSubmit", "providerData", "Lcom/amazon/rabbit/platform/scope/StateMachineResourceProviderData;", "onDestroy", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TTCFResourceProviderData implements ResourceProviderData {
    private final IRabbitEventClient eventClient;
    private final ConcurrentHashMap<String, IRabbitEvent> eventMap;
    private final String scopeId;

    public TTCFResourceProviderData(IRabbitEventClient eventClient, String scopeId) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        Intrinsics.checkNotNullParameter(scopeId, "scopeId");
        this.eventClient = eventClient;
        this.scopeId = scopeId;
        this.eventMap = new ConcurrentHashMap<>();
    }

    @VisibleForTesting
    public static /* synthetic */ void getEventMap$RabbitPlatformIntegration_Android_release$annotations() {
    }

    public static /* synthetic */ void stopAndSubmit$default(TTCFResourceProviderData tTCFResourceProviderData, String str, StateMachineResourceProviderData stateMachineResourceProviderData, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            stateMachineResourceProviderData = null;
        }
        tTCFResourceProviderData.stopAndSubmit(str, stateMachineResourceProviderData);
    }

    @VisibleForTesting
    public final IRabbitEvent createEvent$RabbitPlatformIntegration_Android_release(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        IRabbitEvent iRabbitEventCreate = this.eventClient.create(EventNames.WORKFLOW_LAUNCHED);
        iRabbitEventCreate.addAttribute(EventAttributes.WORKFLOW_TYPE, identifier);
        iRabbitEventCreate.startTimer(EventMetrics.DURATION);
        Intrinsics.checkNotNullExpressionValue(iRabbitEventCreate, "apply(...)");
        return iRabbitEventCreate;
    }

    public final IRabbitEvent getEvent$RabbitPlatformIntegration_Android_release(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return this.eventMap.get(identifier);
    }

    public final ConcurrentHashMap<String, IRabbitEvent> getEventMap$RabbitPlatformIntegration_Android_release() {
        return this.eventMap;
    }

    @Override // com.amazon.rabbit.platform.context.ResourceProviderData
    public void onDestroy() {
    }

    public final void start(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        IRabbitEvent iRabbitEvent = this.eventMap.get(identifier);
        if (iRabbitEvent != null) {
            EventMetrics eventMetrics = EventMetrics.DURATION;
            iRabbitEvent.stopTimer(eventMetrics);
            iRabbitEvent.clearTimer(eventMetrics);
            if (iRabbitEvent.startTimer(eventMetrics) != null) {
                return;
            }
        }
        synchronized (this.eventMap) {
            this.eventMap.put(identifier, createEvent$RabbitPlatformIntegration_Android_release(identifier));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void stopAndSubmit(String identifier, StateMachineResourceProviderData providerData) {
        IRabbitEvent iRabbitEventRemove;
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        IRabbitEvent iRabbitEvent = this.eventMap.get(identifier);
        if (iRabbitEvent != null) {
            iRabbitEvent.stopTimer(EventMetrics.DURATION);
            if (providerData != null) {
                iRabbitEvent.addAttribute(EventAttributes.STATE_MACHINE_NAME, providerData.getName());
                iRabbitEvent.addAttribute(EventAttributes.STATE_MACHINE_VERSION, providerData.getVersion());
            }
            this.eventClient.record(iRabbitEvent);
            synchronized (this.eventMap) {
                iRabbitEventRemove = this.eventMap.remove(identifier);
            }
            if (iRabbitEventRemove != null) {
                return;
            }
        }
        PreviewMediaDialog$$ExternalSyntheticOutline0.m("TTCFResourceProviderData", "getSimpleName(...)", "TTCFResourceProviderData", null, "TTCF Metric Event was null when attempting to send");
        Unit unit = Unit.INSTANCE;
    }
}
