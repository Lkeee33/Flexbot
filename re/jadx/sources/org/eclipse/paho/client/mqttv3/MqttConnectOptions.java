package org.eclipse.paho.client.mqttv3;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import java.util.Properties;
import javax.net.SocketFactory;
import org.eclipse.paho.client.mqttv3.internal.NetworkModuleService;
import org.eclipse.paho.client.mqttv3.util.Debug;

/* JADX INFO: loaded from: classes21.dex */
public class MqttConnectOptions {
    public static final boolean CLEAN_SESSION_DEFAULT = true;
    public static final int CONNECTION_TIMEOUT_DEFAULT = 30;
    public static final int KEEP_ALIVE_INTERVAL_DEFAULT = 60;
    public static final int MAX_INFLIGHT_DEFAULT = 10;
    public static final int MQTT_VERSION_3_1 = 3;
    public static final int MQTT_VERSION_3_1_1 = 4;
    public static final int MQTT_VERSION_DEFAULT = 0;
    public char[] password;
    public SocketFactory socketFactory;
    public String userName;
    public int keepAliveInterval = 60;
    public String willDestination = null;
    public MqttMessage willMessage = null;
    public boolean cleanSession = true;
    public String[] serverURIs = null;
    public int mqttVersion = 0;
    public Properties customWebSocketHeaders = null;

    public final void setKeepAliveInterval(int i2) throws IllegalArgumentException {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        this.keepAliveInterval = i2;
    }

    public final void setMqttVersion(int i2) throws IllegalArgumentException {
        if (i2 != 0 && i2 != 3 && i2 != 4) {
            throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "An incorrect version was used \"", "\". Acceptable version options are 0, 3 and 4."));
        }
        this.mqttVersion = i2;
    }

    public final void setServerURIs(String[] strArr) {
        for (String str : strArr) {
            NetworkModuleService.validateURI(str);
        }
        this.serverURIs = (String[]) strArr.clone();
    }

    public final void setWill(String str, byte[] bArr, int i2) {
        if (str == null || bArr == null) {
            throw new IllegalArgumentException();
        }
        MqttTopic.validate(str, false);
        MqttMessage mqttMessage = new MqttMessage(bArr);
        this.willDestination = str;
        this.willMessage = mqttMessage;
        if (!mqttMessage.mutable) {
            throw new IllegalStateException();
        }
        MqttMessage.validateQos(i2);
        mqttMessage.qos = i2;
        MqttMessage mqttMessage2 = this.willMessage;
        if (!mqttMessage2.mutable) {
            throw new IllegalStateException();
        }
        mqttMessage2.retained = false;
        mqttMessage2.mutable = false;
    }

    public final String toString() {
        Properties properties = new Properties();
        properties.put("MqttVersion", Integer.valueOf(this.mqttVersion));
        properties.put("CleanSession", Boolean.valueOf(this.cleanSession));
        properties.put("ConTimeout", 30);
        properties.put("KeepAliveInterval", Integer.valueOf(this.keepAliveInterval));
        String str = this.userName;
        if (str == null) {
            str = "null";
        }
        properties.put("UserName", str);
        String str2 = this.willDestination;
        if (str2 == null) {
            str2 = "null";
        }
        properties.put("WillDestination", str2);
        SocketFactory socketFactory = this.socketFactory;
        if (socketFactory == null) {
            properties.put("SocketFactory", "null");
        } else {
            properties.put("SocketFactory", socketFactory);
        }
        properties.put("SSLProperties", "null");
        return Debug.dumpProperties(properties, "Connection options");
    }
}
