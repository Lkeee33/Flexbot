package com.amazon.rabbit.android.data.gateway;

import com.amazon.rabbit.android.log.metrics.mobileanalytics.RabbitMetric;
import com.amazon.rabbit.communication.homescreen.data.ExtendedNewsfeedRow;
import java.net.HttpURLConnection;
import kotlin.Metadata;

/* JADX INFO: compiled from: InterceptorWithBody.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/data/gateway/InterceptorWithBody;", "Lcom/amazon/rabbit/android/data/gateway/Interceptor;", "interceptRequestWithBody", "", "connection", "Ljava/net/HttpURLConnection;", "event", "Lcom/amazon/rabbit/android/log/metrics/mobileanalytics/RabbitMetric;", ExtendedNewsfeedRow.BODY, "", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InterceptorWithBody extends Interceptor {
    void interceptRequestWithBody(HttpURLConnection connection, RabbitMetric event, byte[] body) throws HTTPURLConnectionManagerException;
}
