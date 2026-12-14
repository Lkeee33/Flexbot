package com.amazon.jjcomms.connection;

import com.amazon.jjcomms.datamodels.DevicePair;
import com.amazon.jjcomms.datamodels.DeviceType;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BluetoothConnector.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\t\nJ\u0018\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\u000b"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector;", "", "connect", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt;", "deviceName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancel", "", "ConnectionAttempt", "Factory", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface BluetoothConnector {

    /* JADX INFO: compiled from: BluetoothConnector.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt;", "", "Connection", "ConnectionFailure", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$Connection;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ConnectionAttempt {

        /* JADX INFO: compiled from: BluetoothConnector.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0010\u001a\u00020\u0011H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\rX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$Connection;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt;", "deviceName", "", "getDeviceName", "()Ljava/lang/String;", "macAddress", "getMacAddress", "inputStream", "Ljava/io/InputStream;", "getInputStream", "()Ljava/io/InputStream;", "outputStream", "Ljava/io/OutputStream;", "getOutputStream", "()Ljava/io/OutputStream;", "disconnect", "", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public interface Connection extends ConnectionAttempt {
            void disconnect();

            String getDeviceName();

            InputStream getInputStream();

            String getMacAddress();

            OutputStream getOutputStream();
        }

        /* JADX INFO: compiled from: BluetoothConnector.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\b\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt;", "BluetoothNotEnabled", "NoStoredDevice", "DeviceNotFound", "ConnectFailed", "MissingPermissions", "BondFailed", "BondLost", "ExceptionThrown", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$BluetoothNotEnabled;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$BondFailed;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$BondLost;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$ConnectFailed;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$DeviceNotFound;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$ExceptionThrown;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$MissingPermissions;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$NoStoredDevice;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public interface ConnectionFailure extends ConnectionAttempt {

            /* JADX INFO: compiled from: BluetoothConnector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$BluetoothNotEnabled;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure;", "<init>", "()V", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class BluetoothNotEnabled implements ConnectionFailure {
                public static final BluetoothNotEnabled INSTANCE = new BluetoothNotEnabled();

                private BluetoothNotEnabled() {
                }
            }

            /* JADX INFO: compiled from: BluetoothConnector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$BondFailed;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure;", "<init>", "()V", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class BondFailed implements ConnectionFailure {
                public static final BondFailed INSTANCE = new BondFailed();

                private BondFailed() {
                }
            }

            /* JADX INFO: compiled from: BluetoothConnector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$BondLost;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure;", "<init>", "()V", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class BondLost implements ConnectionFailure {
                public static final BondLost INSTANCE = new BondLost();

                private BondLost() {
                }
            }

            /* JADX INFO: compiled from: BluetoothConnector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$ConnectFailed;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure;", "<init>", "()V", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class ConnectFailed implements ConnectionFailure {
                public static final ConnectFailed INSTANCE = new ConnectFailed();

                private ConnectFailed() {
                }
            }

            /* JADX INFO: compiled from: BluetoothConnector.kt */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$DeviceNotFound;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure;", "deviceId", "", "<init>", "(Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class DeviceNotFound implements ConnectionFailure {
                private final String deviceId;

                public DeviceNotFound(String deviceId) {
                    Intrinsics.checkNotNullParameter(deviceId, "deviceId");
                    this.deviceId = deviceId;
                }

                public final String getDeviceId() {
                    return this.deviceId;
                }
            }

            /* JADX INFO: compiled from: BluetoothConnector.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$ExceptionThrown;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure;", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/Exception;)V", "getException", "()Ljava/lang/Exception;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class ExceptionThrown implements ConnectionFailure {
                private final Exception exception;

                public ExceptionThrown(Exception exception) {
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    this.exception = exception;
                }

                public final Exception getException() {
                    return this.exception;
                }
            }

            /* JADX INFO: compiled from: BluetoothConnector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$MissingPermissions;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure;", "<init>", "()V", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class MissingPermissions implements ConnectionFailure {
                public static final MissingPermissions INSTANCE = new MissingPermissions();

                private MissingPermissions() {
                }
            }

            /* JADX INFO: compiled from: BluetoothConnector.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure$NoStoredDevice;", "Lcom/amazon/jjcomms/connection/BluetoothConnector$ConnectionAttempt$ConnectionFailure;", "<init>", "()V", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class NoStoredDevice implements ConnectionFailure {
                public static final NoStoredDevice INSTANCE = new NoStoredDevice();

                private NoStoredDevice() {
                }
            }
        }
    }

    /* JADX INFO: compiled from: BluetoothConnector.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/amazon/jjcomms/connection/BluetoothConnector$Factory;", "", "create", "Lcom/amazon/jjcomms/connection/BluetoothConnector;", "devicePair", "Lcom/amazon/jjcomms/datamodels/DevicePair;", "myRole", "Lcom/amazon/jjcomms/datamodels/DeviceType;", "jj-comms_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Factory {
        BluetoothConnector create(DevicePair devicePair, DeviceType myRole);
    }

    void cancel();

    Object connect(String str, Continuation<? super ConnectionAttempt> continuation);
}
