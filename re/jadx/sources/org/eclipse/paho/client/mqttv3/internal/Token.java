package org.eclipse.paho.client.mqttv3.internal;

import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttAsyncClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttAck;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

/* JADX INFO: loaded from: classes21.dex */
public final class Token {
    private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.Token";
    public IMqttActionListener callback;
    public IMqttAsyncClient client;
    public volatile boolean completed;
    public MqttException exception;
    public String key;
    public final Logger log;
    public MqttMessage message;
    public int messageID;
    public boolean notified;
    public boolean pendingComplete;
    public MqttWireMessage response;
    public final Object responseLock;
    public boolean sent;
    public final Object sentLock;
    public String[] topics;
    public Object userContext;

    public Token(String str) {
        Logger logger = LoggerFactory.getLogger(LoggerFactory.MQTT_CLIENT_MSG_CAT, CLASS_NAME);
        this.log = logger;
        this.completed = false;
        this.pendingComplete = false;
        this.sent = false;
        this.responseLock = new Object();
        this.sentLock = new Object();
        this.message = null;
        this.response = null;
        this.exception = null;
        this.topics = null;
        this.client = null;
        this.callback = null;
        this.userContext = null;
        this.messageID = 0;
        this.notified = false;
        logger.setResourceName(str);
    }

    public final void markComplete(MqttWireMessage mqttWireMessage, MqttException mqttException) {
        this.log.fine(CLASS_NAME, "markComplete", "404", new Object[]{this.key, mqttWireMessage, mqttException});
        synchronized (this.responseLock) {
            try {
                if (mqttWireMessage instanceof MqttAck) {
                    this.message = null;
                }
                this.pendingComplete = true;
                this.response = mqttWireMessage;
                this.exception = mqttException;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void notifyComplete() {
        this.log.fine(CLASS_NAME, "notifyComplete", "404", new Object[]{this.key, this.response, this.exception});
        synchronized (this.responseLock) {
            try {
                if (this.exception == null && this.pendingComplete) {
                    this.completed = true;
                    this.pendingComplete = false;
                } else {
                    this.pendingComplete = false;
                }
                this.responseLock.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.sentLock) {
            this.sent = true;
            this.sentLock.notifyAll();
        }
    }

    public final void notifySent() {
        this.log.fine(CLASS_NAME, "notifySent", "403", new Object[]{this.key});
        synchronized (this.responseLock) {
            this.response = null;
            this.completed = false;
        }
        synchronized (this.sentLock) {
            this.sent = true;
            this.sentLock.notifyAll();
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(this.key);
        stringBuffer.append(" ,topics=");
        if (this.topics != null) {
            int i2 = 0;
            while (true) {
                String[] strArr = this.topics;
                if (i2 >= strArr.length) {
                    break;
                }
                stringBuffer.append(strArr[i2]);
                stringBuffer.append(", ");
                i2++;
            }
        }
        stringBuffer.append(" ,usercontext=");
        stringBuffer.append(this.userContext);
        stringBuffer.append(" ,isComplete=");
        stringBuffer.append(this.completed);
        stringBuffer.append(" ,isNotified=");
        stringBuffer.append(this.notified);
        stringBuffer.append(" ,exception=");
        stringBuffer.append(this.exception);
        stringBuffer.append(" ,actioncallback=");
        stringBuffer.append(this.callback);
        return stringBuffer.toString();
    }

    public final void waitForCompletion() throws MqttException {
        MqttException mqttException;
        Logger logger = this.log;
        String str = CLASS_NAME;
        logger.fine(str, "waitForCompletion", "407", new Object[]{this.key, -1L, this});
        synchronized (this.responseLock) {
            try {
                Logger logger2 = this.log;
                String str2 = this.key;
                Boolean boolValueOf = Boolean.valueOf(this.sent);
                Boolean boolValueOf2 = Boolean.valueOf(this.completed);
                MqttException mqttException2 = this.exception;
                logger2.fine(str, "waitForResponse", "400", new Object[]{str2, -1L, boolValueOf, boolValueOf2, mqttException2 == null ? "false" : "true", this.response, this}, mqttException2);
                while (!this.completed) {
                    if (this.exception == null) {
                        try {
                            this.log.fine(CLASS_NAME, "waitForResponse", "408", new Object[]{this.key, -1L});
                            this.responseLock.wait();
                        } catch (InterruptedException e2) {
                            this.exception = new MqttException(e2);
                        }
                    }
                    if (!this.completed && (mqttException = this.exception) != null) {
                        this.log.fine(CLASS_NAME, "waitForResponse", "401", null, mqttException);
                        throw this.exception;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Logger logger3 = this.log;
        String str3 = CLASS_NAME;
        logger3.fine(str3, "waitForResponse", "402", new Object[]{this.key, this.response});
        if (this.response != null || this.completed) {
            MqttException mqttException3 = this.exception;
            if (mqttException3 != null) {
                throw mqttException3;
            }
        } else {
            this.log.fine(str3, "waitForCompletion", "406", new Object[]{this.key, this});
            MqttException mqttException4 = new MqttException(32000);
            this.exception = mqttException4;
            throw mqttException4;
        }
    }

    public final void waitUntilSent() throws MqttException {
        boolean z2;
        synchronized (this.sentLock) {
            try {
                synchronized (this.responseLock) {
                    MqttException mqttException = this.exception;
                    if (mqttException != null) {
                        throw mqttException;
                    }
                }
                while (true) {
                    z2 = this.sent;
                    if (z2) {
                        break;
                    }
                    try {
                        this.log.fine(CLASS_NAME, "waitUntilSent", "409", new Object[]{this.key});
                        this.sentLock.wait();
                    } catch (InterruptedException unused) {
                    }
                }
                if (!z2) {
                    MqttException mqttException2 = this.exception;
                    if (mqttException2 != null) {
                        throw mqttException2;
                    }
                    throw ExceptionHelper.createMqttException(6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
