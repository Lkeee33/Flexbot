package com.amazonaws.mobileconnectors.iot;

import org.eclipse.paho.client.mqttv3.IMqttActionListener;

/* JADX INFO: loaded from: classes18.dex */
public class QueuedMessage {
    private IMqttActionListener actionListener;
    private byte[] message;
    private AWSIotMqttQos qos;
    private String topic;

    public QueuedMessage(String str, byte[] bArr, AWSIotMqttQos aWSIotMqttQos, IMqttActionListener iMqttActionListener) {
        this.topic = str;
        this.message = bArr;
        this.qos = aWSIotMqttQos;
        this.actionListener = iMqttActionListener;
    }

    public IMqttActionListener getActionListener() {
        return this.actionListener;
    }

    public byte[] getMessage() {
        return this.message;
    }

    public AWSIotMqttQos getQos() {
        return this.qos;
    }

    public String getTopic() {
        return this.topic;
    }
}
