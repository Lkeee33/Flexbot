package com.amazon.rabbit.android.data.gateway;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import java.net.HttpURLConnection;
import kotlin.Metadata;

/* JADX INFO: compiled from: Interceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/gateway/Interceptor;", "", "interceptRequest", "", "connection", "Ljava/net/HttpURLConnection;", "event", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", "interceptResponse", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface Interceptor {
    void interceptRequest(HttpURLConnection connection, RabbitMetric event) throws HTTPURLConnectionManagerException;

    void interceptResponse(HttpURLConnection connection, RabbitMetric event) throws HTTPURLConnectionManagerException;
}
