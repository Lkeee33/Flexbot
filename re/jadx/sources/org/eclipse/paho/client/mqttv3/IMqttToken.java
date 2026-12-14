package org.eclipse.paho.client.mqttv3;

/* JADX INFO: loaded from: classes21.dex */
public interface IMqttToken {
    int getMessageId();

    boolean getSessionPresent();

    Object getUserContext();
}
