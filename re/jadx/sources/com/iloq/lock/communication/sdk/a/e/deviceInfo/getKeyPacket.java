package com.iloq.lock.communication.sdk.a.e.deviceInfo;

import android.nfc.NdefMessage;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes15.dex */
public interface getKeyPacket {

    public static final class IloqLockCommunicationSdkApi implements getKeyPacket {
        public final NdefMessage openLock;

        public IloqLockCommunicationSdkApi(NdefMessage ndefMessage) {
            Intrinsics.checkNotNullParameter(ndefMessage, "");
            this.openLock = ndefMessage;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof IloqLockCommunicationSdkApi) && Intrinsics.areEqual(this.openLock, ((IloqLockCommunicationSdkApi) obj).openLock);
        }

        public final int hashCode() {
            return this.openLock.hashCode();
        }

        public final String toString() {
            return "Success(message=" + this.openLock + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    public static final class getNfcDeviceType implements getKeyPacket {
        public final Exception openLock;

        public getNfcDeviceType(Exception exc) {
            Intrinsics.checkNotNullParameter(exc, "");
            this.openLock = exc;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof getNfcDeviceType) && Intrinsics.areEqual(this.openLock, ((getNfcDeviceType) obj).openLock);
        }

        public final int hashCode() {
            return this.openLock.hashCode();
        }

        public final String toString() {
            return "Error(error=" + this.openLock + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/e/c/getKeyPacket$openLock;", "Lcom/iloq/lock/communication/sdk/a/e/c/getKeyPacket;", "<init>", "()V"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class openLock implements getKeyPacket {
        public static final openLock INSTANCE = new openLock();

        private openLock() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof openLock);
        }

        public final int hashCode() {
            return -939459396;
        }

        public final String toString() {
            return "openLock";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/iloq/lock/communication/sdk/a/e/c/getKeyPacket$readNfcDeviceInfo;", "Lcom/iloq/lock/communication/sdk/a/e/c/getKeyPacket;", "<init>", "()V"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class readNfcDeviceInfo implements getKeyPacket {
        public static final readNfcDeviceInfo INSTANCE = new readNfcDeviceInfo();

        private readNfcDeviceInfo() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof readNfcDeviceInfo);
        }

        public final int hashCode() {
            return 391359634;
        }

        public final String toString() {
            return "readNfcDeviceInfo";
        }
    }
}
