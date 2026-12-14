package com.amazon.rabbit.platform.metrics;

import androidx.annotation.VisibleForTesting;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.metrics.IRabbitEvent;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbit.platform.logging.LogExtensionsKt;
import com.amazon.rabbit.platform.logging.Logger;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformEventManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010#\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\bH\u0016J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0016J\u0018\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\bH\u0016J\u001e\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\"H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000Rt\u0010\u0006\u001aZ\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b \t*\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n0\n \t*,\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b \t*\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n0\n\u0018\u00010\u000b0\u00078\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\\\u0010\u0010\u001aB\u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00110\u0011 \t* \u0012\f\u0012\n \t*\u0004\u0018\u00010\b0\b\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00110\u0011\u0018\u00010\u000b0\u00078\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/platform/metrics/PlatformEventManagerInternal;", "Lcom/amazon/rabbit/platform/metrics/PlatformEventManager;", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "stateMetricsEnabledInProd", "", "", "kotlin.jvm.PlatformType", "", "", "getStateMetricsEnabledInProd$RabbitPlatformIntegration_Android_release$annotations", "()V", "getStateMetricsEnabledInProd$RabbitPlatformIntegration_Android_release", "()Ljava/util/Map;", "metricMap", "Lcom/amazon/rabbit/android/metrics/IRabbitEvent;", "getMetricMap$RabbitPlatformIntegration_Android_release$annotations", "getMetricMap$RabbitPlatformIntegration_Android_release", "getOrCreateEvent", "identifier", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "Lcom/amazon/rabbitmobilemetrics/keys/EventNames;", "submitEvent", "", "launchId", "state", "submit", "doSubmit", "", "removeEvent", "enableProdMetricsFor", "states", "", "RabbitPlatformIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PlatformEventManagerInternal implements PlatformEventManager {
    private final IRabbitEventClient eventClient;
    private final Map<String, IRabbitEvent> metricMap;
    private final Map<String, Set<String>> stateMetricsEnabledInProd;

    public PlatformEventManagerInternal(IRabbitEventClient eventClient) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        this.eventClient = eventClient;
        this.stateMetricsEnabledInProd = Collections.synchronizedMap(new LinkedHashMap());
        this.metricMap = Collections.synchronizedMap(new LinkedHashMap());
    }

    @VisibleForTesting
    public static /* synthetic */ void getMetricMap$RabbitPlatformIntegration_Android_release$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getStateMetricsEnabledInProd$RabbitPlatformIntegration_Android_release$annotations() {
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:4:0x0005, B:7:0x0012, B:10:0x0034, B:12:0x003e), top: B:17:0x0005 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:12:0x003e, please report this as an issue */
    private final synchronized void submit(String identifier, boolean doSubmit) {
        try {
            IRabbitEvent iRabbitEvent = this.metricMap.get(identifier);
            if (iRabbitEvent == null) {
                Logger platformLogger = LogExtensionsKt.getPlatformLogger();
                Intrinsics.checkNotNullExpressionValue("PlatformEventManagerInternal", "getSimpleName(...)");
                platformLogger.e("PlatformEventManagerInternal", "Unable to submit metric with identifier: " + identifier, null);
                Unit unit = Unit.INSTANCE;
            } else {
                if (doSubmit) {
                    Logger platformLogger2 = LogExtensionsKt.getPlatformLogger();
                    Intrinsics.checkNotNullExpressionValue("PlatformEventManagerInternal", "getSimpleName(...)");
                    platformLogger2.d("PlatformEventManagerInternal", "Recording metric for identifier: " + identifier, null);
                    this.eventClient.record(iRabbitEvent);
                }
                if (this.metricMap.remove(identifier) == null) {
                    Logger platformLogger3 = LogExtensionsKt.getPlatformLogger();
                    Intrinsics.checkNotNullExpressionValue("PlatformEventManagerInternal", "getSimpleName(...)");
                    platformLogger3.e("PlatformEventManagerInternal", "Unable to submit metric with identifier: " + identifier, null);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.amazon.rabbit.platform.metrics.PlatformEventManager
    public synchronized void enableProdMetricsFor(String launchId, Set<String> states) {
        try {
            Intrinsics.checkNotNullParameter(launchId, "launchId");
            Intrinsics.checkNotNullParameter(states, "states");
            if (this.stateMetricsEnabledInProd.get(launchId) == null) {
                Map<String, Set<String>> stateMetricsEnabledInProd = this.stateMetricsEnabledInProd;
                Intrinsics.checkNotNullExpressionValue(stateMetricsEnabledInProd, "stateMetricsEnabledInProd");
                stateMetricsEnabledInProd.put(launchId, new LinkedHashSet());
            }
            Set<String> set = this.stateMetricsEnabledInProd.get(launchId);
            if (set != null) {
                set.addAll(states);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Map<String, IRabbitEvent> getMetricMap$RabbitPlatformIntegration_Android_release() {
        return this.metricMap;
    }

    @Override // com.amazon.rabbit.platform.metrics.PlatformEventManager
    public synchronized IRabbitEvent getOrCreateEvent(String identifier, EventNames eventName) {
        IRabbitEvent iRabbitEvent;
        IRabbitEvent iRabbitEventCreate;
        try {
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            iRabbitEvent = this.metricMap.get(identifier);
            if (iRabbitEvent == null) {
                iRabbitEvent = null;
                if (eventName != null) {
                    iRabbitEventCreate = this.eventClient.create(eventName);
                    Map<String, IRabbitEvent> metricMap = this.metricMap;
                    Intrinsics.checkNotNullExpressionValue(metricMap, "metricMap");
                    metricMap.put(identifier, iRabbitEventCreate);
                } else {
                    iRabbitEventCreate = null;
                }
                if (iRabbitEventCreate == null) {
                    Logger platformLogger = LogExtensionsKt.getPlatformLogger();
                    Intrinsics.checkNotNullExpressionValue("PlatformEventManagerInternal", "getSimpleName(...)");
                    platformLogger.e("PlatformEventManagerInternal", "Unable to getOrCreate metric with identifier: " + identifier, null);
                } else {
                    iRabbitEvent = iRabbitEventCreate;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return iRabbitEvent;
    }

    public final Map<String, Set<String>> getStateMetricsEnabledInProd$RabbitPlatformIntegration_Android_release() {
        return this.stateMetricsEnabledInProd;
    }

    @Override // com.amazon.rabbit.platform.metrics.PlatformEventManager
    public synchronized void removeEvent(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.metricMap.remove(identifier);
    }

    @Override // com.amazon.rabbit.platform.metrics.PlatformEventManager
    public synchronized void submitEvent(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        submit(identifier, true);
    }

    @Override // com.amazon.rabbit.platform.metrics.PlatformEventManager
    public synchronized void submitEvent(String identifier, String launchId, String state) {
        try {
            Intrinsics.checkNotNullParameter(identifier, "identifier");
            Intrinsics.checkNotNullParameter(launchId, "launchId");
            Intrinsics.checkNotNullParameter(state, "state");
            Set<String> set = this.stateMetricsEnabledInProd.get(launchId);
            boolean z2 = false;
            if (set != null && set.contains(state)) {
                z2 = true;
            }
            submit(identifier, z2);
        } catch (Throwable th) {
            throw th;
        }
    }
}
