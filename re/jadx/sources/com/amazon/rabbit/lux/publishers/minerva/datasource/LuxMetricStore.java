package com.amazon.rabbit.lux.publishers.minerva.datasource;

import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LuxMetricStore.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J$\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bH&J\u0014\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/lux/publishers/minerva/datasource/LuxMetricStore;", "EVENT", "", "put", "", HistoryManagerImpl.INPUT_KEY, "Lcom/amazon/rabbit/lux/publishers/minerva/datasource/MetricInput;", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/rabbit/lux/publishers/minerva/datasource/EventDroppedCallback;", "receiveAvailableBatchedEvents", "", "RabbitAndroidLuxCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LuxMetricStore<EVENT> {
    void put(MetricInput<EVENT> input, EventDroppedCallback<EVENT> callback);

    List<MetricInput<EVENT>> receiveAvailableBatchedEvents();
}
