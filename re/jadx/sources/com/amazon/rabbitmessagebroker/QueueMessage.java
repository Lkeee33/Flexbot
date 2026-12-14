package com.amazon.rabbitmessagebroker;

import org.eclipse.paho.client.mqttv3.IMqttActionListener;

/* JADX INFO: loaded from: classes17.dex */
class QueueMessage {
    final byte[] message;
    final IMqttActionListener publishListener;
    final String rabbitTopic;

    public QueueMessage(String str, byte[] bArr, IMqttActionListener iMqttActionListener) {
        this.rabbitTopic = str;
        this.message = bArr;
        this.publishListener = iMqttActionListener;
    }
}
