package androidx.camera.core.impl.utils.futures;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.amazon.flex.scheduling.data.metrics.minerva.MinervaMetricRepositoryImpl;
import com.amazon.minerva.client.thirdparty.api.MetricEvent;
import com.amazon.minerva.client.thirdparty.api.callback.MetricRecordCallback;
import com.amazon.minerva.client.thirdparty.api.callback.MetricRecordStatus;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Futures$$ExternalSyntheticLambda3 implements CallbackToFutureAdapter.Resolver, MetricRecordCallback {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Futures$$ExternalSyntheticLambda3(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        return Futures.lambda$nonCancellationPropagating$0((ListenableFuture) this.f$0, completer);
    }

    @Override // com.amazon.minerva.client.thirdparty.api.callback.MetricRecordCallback
    public void onError(MetricRecordStatus metricRecordStatus, MetricEvent metricEvent) {
        MinervaMetricRepositoryImpl._init_$lambda$0((MinervaMetricRepositoryImpl) this.f$0, metricRecordStatus, metricEvent);
    }
}
