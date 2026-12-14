package org.eclipse.paho.client.mqttv3.persist;

import java.util.Hashtable;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttPersistable;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPersistableWireMessage;

/* JADX INFO: loaded from: classes21.dex */
public class MemoryPersistence implements MqttClientPersistence {
    public Hashtable<String, MqttPersistable> data;

    public final void checkIsOpen() throws MqttPersistenceException {
        if (this.data == null) {
            throw new MqttPersistenceException();
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws MqttPersistenceException {
        Hashtable<String, MqttPersistable> hashtable = this.data;
        if (hashtable != null) {
            hashtable.clear();
        }
    }

    public final void put(String str, MqttPersistableWireMessage mqttPersistableWireMessage) throws MqttPersistenceException {
        checkIsOpen();
        this.data.put(str, mqttPersistableWireMessage);
    }

    public final void remove(String str) throws MqttPersistenceException {
        checkIsOpen();
        this.data.remove(str);
    }
}
