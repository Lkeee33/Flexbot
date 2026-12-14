package com.amazon.rabbitmessagebroker;

import com.amazonaws.mobileconnectors.iot.AWSIotMqttNewMessageCallback;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes17.dex */
final class TopicFilteringCallback implements AWSIotMqttNewMessageCallback {
    private AWSIotMqttNewMessageCallback defaultCallback = null;
    private final LinkedHashMap<AWSIotMqttNewMessageCallback, TopicFilter> filteredCallbacks = new LinkedHashMap<>();

    public void addCallback(AWSIotMqttNewMessageCallback aWSIotMqttNewMessageCallback, TopicFilter topicFilter) {
        removeCallback(aWSIotMqttNewMessageCallback);
        this.filteredCallbacks.put(aWSIotMqttNewMessageCallback, topicFilter);
    }

    @Override // com.amazonaws.mobileconnectors.iot.AWSIotMqttNewMessageCallback
    public void onMessageArrived(String str, byte[] bArr) {
        for (Map.Entry<AWSIotMqttNewMessageCallback, TopicFilter> entry : this.filteredCallbacks.entrySet()) {
            if (entry.getValue().matches(str)) {
                entry.getKey().onMessageArrived(str, bArr);
                return;
            }
        }
        AWSIotMqttNewMessageCallback aWSIotMqttNewMessageCallback = this.defaultCallback;
        if (aWSIotMqttNewMessageCallback != null) {
            aWSIotMqttNewMessageCallback.onMessageArrived(str, bArr);
        }
    }

    public void removeCallback(AWSIotMqttNewMessageCallback aWSIotMqttNewMessageCallback) {
        this.filteredCallbacks.remove(aWSIotMqttNewMessageCallback);
    }

    public void setDefaultCallback(AWSIotMqttNewMessageCallback aWSIotMqttNewMessageCallback) {
        this.defaultCallback = aWSIotMqttNewMessageCallback;
    }
}
