package com.amazon.nebulasdk.gateways.base;

import com.amazon.nebulasdk.metrics.NebulaEvent;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.HTTPResponse;
import com.amazon.rabbit.returns.business.revy.metrics.RevyAdolMetricsKeys;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: GatewayOperationDelegate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&JS\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\u000e0\f\"\u0004\b\u0000\u0010\u000f\"\u0004\b\u0001\u0010\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u0002H\u000f2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\r0\u00122\u0006\u0010\u0013\u001a\u00020\u0014H&¢\u0006\u0002\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/amazon/nebulasdk/gateways/base/GatewayOperationDelegate;", "", "isNetworkConnectionAvailable", "", "addCommonMetricsAttributes", "", "event", "Lcom/amazon/nebulasdk/metrics/NebulaEvent;", "apiUrl", "", "sessionId", "executePostRequest", "Lcom/amazon/rabbit/android/data/gateway/HTTPResponse;", RevyAdolMetricsKeys.Subtype.RESPONSE, "Lorg/json/JSONObject;", "REQUEST", "request", "clazz", "Ljava/lang/Class;", "numberOfRetries", "", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Class;I)Lcom/amazon/rabbit/android/data/gateway/HTTPResponse;", "NebulaSDK_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface GatewayOperationDelegate {
    void addCommonMetricsAttributes(NebulaEvent event, String apiUrl, String sessionId);

    <REQUEST, RESPONSE> HTTPResponse<RESPONSE, JSONObject> executePostRequest(String apiUrl, REQUEST request, String sessionId, Class<RESPONSE> clazz, int numberOfRetries) throws GatewayException;

    boolean isNetworkConnectionAvailable();
}
