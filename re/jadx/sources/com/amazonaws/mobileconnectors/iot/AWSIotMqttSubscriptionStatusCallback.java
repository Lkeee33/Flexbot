package com.amazonaws.mobileconnectors.iot;

/* JADX INFO: loaded from: classes18.dex */
public interface AWSIotMqttSubscriptionStatusCallback {
    void onFailure(Throwable th);

    void onSuccess();
}
