package org.eclipse.paho.client.mqttv3;

/* JADX INFO: loaded from: classes21.dex */
public class MqttDeliveryToken extends MqttToken implements IMqttDeliveryToken {
    @Override // org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
    public final MqttMessage getMessage() throws MqttException {
        return this.internalTok.message;
    }
}
