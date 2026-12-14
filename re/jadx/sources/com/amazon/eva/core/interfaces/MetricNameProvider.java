package com.amazon.eva.core.interfaces;

import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: MetricNameProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/eva/core/interfaces/MetricNameProvider;", "", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", "shouldReport", "", "eva-core-interfaces-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface MetricNameProvider {

    /* JADX INFO: compiled from: MetricNameProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean shouldReport(MetricNameProvider metricNameProvider) {
            return MetricNameProvider.super.shouldReport();
        }
    }

    String eventName();

    default boolean shouldReport() {
        return true;
    }
}
