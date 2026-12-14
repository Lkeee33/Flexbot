package com.amazon.rabbit.poi.util;

import com.amazon.accesspointdx.common.constants.MetricsConstants;
import com.amazon.rabbit.android.log.RLog;
import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.android.metrics.IRabbitEventClient;
import com.amazon.rabbitmobilemetrics.keys.EventAttributes;
import com.amazon.rabbitmobilemetrics.keys.EventNames;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiMetricsHelper.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/poi/util/PoiMetricsHelper;", "", "eventClient", "Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;", "<init>", "(Lcom/amazon/rabbit/android/metrics/IRabbitEventClient;)V", "publishErrorEncounterEvent", "", MetricsConstants.DESCRIPTION, "", "exception", "", "RabbitPOI-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PoiMetricsHelper {
    private final IRabbitEventClient eventClient;

    @Inject
    public PoiMetricsHelper(IRabbitEventClient eventClient) {
        Intrinsics.checkNotNullParameter(eventClient, "eventClient");
        this.eventClient = eventClient;
    }

    public static /* synthetic */ void publishErrorEncounterEvent$default(PoiMetricsHelper poiMetricsHelper, String str, Throwable th, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            th = null;
        }
        poiMetricsHelper.publishErrorEncounterEvent(str, th);
    }

    public final void publishErrorEncounterEvent(String description, Throwable exception) {
        Intrinsics.checkNotNullParameter(description, "description");
        if (exception != null) {
            RLog.e("PoiMetricsHelper", description, exception);
        } else {
            RLog.w("PoiMetricsHelper", description, (Throwable) null);
        }
        IRabbitEventClient iRabbitEventClient = this.eventClient;
        RabbitMetric rabbitMetric = new RabbitMetric(EventNames.POI_EXECUTOR_ENCOUNTERED_ERROR);
        rabbitMetric.addAttribute(EventAttributes.DESCRIPTION, description);
        if (exception != null) {
            rabbitMetric.addAttribute(EventAttributes.CAUGHT_EXCEPTION_CLASS, exception.getClass().getName());
            rabbitMetric.addAttribute(EventAttributes.CAUGHT_EXCEPTION_MESSAGE, exception.getMessage());
        }
        iRabbitEventClient.record(rabbitMetric);
    }
}
