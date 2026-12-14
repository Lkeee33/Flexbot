package com.amazon.flex.scheduling.network.service;

import androidx.core.app.NotificationCompat;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.HTTPResponse;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import com.amazon.rabbit.android.data.gateway.ThrottlingException;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: ServiceGatewayContract.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JC\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00050\u0003\"\f\b\u0000\u0010\u0006*\u0006\u0012\u0002\b\u00030\u0007\"\u0004\b\u0001\u0010\u00042\u0006\u0010\b\u001a\u0002H\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00040\nH&¢\u0006\u0002\u0010\u000bJC\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00050\u0003\"\f\b\u0000\u0010\u0006*\u0006\u0012\u0002\b\u00030\u0007\"\u0004\b\u0001\u0010\u00042\u0006\u0010\b\u001a\u0002H\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00040\nH&¢\u0006\u0002\u0010\u000bJC\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00050\u0003\"\f\b\u0000\u0010\u0006*\u0006\u0012\u0002\b\u00030\u0007\"\u0004\b\u0001\u0010\u00042\u0006\u0010\b\u001a\u0002H\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00040\nH&¢\u0006\u0002\u0010\u000b¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/network/service/ServiceGatewayContract;", "", "deleteHttpRequest", "Lcom/amazon/rabbit/android/data/gateway/HTTPResponse;", "Output", "Lorg/json/JSONObject;", "Input", "Lcom/amazon/flex/scheduling/network/service/ServiceRequest;", NotificationCompat.CATEGORY_CALL, "output", "Ljava/lang/Class;", "(Lcom/amazon/flex/scheduling/network/service/ServiceRequest;Ljava/lang/Class;)Lcom/amazon/rabbit/android/data/gateway/HTTPResponse;", "postHttpRequest", "getHttpRequest", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ServiceGatewayContract {
    <Input extends ServiceRequest<?>, Output> HTTPResponse<Output, JSONObject> deleteHttpRequest(Input call, Class<Output> output) throws ThrottlingException, NetworkFailureException, GatewayException;

    <Input extends ServiceRequest<?>, Output> HTTPResponse<Output, JSONObject> getHttpRequest(Input call, Class<Output> output) throws ThrottlingException, NetworkFailureException, GatewayException;

    <Input extends ServiceRequest<?>, Output> HTTPResponse<Output, JSONObject> postHttpRequest(Input call, Class<Output> output) throws ThrottlingException, NetworkFailureException, GatewayException;
}
