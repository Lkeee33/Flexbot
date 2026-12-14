package com.citibox.ble.data.exceptions;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BleExceptions.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0007\r\u000e\u000f\u0010\u0011\u0012\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0007\u0014\u0015\u0016\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/citibox/ble/data/exceptions/BleExceptions;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "", "message", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "", "cause", "Ljava/lang/Throwable;", "getCause", "()Ljava/lang/Throwable;", "BleScanFailed", "BluetoothGenericException", "GattRequestRejectedException", "GattStatusException", "NotConnectedException", "UnknownException", "UnmetRequirementException", "Lcom/citibox/ble/data/exceptions/BleExceptions$BleScanFailed;", "Lcom/citibox/ble/data/exceptions/BleExceptions$BluetoothGenericException;", "Lcom/citibox/ble/data/exceptions/BleExceptions$GattRequestRejectedException;", "Lcom/citibox/ble/data/exceptions/BleExceptions$GattStatusException;", "Lcom/citibox/ble/data/exceptions/BleExceptions$NotConnectedException;", "Lcom/citibox/ble/data/exceptions/BleExceptions$UnknownException;", "Lcom/citibox/ble/data/exceptions/BleExceptions$UnmetRequirementException;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class BleExceptions extends RuntimeException {
    public final Throwable cause;
    public final String message;

    /* JADX INFO: compiled from: BleExceptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/citibox/ble/data/exceptions/BleExceptions$BleScanFailed;", "Lcom/citibox/ble/data/exceptions/BleExceptions;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "getMessage", "()Ljava/lang/String;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class BleScanFailed extends BleExceptions {
        public final Throwable cause;
        public final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BleScanFailed(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.cause = th;
        }

        public /* synthetic */ BleScanFailed(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : th);
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: BleExceptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/citibox/ble/data/exceptions/BleExceptions$BluetoothGenericException;", "Lcom/citibox/ble/data/exceptions/BleExceptions;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "getMessage", "()Ljava/lang/String;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class BluetoothGenericException extends BleExceptions {
        public final Throwable cause;
        public final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BluetoothGenericException(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.cause = th;
        }

        public /* synthetic */ BluetoothGenericException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : th);
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: BleExceptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/citibox/ble/data/exceptions/BleExceptions$GattRequestRejectedException;", "Lcom/citibox/ble/data/exceptions/BleExceptions;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "getMessage", "()Ljava/lang/String;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class GattRequestRejectedException extends BleExceptions {
        public final Throwable cause;
        public final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GattRequestRejectedException(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.cause = th;
        }

        public /* synthetic */ GattRequestRejectedException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : th);
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: BleExceptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/citibox/ble/data/exceptions/BleExceptions$GattStatusException;", "Lcom/citibox/ble/data/exceptions/BleExceptions;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "getMessage", "()Ljava/lang/String;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class GattStatusException extends BleExceptions {
        public final Throwable cause;
        public final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GattStatusException(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.cause = th;
        }

        public /* synthetic */ GattStatusException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : th);
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: BleExceptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/citibox/ble/data/exceptions/BleExceptions$NotConnectedException;", "Lcom/citibox/ble/data/exceptions/BleExceptions;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "getMessage", "()Ljava/lang/String;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class NotConnectedException extends BleExceptions {
        public final Throwable cause;
        public final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotConnectedException(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.cause = th;
        }

        public /* synthetic */ NotConnectedException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : th);
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: BleExceptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/citibox/ble/data/exceptions/BleExceptions$UnknownException;", "Lcom/citibox/ble/data/exceptions/BleExceptions;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "getMessage", "()Ljava/lang/String;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class UnknownException extends BleExceptions {
        public final Throwable cause;
        public final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnknownException(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.cause = th;
        }

        public /* synthetic */ UnknownException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : th);
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: compiled from: BleExceptions.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/citibox/ble/data/exceptions/BleExceptions$UnmetRequirementException;", "Lcom/citibox/ble/data/exceptions/BleExceptions;", "message", "", "cause", "", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getCause", "()Ljava/lang/Throwable;", "getMessage", "()Ljava/lang/String;", "android-ble_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class UnmetRequirementException extends BleExceptions {
        public final Throwable cause;
        public final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnmetRequirementException(String message, Throwable th) {
            super(message, th, null);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
            this.cause = th;
        }

        public /* synthetic */ UnmetRequirementException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : th);
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public Throwable getCause() {
            return this.cause;
        }

        @Override // com.citibox.ble.data.exceptions.BleExceptions, java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    public BleExceptions(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        super(str, th);
        this.message = str;
        this.cause = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }
}
