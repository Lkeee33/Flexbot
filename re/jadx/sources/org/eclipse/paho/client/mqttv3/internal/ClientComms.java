package org.eclipse.paho.client.mqttv3.internal;

import java.util.Enumeration;
import java.util.Vector;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import org.eclipse.paho.client.mqttv3.MqttAsyncClient;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.MqttToken;
import org.eclipse.paho.client.mqttv3.TimerPingSender;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttConnect;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttDisconnect;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPublish;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

/* JADX INFO: loaded from: classes21.dex */
public final class ClientComms {
    public static String BUILD_LEVEL = "L${build.level}";
    private static final byte CLOSED = 4;
    private static final byte CONNECTED = 0;
    private static final byte CONNECTING = 1;
    private static final byte DISCONNECTED = 3;
    private static final byte DISCONNECTING = 2;
    public static String VERSION = "${project.version}";
    public final String CLASS_NAME;
    public CommsCallback callback;
    public final MqttAsyncClient client;
    public ClientState clientState;
    public boolean closePending;
    public final Object conLock;
    public MqttConnectOptions conOptions;
    public byte conState;
    public final Logger log;
    public int networkModuleIndex;
    public NetworkModule[] networkModules;
    public MqttClientPersistence persistence;
    public TimerPingSender pingSender;
    public CommsReceiver receiver;
    public CommsSender sender;
    public boolean stoppingComms;
    public CommsTokenStore tokenStore;

    public class ConnectBG implements Runnable {
        public final ClientComms clientComms;
        public final MqttConnect conPacket;
        public final MqttToken conToken;
        public final String threadName;

        public ConnectBG(ClientComms clientComms, MqttToken mqttToken, MqttConnect mqttConnect) {
            this.clientComms = clientComms;
            this.conToken = mqttToken;
            this.conPacket = mqttConnect;
            this.threadName = "MQTT Con: " + ClientComms.this.client.clientId;
        }

        @Override // java.lang.Runnable
        public final void run() {
            MqttException mqttExceptionCreateMqttException;
            ClientComms clientComms = this.clientComms;
            MqttConnect mqttConnect = this.conPacket;
            MqttToken mqttToken = this.conToken;
            Thread.currentThread().setName(this.threadName);
            ClientComms clientComms2 = ClientComms.this;
            clientComms2.log.fine(clientComms2.CLASS_NAME, "connectBG:run", "220");
            try {
                MqttDeliveryToken[] outstandingDelTokens = clientComms2.tokenStore.getOutstandingDelTokens();
                int length = outstandingDelTokens.length;
                int i2 = 0;
                while (true) {
                    mqttExceptionCreateMqttException = null;
                    if (i2 >= length) {
                        break;
                    }
                    Token token = outstandingDelTokens[i2].internalTok;
                    synchronized (token.responseLock) {
                        token.exception = null;
                    }
                    i2++;
                }
                clientComms2.tokenStore.saveToken(mqttToken, mqttConnect);
                NetworkModule networkModule = clientComms2.networkModules[clientComms2.networkModuleIndex];
                networkModule.start();
                clientComms2.receiver = new CommsReceiver(clientComms, clientComms2.clientState, clientComms2.tokenStore, networkModule.getInputStream());
                clientComms2.receiver.start("MQTT Rec: " + clientComms2.client.clientId, ClientComms.access$0(clientComms2));
                clientComms2.sender = new CommsSender(clientComms, clientComms2.clientState, clientComms2.tokenStore, networkModule.getOutputStream());
                clientComms2.sender.start("MQTT Snd: " + clientComms2.client.clientId, ClientComms.access$0(clientComms2));
                clientComms2.callback.start("MQTT Call: " + clientComms2.client.clientId, ClientComms.access$0(clientComms2));
                clientComms2.internalSend(mqttToken, mqttConnect);
            } catch (MqttException e2) {
                clientComms2.log.fine(clientComms2.CLASS_NAME, "connectBG:run", "212", null, e2);
                mqttExceptionCreateMqttException = e2;
            } catch (Exception e3) {
                clientComms2.log.fine(clientComms2.CLASS_NAME, "connectBG:run", "209", null, e3);
                mqttExceptionCreateMqttException = ExceptionHelper.createMqttException(e3);
            }
            if (mqttExceptionCreateMqttException != null) {
                clientComms2.shutdownConnection(mqttToken, mqttExceptionCreateMqttException);
            }
        }
    }

    public class DisconnectBG implements Runnable {
        public final MqttDisconnect disconnect;
        public String threadName;
        public final MqttToken token;

        public DisconnectBG(MqttDisconnect mqttDisconnect, MqttToken mqttToken) {
            this.disconnect = mqttDisconnect;
            this.token = mqttToken;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0054 A[DONT_GENERATE] */
        /* JADX WARN: Code duplicated, block: B:29:0x0088 A[DONT_GENERATE] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public final void run() {
            MqttToken mqttToken = this.token;
            Token token = mqttToken.internalTok;
            Thread.currentThread().setName(this.threadName);
            ClientComms clientComms = ClientComms.this;
            clientComms.log.fine(clientComms.CLASS_NAME, "disconnectBG:run", "221");
            clientComms.clientState.getClass();
            try {
                clientComms.internalSend(mqttToken, this.disconnect);
                if (clientComms.sender != null && clientComms.sender.isRunning()) {
                    token.waitUntilSent();
                }
            } catch (MqttException unused) {
            } finally {
                token.markComplete(null, null);
                if (clientComms.sender == null || !clientComms.sender.isRunning()) {
                    token.notifyComplete();
                }
                clientComms.shutdownConnection(mqttToken, null);
            }
        }

        public final void start() {
            StringBuilder sb = new StringBuilder("MQTT Disc: ");
            ClientComms clientComms = ClientComms.this;
            sb.append(clientComms.client.clientId);
            this.threadName = sb.toString();
            if (ClientComms.access$0(clientComms) == null) {
                new Thread(this).start();
            } else {
                ClientComms.access$0(clientComms).execute(this);
            }
        }
    }

    public ClientComms(MqttAsyncClient mqttAsyncClient, MqttClientPersistence mqttClientPersistence, TimerPingSender timerPingSender, SystemHighResolutionTimer systemHighResolutionTimer) throws MqttException {
        String name = ClientComms.class.getName();
        this.CLASS_NAME = name;
        Logger logger = LoggerFactory.getLogger(LoggerFactory.MQTT_CLIENT_MSG_CAT, name);
        this.log = logger;
        this.stoppingComms = false;
        this.conLock = new Object();
        this.closePending = false;
        this.conState = (byte) 3;
        this.client = mqttAsyncClient;
        this.persistence = mqttClientPersistence;
        this.pingSender = timerPingSender;
        timerPingSender.comms = this;
        String str = mqttAsyncClient.clientId;
        timerPingSender.clientid = str;
        timerPingSender.log.setResourceName(str);
        this.tokenStore = new CommsTokenStore(str);
        CommsCallback commsCallback = new CommsCallback(this);
        this.callback = commsCallback;
        ClientState clientState = new ClientState(mqttClientPersistence, this.tokenStore, commsCallback, this, timerPingSender, systemHighResolutionTimer);
        this.clientState = clientState;
        this.callback.clientState = clientState;
        logger.setResourceName(str);
    }

    public static /* synthetic */ ExecutorService access$0(ClientComms clientComms) {
        clientComms.getClass();
        return null;
    }

    public static /* synthetic */ DisconnectedMessageBuffer access$12(ClientComms clientComms) {
        clientComms.getClass();
        return null;
    }

    public final void close(boolean z2) throws MqttException {
        synchronized (this.conLock) {
            try {
                if (!isClosed()) {
                    if (!isDisconnected() || z2) {
                        this.log.fine(this.CLASS_NAME, "close", "224");
                        if (isConnecting()) {
                            throw new MqttException(32110);
                        }
                        if (isConnected()) {
                            throw ExceptionHelper.createMqttException(32100);
                        }
                        if (isDisconnecting()) {
                            this.closePending = true;
                            return;
                        }
                    }
                    this.conState = (byte) 4;
                    this.clientState.close();
                    this.clientState = null;
                    this.callback = null;
                    this.persistence = null;
                    this.sender = null;
                    this.pingSender = null;
                    this.receiver = null;
                    this.networkModules = null;
                    this.conOptions = null;
                    this.tokenStore = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void connect(MqttConnectOptions mqttConnectOptions, MqttToken mqttToken) throws MqttException {
        synchronized (this.conLock) {
            try {
                if (!isDisconnected() || this.closePending) {
                    this.log.fine(this.CLASS_NAME, "connect", "207", new Object[]{Byte.valueOf(this.conState)});
                    if (isClosed() || this.closePending) {
                        throw new MqttException(32111);
                    }
                    if (isConnecting()) {
                        throw new MqttException(32110);
                    }
                    if (!isDisconnecting()) {
                        throw ExceptionHelper.createMqttException(32100);
                    }
                    throw new MqttException(32102);
                }
                this.log.fine(this.CLASS_NAME, "connect", "214");
                this.conState = (byte) 1;
                this.conOptions = mqttConnectOptions;
                String str = this.client.clientId;
                MqttConnectOptions mqttConnectOptions2 = this.conOptions;
                int i2 = mqttConnectOptions2.mqttVersion;
                boolean z2 = mqttConnectOptions2.cleanSession;
                int i3 = mqttConnectOptions2.keepAliveInterval;
                String str2 = mqttConnectOptions2.userName;
                char[] cArr = mqttConnectOptions2.password;
                MqttMessage mqttMessage = mqttConnectOptions2.willMessage;
                String str3 = mqttConnectOptions2.willDestination;
                MqttConnect mqttConnect = new MqttConnect((byte) 1);
                mqttConnect.clientId = str;
                mqttConnect.cleanSession = z2;
                mqttConnect.keepAliveInterval = i3;
                mqttConnect.userName = str2;
                if (cArr != null) {
                    mqttConnect.password = (char[]) cArr.clone();
                }
                mqttConnect.willMessage = mqttMessage;
                mqttConnect.willDestination = str3;
                mqttConnect.mqttVersion = i2;
                ClientState clientState = this.clientState;
                long j2 = this.conOptions.keepAliveInterval;
                clientState.getClass();
                clientState.keepAliveNanos = TimeUnit.SECONDS.toNanos(j2);
                ClientState clientState2 = this.clientState;
                clientState2.cleanSession = this.conOptions.cleanSession;
                clientState2.maxInflight = 10;
                clientState2.pendingMessages = new Vector(clientState2.maxInflight);
                this.tokenStore.open();
                ConnectBG connectBG = new ConnectBG(this, mqttToken, mqttConnect);
                if (access$0(this) == null) {
                    new Thread(connectBG).start();
                } else {
                    access$0(this).execute(connectBG);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void disconnect(MqttDisconnect mqttDisconnect, MqttToken mqttToken) throws MqttException {
        synchronized (this.conLock) {
            try {
                if (isClosed()) {
                    this.log.fine(this.CLASS_NAME, "disconnect", "223");
                    throw ExceptionHelper.createMqttException(32111);
                }
                if (isDisconnected()) {
                    this.log.fine(this.CLASS_NAME, "disconnect", "211");
                    throw ExceptionHelper.createMqttException(32101);
                }
                if (isDisconnecting()) {
                    this.log.fine(this.CLASS_NAME, "disconnect", "219");
                    throw ExceptionHelper.createMqttException(32102);
                }
                if (Thread.currentThread() == this.callback.callbackThread) {
                    this.log.fine(this.CLASS_NAME, "disconnect", "210");
                    throw ExceptionHelper.createMqttException(32107);
                }
                this.log.fine(this.CLASS_NAME, "disconnect", "218");
                this.conState = (byte) 2;
                new DisconnectBG(mqttDisconnect, mqttToken).start();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void handleRunException(Exception exc) {
        this.log.fine(this.CLASS_NAME, "handleRunException", "804", null, exc);
        shutdownConnection(null, !(exc instanceof MqttException) ? new MqttException(32109, exc) : (MqttException) exc);
    }

    public final void internalSend(MqttToken mqttToken, MqttWireMessage mqttWireMessage) throws MqttException {
        Object[] objArr = {mqttWireMessage.getKey(), mqttWireMessage, mqttToken};
        Logger logger = this.log;
        String str = this.CLASS_NAME;
        logger.fine(str, "internalSend", "200", objArr);
        Token token = mqttToken.internalTok;
        if (token.client != null) {
            logger.fine(str, "internalSend", "213", new Object[]{mqttWireMessage.getKey(), mqttWireMessage, mqttToken});
            throw new MqttException(32201);
        }
        token.client = this.client;
        try {
            this.clientState.send(mqttToken, mqttWireMessage);
        } catch (MqttException e2) {
            token.client = null;
            if (mqttWireMessage instanceof MqttPublish) {
                this.clientState.undo((MqttPublish) mqttWireMessage);
            }
            throw e2;
        }
    }

    public final boolean isClosed() {
        boolean z2;
        synchronized (this.conLock) {
            z2 = this.conState == 4;
        }
        return z2;
    }

    public final boolean isConnected() {
        boolean z2;
        synchronized (this.conLock) {
            z2 = this.conState == 0;
        }
        return z2;
    }

    public final boolean isConnecting() {
        boolean z2;
        synchronized (this.conLock) {
            z2 = true;
            if (this.conState != 1) {
                z2 = false;
            }
        }
        return z2;
    }

    public final boolean isDisconnected() {
        boolean z2;
        synchronized (this.conLock) {
            z2 = this.conState == 3;
        }
        return z2;
    }

    public final boolean isDisconnecting() {
        boolean z2;
        synchronized (this.conLock) {
            z2 = this.conState == 2;
        }
        return z2;
    }

    public final void sendNoWait(MqttToken mqttToken, MqttWireMessage mqttWireMessage) throws MqttException {
        if (isConnected() || ((!isConnected() && (mqttWireMessage instanceof MqttConnect)) || (isDisconnecting() && (mqttWireMessage instanceof MqttDisconnect)))) {
            internalSend(mqttToken, mqttWireMessage);
        } else {
            this.log.fine(this.CLASS_NAME, "sendNoWait", "208");
            throw ExceptionHelper.createMqttException(32104);
        }
    }

    public final void shutdownConnection(MqttToken mqttToken, MqttException mqttException) {
        CommsCallback commsCallback;
        CommsCallback commsCallback2;
        NetworkModule networkModule;
        synchronized (this.conLock) {
            try {
                if (!this.stoppingComms && !this.closePending && !isClosed()) {
                    this.stoppingComms = true;
                    this.log.fine(this.CLASS_NAME, "shutdownConnection", "216");
                    boolean z2 = isConnected() || isDisconnecting();
                    this.conState = (byte) 2;
                    if (mqttToken != null && !mqttToken.internalTok.completed) {
                        Token token = mqttToken.internalTok;
                        synchronized (token.responseLock) {
                            token.exception = mqttException;
                        }
                    }
                    CommsCallback commsCallback3 = this.callback;
                    if (commsCallback3 != null) {
                        commsCallback3.stop();
                    }
                    CommsReceiver commsReceiver = this.receiver;
                    if (commsReceiver != null) {
                        commsReceiver.stop();
                    }
                    try {
                        NetworkModule[] networkModuleArr = this.networkModules;
                        if (networkModuleArr != null && (networkModule = networkModuleArr[this.networkModuleIndex]) != null) {
                            networkModule.stop();
                        }
                    } catch (Exception unused) {
                    }
                    this.tokenStore.quiesce(new MqttException(32102));
                    this.log.fine(this.CLASS_NAME, "handleOldTokens", "222");
                    MqttToken mqttToken2 = null;
                    if (mqttToken != null) {
                        try {
                            if (!mqttToken.internalTok.completed) {
                                if (((MqttToken) this.tokenStore.tokens.get(mqttToken.internalTok.key)) == null) {
                                    this.tokenStore.saveToken(mqttToken, mqttToken.internalTok.key);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    }
                    Enumeration enumerationElements = this.clientState.resolveOldTokens(mqttException).elements();
                    while (enumerationElements.hasMoreElements()) {
                        MqttToken mqttToken3 = (MqttToken) enumerationElements.nextElement();
                        if (mqttToken3.internalTok.key.equals(MqttDisconnect.KEY) || mqttToken3.internalTok.key.equals("Con")) {
                            mqttToken2 = mqttToken3;
                        } else {
                            this.callback.asyncOperationComplete(mqttToken3);
                        }
                    }
                    try {
                        this.clientState.disconnected(mqttException);
                        if (this.clientState.cleanSession) {
                            this.callback.callbacks.clear();
                        }
                    } catch (Exception unused3) {
                    }
                    CommsSender commsSender = this.sender;
                    if (commsSender != null) {
                        commsSender.stop();
                    }
                    TimerPingSender timerPingSender = this.pingSender;
                    if (timerPingSender != null) {
                        timerPingSender.stop();
                    }
                    try {
                        MqttClientPersistence mqttClientPersistence = this.persistence;
                        if (mqttClientPersistence != null) {
                            mqttClientPersistence.close();
                        }
                    } catch (Exception unused4) {
                    }
                    synchronized (this.conLock) {
                        this.log.fine(this.CLASS_NAME, "shutdownConnection", "217");
                        this.conState = (byte) 3;
                        this.stoppingComms = false;
                    }
                    if (mqttToken2 != null && (commsCallback2 = this.callback) != null) {
                        commsCallback2.asyncOperationComplete(mqttToken2);
                    }
                    if (z2 && (commsCallback = this.callback) != null) {
                        commsCallback.connectionLost(mqttException);
                    }
                    synchronized (this.conLock) {
                        if (this.closePending) {
                            try {
                                close(true);
                            } catch (Exception unused5) {
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
