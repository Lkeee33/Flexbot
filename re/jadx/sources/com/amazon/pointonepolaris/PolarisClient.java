package com.amazon.pointonepolaris;

import android.util.Log;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.accessinformation.citibox.CitiboxSdkWrapperImpl;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.citibox.devices.domain.models.BleState;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PolarisClient.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00020\u0001:\u000589:;<B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rJ\b\u0010\u000f\u001a\u00020\u000bH\u0002J\b\u0010\u0010\u001a\u00020\u000bH\u0002J\b\u0010\u0011\u001a\u00020\u000bH\u0016J\u0006\u0010\u0012\u001a\u00020\u000bJ\u0006\u0010\u0013\u001a\u00020\u000bJ\u0006\u0010\u0014\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J!\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082 J\u0011\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0082 J\t\u0010\u001d\u001a\u00020\u001bH\u0082 J\u0011\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0082 J\u0011\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0082 J\u0019\u0010 \u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\rH\u0082 J\u0019\u0010\"\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u0019H\u0082 J)\u0010$\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0082 J)\u0010)\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020&H\u0082 J\u001b\u0010-\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010.\u001a\u0004\u0018\u00010\tH\u0082 J\u0011\u0010/\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0082 J\u000e\u00100\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\rJ\u000e\u00101\u001a\u0002022\u0006\u0010#\u001a\u00020\u0019J\u001e\u00103\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&J\u001e\u00104\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020&2\u0006\u0010,\u001a\u00020&J\u0010\u00105\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\tJ\u0006\u00106\u001a\u000207R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient;", "Ljava/io/Closeable;", "()V", BleState.CONNECTED, "Ljava/util/concurrent/atomic/AtomicBoolean;", BleState.INITIALIZED, "nativeContextPtr", "Ljava/util/concurrent/atomic/AtomicLong;", "rtcmCallback", "Lcom/amazon/pointonepolaris/PolarisClient$RTCMCallback;", "authenticate", "", "apiKey", "", "uniqueId", "checkConnected", "checkInitialized", "close", "connect", "disconnect", "initialize", "isConnected", "", "isInitialized", "nativeAuthenticate", "", "contextPtr", "", "nativeConnect", "nativeCreateContext", "nativeDisconnect", "nativeFreeContext", "nativeRequestBeacon", "beaconId", "nativeRun", "timeoutMs", "nativeSendECEFPosition", "x", "", "y", "z", "nativeSendLLAPosition", "latitude", "longitude", "altitude", "nativeSetRTCMCallback", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "nativeWork", "requestBeacon", "run", "Lcom/amazon/pointonepolaris/PolarisClient$RunResult;", "sendECEFPosition", "sendLLAPosition", "setRTCMCallback", "work", "Lcom/amazon/pointonepolaris/PolarisClient$WorkResult;", "Companion", "PolarisException", "RTCMCallback", "RunResult", "WorkResult", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PolarisClient implements Closeable {
    public static final int AUTH_ERROR = -5;
    public static final int CONNECTION_CLOSED = -7;
    public static final int ERROR = -1;
    public static final int FORBIDDEN = -6;
    public static final int NOT_ENOUGH_SPACE = -2;
    public static final int SEND_ERROR = -4;
    public static final int SOCKET_ERROR = -3;
    public static final int SUCCESS = 0;
    private static final String TAG = "PolarisClient";
    public static final int TIMED_OUT = -8;
    private volatile RTCMCallback rtcmCallback;
    private final AtomicLong nativeContextPtr = new AtomicLong(0);
    private final AtomicBoolean initialized = new AtomicBoolean(false);
    private final AtomicBoolean connected = new AtomicBoolean(false);

    /* JADX INFO: compiled from: PolarisClient.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$PolarisException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "errorCode", "", "(Ljava/lang/String;I)V", "getErrorCode", "()I", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class PolarisException extends Exception {
        private final int errorCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PolarisException(String message, int i2) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
            this.errorCode = i2;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }
    }

    /* JADX INFO: compiled from: PolarisClient.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$RTCMCallback;", "", "onRTCMData", "", "data", "", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface RTCMCallback {
        void onRTCMData(byte[] data);
    }

    /* JADX INFO: compiled from: PolarisClient.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$RunResult;", "", "()V", "Disconnected", "Error", CommunicationMetricFailedReason.SUCCESS, CitiboxSdkWrapperImpl.TIMEOUT_REASON, "Lcom/amazon/pointonepolaris/PolarisClient$RunResult$Disconnected;", "Lcom/amazon/pointonepolaris/PolarisClient$RunResult$Error;", "Lcom/amazon/pointonepolaris/PolarisClient$RunResult$Success;", "Lcom/amazon/pointonepolaris/PolarisClient$RunResult$Timeout;", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class RunResult {

        /* JADX INFO: compiled from: PolarisClient.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$RunResult$Disconnected;", "Lcom/amazon/pointonepolaris/PolarisClient$RunResult;", "()V", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Disconnected extends RunResult {
            public static final Disconnected INSTANCE = new Disconnected();

            private Disconnected() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: PolarisClient.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$RunResult$Error;", "Lcom/amazon/pointonepolaris/PolarisClient$RunResult;", "errorCode", "", "(I)V", "getErrorCode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Error extends RunResult {
            private final int errorCode;

            public Error(int i2) {
                super(null);
                this.errorCode = i2;
            }

            public static /* synthetic */ Error copy$default(Error error, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i2 = error.errorCode;
                }
                return error.copy(i2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getErrorCode() {
                return this.errorCode;
            }

            public final Error copy(int errorCode) {
                return new Error(errorCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && this.errorCode == ((Error) other).errorCode;
            }

            public final int getErrorCode() {
                return this.errorCode;
            }

            public int hashCode() {
                return Integer.hashCode(this.errorCode);
            }

            public String toString() {
                return Transition$$ExternalSyntheticLambda2.m(this.errorCode, "Error(errorCode=", CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: PolarisClient.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$RunResult$Success;", "Lcom/amazon/pointonepolaris/PolarisClient$RunResult;", "()V", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Success extends RunResult {
            public static final Success INSTANCE = new Success();

            private Success() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: PolarisClient.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$RunResult$Timeout;", "Lcom/amazon/pointonepolaris/PolarisClient$RunResult;", "()V", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Timeout extends RunResult {
            public static final Timeout INSTANCE = new Timeout();

            private Timeout() {
                super(null);
            }
        }

        private RunResult() {
        }

        public /* synthetic */ RunResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PolarisClient.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$WorkResult;", "", "()V", "Disconnected", "Error", CommunicationMetricFailedReason.SUCCESS, CitiboxSdkWrapperImpl.TIMEOUT_REASON, "Lcom/amazon/pointonepolaris/PolarisClient$WorkResult$Disconnected;", "Lcom/amazon/pointonepolaris/PolarisClient$WorkResult$Error;", "Lcom/amazon/pointonepolaris/PolarisClient$WorkResult$Success;", "Lcom/amazon/pointonepolaris/PolarisClient$WorkResult$Timeout;", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class WorkResult {

        /* JADX INFO: compiled from: PolarisClient.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$WorkResult$Disconnected;", "Lcom/amazon/pointonepolaris/PolarisClient$WorkResult;", "()V", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Disconnected extends WorkResult {
            public static final Disconnected INSTANCE = new Disconnected();

            private Disconnected() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: PolarisClient.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$WorkResult$Error;", "Lcom/amazon/pointonepolaris/PolarisClient$WorkResult;", "errorCode", "", "(I)V", "getErrorCode", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Error extends WorkResult {
            private final int errorCode;

            public Error(int i2) {
                super(null);
                this.errorCode = i2;
            }

            public static /* synthetic */ Error copy$default(Error error, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i2 = error.errorCode;
                }
                return error.copy(i2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getErrorCode() {
                return this.errorCode;
            }

            public final Error copy(int errorCode) {
                return new Error(errorCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && this.errorCode == ((Error) other).errorCode;
            }

            public final int getErrorCode() {
                return this.errorCode;
            }

            public int hashCode() {
                return Integer.hashCode(this.errorCode);
            }

            public String toString() {
                return Transition$$ExternalSyntheticLambda2.m(this.errorCode, "Error(errorCode=", CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: PolarisClient.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$WorkResult$Success;", "Lcom/amazon/pointonepolaris/PolarisClient$WorkResult;", "bytesRead", "", "(I)V", "getBytesRead", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Success extends WorkResult {
            private final int bytesRead;

            public Success(int i2) {
                super(null);
                this.bytesRead = i2;
            }

            public static /* synthetic */ Success copy$default(Success success, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i2 = success.bytesRead;
                }
                return success.copy(i2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getBytesRead() {
                return this.bytesRead;
            }

            public final Success copy(int bytesRead) {
                return new Success(bytesRead);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && this.bytesRead == ((Success) other).bytesRead;
            }

            public final int getBytesRead() {
                return this.bytesRead;
            }

            public int hashCode() {
                return Integer.hashCode(this.bytesRead);
            }

            public String toString() {
                return Transition$$ExternalSyntheticLambda2.m(this.bytesRead, "Success(bytesRead=", CrashDetailKeys.CLOSED_PARENTHESIS);
            }
        }

        /* JADX INFO: compiled from: PolarisClient.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/amazon/pointonepolaris/PolarisClient$WorkResult$Timeout;", "Lcom/amazon/pointonepolaris/PolarisClient$WorkResult;", "()V", "pointonepolaris-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Timeout extends WorkResult {
            public static final Timeout INSTANCE = new Timeout();

            private Timeout() {
                super(null);
            }
        }

        private WorkResult() {
        }

        public /* synthetic */ WorkResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        try {
            System.loadLibrary("polaris-android");
        } catch (UnsatisfiedLinkError e2) {
            Log.e(TAG, "Failed to load native library", e2);
            throw new RuntimeException("Failed to load Polaris native library", e2);
        }
    }

    public static /* synthetic */ void authenticate$default(PolarisClient polarisClient, String str, String str2, int i2, Object obj) throws PolarisException {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        polarisClient.authenticate(str, str2);
    }

    private final void checkConnected() {
        if (!this.connected.get()) {
            throw new IllegalStateException("Polaris client not connected");
        }
    }

    private final void checkInitialized() {
        if (!this.initialized.get() || this.nativeContextPtr.get() == 0) {
            throw new IllegalStateException("Polaris client not initialized");
        }
    }

    private final native int nativeAuthenticate(long contextPtr, String apiKey, String uniqueId);

    private final native int nativeConnect(long contextPtr);

    private final native long nativeCreateContext();

    private final native void nativeDisconnect(long contextPtr);

    private final native void nativeFreeContext(long contextPtr);

    private final native int nativeRequestBeacon(long contextPtr, String beaconId);

    private final native int nativeRun(long contextPtr, int timeoutMs);

    private final native int nativeSendECEFPosition(long contextPtr, double x2, double y2, double z2);

    private final native int nativeSendLLAPosition(long contextPtr, double latitude, double longitude, double altitude);

    private final native void nativeSetRTCMCallback(long contextPtr, RTCMCallback callback);

    private final native int nativeWork(long contextPtr);

    public final void authenticate(String apiKey, String uniqueId) throws PolarisException {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        checkInitialized();
        int iNativeAuthenticate = nativeAuthenticate(this.nativeContextPtr.get(), apiKey, uniqueId);
        if (iNativeAuthenticate == -6) {
            throw new PolarisException("Authentication failed: API key rejected", -6);
        }
        if (iNativeAuthenticate != 0) {
            throw new PolarisException("Authentication failed", iNativeAuthenticate);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        AtomicBoolean atomicBoolean;
        if (this.nativeContextPtr.get() != 0) {
            try {
                try {
                    disconnect();
                    nativeFreeContext(this.nativeContextPtr.get());
                    this.nativeContextPtr.set(0L);
                    this.initialized.set(false);
                    atomicBoolean = this.connected;
                } catch (Exception e2) {
                    Log.e(TAG, "Error freeing Polaris client resources", e2);
                    this.nativeContextPtr.set(0L);
                    this.initialized.set(false);
                    atomicBoolean = this.connected;
                }
                atomicBoolean.set(false);
                this.rtcmCallback = null;
            } catch (Throwable th) {
                this.nativeContextPtr.set(0L);
                this.initialized.set(false);
                this.connected.set(false);
                this.rtcmCallback = null;
                throw th;
            }
        }
    }

    public final synchronized void connect() {
        checkInitialized();
        int iNativeConnect = nativeConnect(this.nativeContextPtr.get());
        if (iNativeConnect != 0) {
            throw new PolarisException("Connection failed", iNativeConnect);
        }
        this.connected.set(true);
    }

    public final synchronized void disconnect() {
        if (this.nativeContextPtr.get() != 0 && this.connected.get()) {
            nativeDisconnect(this.nativeContextPtr.get());
            this.connected.set(false);
        }
    }

    public final synchronized void initialize() {
        if (this.initialized.get()) {
            Log.w(TAG, "Polaris client already initialized");
            return;
        }
        long jNativeCreateContext = nativeCreateContext();
        if (jNativeCreateContext == 0) {
            throw new PolarisException("Failed to initialize Polaris client", -1);
        }
        this.nativeContextPtr.set(jNativeCreateContext);
        this.initialized.set(true);
    }

    public final boolean isConnected() {
        return this.connected.get();
    }

    public final boolean isInitialized() {
        return this.initialized.get();
    }

    public final void requestBeacon(String beaconId) throws PolarisException {
        Intrinsics.checkNotNullParameter(beaconId, "beaconId");
        checkInitialized();
        checkConnected();
        int iNativeRequestBeacon = nativeRequestBeacon(this.nativeContextPtr.get(), beaconId);
        if (iNativeRequestBeacon != 0) {
            throw new PolarisException("Failed to request beacon", iNativeRequestBeacon);
        }
    }

    public final RunResult run(int timeoutMs) {
        checkInitialized();
        int iNativeRun = nativeRun(this.nativeContextPtr.get(), timeoutMs);
        if (iNativeRun == -8) {
            return RunResult.Timeout.INSTANCE;
        }
        if (iNativeRun != -7) {
            return iNativeRun != 0 ? new RunResult.Error(iNativeRun) : RunResult.Success.INSTANCE;
        }
        this.connected.set(false);
        return RunResult.Disconnected.INSTANCE;
    }

    public final void sendECEFPosition(double x2, double y2, double z2) throws PolarisException {
        checkInitialized();
        checkConnected();
        int iNativeSendECEFPosition = nativeSendECEFPosition(this.nativeContextPtr.get(), x2, y2, z2);
        if (iNativeSendECEFPosition != 0) {
            throw new PolarisException("Failed to send ECEF position", iNativeSendECEFPosition);
        }
    }

    public final void sendLLAPosition(double latitude, double longitude, double altitude) throws PolarisException {
        checkInitialized();
        checkConnected();
        int iNativeSendLLAPosition = nativeSendLLAPosition(this.nativeContextPtr.get(), latitude, longitude, altitude);
        if (iNativeSendLLAPosition != 0) {
            throw new PolarisException("Failed to send LLA position", iNativeSendLLAPosition);
        }
    }

    public final void setRTCMCallback(RTCMCallback callback) {
        this.rtcmCallback = callback;
        if (this.nativeContextPtr.get() != 0) {
            nativeSetRTCMCallback(this.nativeContextPtr.get(), callback);
        }
    }

    public final WorkResult work() {
        checkInitialized();
        int iNativeWork = nativeWork(this.nativeContextPtr.get());
        if (iNativeWork > 0) {
            return new WorkResult.Success(iNativeWork);
        }
        if (iNativeWork == -8) {
            return WorkResult.Timeout.INSTANCE;
        }
        if (iNativeWork != -7) {
            return new WorkResult.Error(iNativeWork);
        }
        this.connected.set(false);
        return WorkResult.Disconnected.INSTANCE;
    }
}
