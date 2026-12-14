package org.eclipse.paho.client.mqttv3.internal.wire;

/* JADX INFO: loaded from: classes21.dex */
public final class MqttPubRel extends MqttPersistableWireMessage {
    @Override // org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage
    public final byte getMessageInfo() {
        return (byte) ((this.duplicate ? 8 : 0) | 2);
    }

    @Override // org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage
    public final String toString() {
        return String.valueOf(super.toString()) + " msgId " + this.msgId;
    }
}
