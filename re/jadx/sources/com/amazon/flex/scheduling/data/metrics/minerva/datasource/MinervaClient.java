package com.amazon.flex.scheduling.data.metrics.minerva.datasource;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.minerva.client.thirdparty.api.AmazonMinervaV2;
import com.amazon.minerva.client.thirdparty.api.MetricEvent;
import com.amazon.minerva.client.thirdparty.api.callback.MetricRecordCallback;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinervaClient.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u0016\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\tH\u0096@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/scheduling/data/metrics/minerva/datasource/MinervaClient;", "Lcom/amazon/flex/scheduling/data/metrics/minerva/datasource/IMinervaClient;", "client", "Lcom/amazon/minerva/client/thirdparty/api/AmazonMinervaV2;", "<init>", "(Lcom/amazon/minerva/client/thirdparty/api/AmazonMinervaV2;)V", "metricCallback", "Lcom/amazon/minerva/client/thirdparty/api/callback/MetricRecordCallback;", "setCallback", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "record", "event", "Lcom/amazon/minerva/client/thirdparty/api/MetricEvent;", "(Lcom/amazon/minerva/client/thirdparty/api/MetricEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MinervaClient implements IMinervaClient {
    public static final int $stable = 8;
    private final AmazonMinervaV2 client;
    private MetricRecordCallback metricCallback;

    @Inject
    public MinervaClient(AmazonMinervaV2 client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    @Override // com.amazon.flex.scheduling.data.metrics.minerva.datasource.IMinervaClient
    public Object flush(Continuation<? super Unit> continuation) {
        this.client.flush();
        return Unit.INSTANCE;
    }

    @Override // com.amazon.flex.scheduling.data.metrics.minerva.datasource.IMinervaClient
    public Object record(MetricEvent metricEvent, Continuation<? super Unit> continuation) {
        MetricRecordCallback metricRecordCallback = this.metricCallback;
        if (metricRecordCallback != null) {
            AmazonMinervaV2 amazonMinervaV2 = this.client;
            if (metricRecordCallback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("metricCallback");
                metricRecordCallback = null;
            }
            amazonMinervaV2.record(metricEvent, metricRecordCallback);
        } else {
            this.client.record(metricEvent);
        }
        return Unit.INSTANCE;
    }

    @Override // com.amazon.flex.scheduling.data.metrics.minerva.datasource.IMinervaClient
    public void setCallback(MetricRecordCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.metricCallback = callback;
    }
}
