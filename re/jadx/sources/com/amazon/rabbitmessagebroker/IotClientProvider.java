package com.amazon.rabbitmessagebroker;

import com.amazonaws.mobileconnectors.iot.AWSIotMqttManagerFixed;

/* JADX INFO: loaded from: classes17.dex */
public interface IotClientProvider {

    public static class DefaultIotClientProvider implements IotClientProvider {
        @Override // com.amazon.rabbitmessagebroker.IotClientProvider
        public AWSIotMqttManagerFixed get(String str, String str2) {
            AWSIotMqttManagerFixed aWSIotMqttManagerFixed = new AWSIotMqttManagerFixed(str, str2);
            aWSIotMqttManagerFixed.setOfflinePublishQueueEnabled(true);
            aWSIotMqttManagerFixed.setAutoReconnect(true);
            aWSIotMqttManagerFixed.setMaxAutoReconnectAttempts(Integer.MAX_VALUE);
            aWSIotMqttManagerFixed.setReconnectRetryLimits(2, 30);
            aWSIotMqttManagerFixed.setCleanSession(false);
            return aWSIotMqttManagerFixed;
        }
    }

    AWSIotMqttManagerFixed get(String str, String str2);
}
