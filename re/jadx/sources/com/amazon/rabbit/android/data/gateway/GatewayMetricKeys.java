package com.amazon.rabbit.android.data.gateway;

import kotlin.Metadata;

/* JADX INFO: compiled from: GatewayMetricKeys.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/data/gateway/GatewayMetricKeys;", "", "<init>", "()V", "COUNTER_REQUEST_RETRY", "", "COUNTER_REQUEST_FAILURE", "REQUEST_ERROR_CODE", "TIMER_REQUEST_LATENCY", "COUNTER_GATEWAY_JSON_EXCEPTION", "COUNTER_GATEWAY_JSON_SYNTAX_EXCEPTION", "COUNTER_GATEWAY_IO_EXCEPTION", "COUNTER_GATEWAY_EXCEPTION", "REQUEST_SIZE", "RESPONSE_SIZE", "REQUEST_SPEED", "RESPONSE_SPEED", "COUNTER_YATAGARASU", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GatewayMetricKeys {
    public static final String COUNTER_GATEWAY_EXCEPTION = "Gateway_Exception";
    public static final String COUNTER_GATEWAY_IO_EXCEPTION = "Gateway_IO_Exception";
    public static final String COUNTER_GATEWAY_JSON_EXCEPTION = "Gateway_Json_Exception";
    public static final String COUNTER_GATEWAY_JSON_SYNTAX_EXCEPTION = "Gateway_Json_Syntax_Exception";
    public static final String COUNTER_REQUEST_FAILURE = "Request_Failure";
    public static final String COUNTER_REQUEST_RETRY = "Request_Retry";
    public static final String COUNTER_YATAGARASU = "Gateway_Yatagarasu";
    public static final GatewayMetricKeys INSTANCE = new GatewayMetricKeys();
    public static final String REQUEST_ERROR_CODE = "Request_Error_Code_";
    public static final String REQUEST_SIZE = "Request_Payload_Bytes";
    public static final String REQUEST_SPEED = "Request_Speed_Bytes/Sec";
    public static final String RESPONSE_SIZE = "Response_Payload_Bytes";
    public static final String RESPONSE_SPEED = "Response_Speed_Bytes/Sec";
    public static final String TIMER_REQUEST_LATENCY = "Request_Latency";

    private GatewayMetricKeys() {
    }
}
