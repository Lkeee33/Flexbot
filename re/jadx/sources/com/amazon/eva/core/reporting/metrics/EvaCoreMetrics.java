package com.amazon.eva.core.reporting.metrics;

import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvaCoreMetrics.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0007¨\u0006\f"}, d2 = {"Lcom/amazon/eva/core/reporting/metrics/EvaCoreMetrics;", "", "<init>", "()V", "sendEVAEvent", "Lcom/amazon/eva/core/reporting/metrics/EvaCoreEvent;", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "", "anonymizedVin", "createInputEvent", "eventCount", "", "eva-core-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EvaCoreMetrics {
    public static final EvaCoreMetrics INSTANCE = new EvaCoreMetrics();

    private EvaCoreMetrics() {
    }

    public final EvaCoreEvent createInputEvent(String eventType, long eventCount, String anonymizedVin) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(anonymizedVin, "anonymizedVin");
        return new EvaCoreEvent(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("EVAReceived-", eventType), eventCount, anonymizedVin);
    }

    public final EvaCoreEvent sendEVAEvent(String eventType, String anonymizedVin) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(anonymizedVin, "anonymizedVin");
        return new EvaCoreEvent(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("EVASendEvent-", eventType), 1L, anonymizedVin);
    }
}
