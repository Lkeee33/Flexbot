package com.amazon.flex.scheduling.data.metrics.minerva.datasource;

import com.amazon.minerva.client.thirdparty.api.MetricEvent;
import com.amazon.minerva.client.thirdparty.api.callback.MetricRecordCallback;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MinervaClient.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH¦@¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/data/metrics/minerva/datasource/IMinervaClient;", "", "setCallback", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "Lcom/amazon/minerva/client/thirdparty/api/callback/MetricRecordCallback;", "record", "event", "Lcom/amazon/minerva/client/thirdparty/api/MetricEvent;", "(Lcom/amazon/minerva/client/thirdparty/api/MetricEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMinervaClient {
    Object flush(Continuation<? super Unit> continuation);

    Object record(MetricEvent metricEvent, Continuation<? super Unit> continuation);

    void setCallback(MetricRecordCallback callback);
}
