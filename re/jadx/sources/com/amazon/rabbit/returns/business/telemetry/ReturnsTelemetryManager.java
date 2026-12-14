package com.amazon.rabbit.returns.business.telemetry;

import com.amazon.rabbit.platform.MessageBusConstant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;

/* JADX INFO: compiled from: ReturnsTelemetryManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H&J&\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/telemetry/ReturnsTelemetryManager;", "", "start", "", "span", "Lcom/amazon/rabbit/returns/business/telemetry/ReturnsTelemetrySpan;", MessageBusConstant.ATTRIBUTES, "", "", "end", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ReturnsTelemetryManager {

    /* JADX INFO: compiled from: ReturnsTelemetryManager.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void end$default(ReturnsTelemetryManager returnsTelemetryManager, ReturnsTelemetrySpan returnsTelemetrySpan, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: end");
        }
        if ((i2 & 2) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        returnsTelemetryManager.end(returnsTelemetrySpan, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void start$default(ReturnsTelemetryManager returnsTelemetryManager, ReturnsTelemetrySpan returnsTelemetrySpan, Map map, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        }
        if ((i2 & 2) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        returnsTelemetryManager.start(returnsTelemetrySpan, map);
    }

    void end(ReturnsTelemetrySpan span, Map<String, ? extends Object> attributes);

    void start(ReturnsTelemetrySpan span, Map<String, ? extends Object> attributes);
}
