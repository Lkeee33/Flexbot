package org.eclipse.paho.client.mqttv3.internal.wire;

import org.eclipse.paho.client.mqttv3.MqttException;

/* JADX INFO: loaded from: classes21.dex */
public final class MqttUnsubAck extends MqttAck {
    @Override // org.eclipse.paho.client.mqttv3.internal.wire.MqttAck, org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage
    public final byte[] getVariableHeader() throws MqttException {
        return new byte[0];
    }
}
