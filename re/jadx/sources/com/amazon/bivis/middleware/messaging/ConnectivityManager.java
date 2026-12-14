package com.amazon.bivis.middleware.messaging;

import com.amazon.bivis.middleware.metric.MiddlewareMetric;
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: ConnectivityManager.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\t¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/bivis/middleware/messaging/ConnectivityManager;", "", "messageBroker", "Lcom/amazon/bivis/middleware/messaging/MessageBroker;", "getMessageBroker", "()Lcom/amazon/bivis/middleware/messaging/MessageBroker;", "isConnected", "Lkotlinx/coroutines/flow/Flow;", "", "()Lkotlinx/coroutines/flow/Flow;", "metrics", "Lcom/amazon/bivis/middleware/metric/MiddlewareMetric;", "getMetrics", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ConnectivityManager {
    MessageBroker getMessageBroker();

    Flow<MiddlewareMetric> getMetrics();

    Flow<Boolean> isConnected();
}
