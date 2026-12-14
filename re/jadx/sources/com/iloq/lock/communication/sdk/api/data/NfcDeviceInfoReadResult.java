package com.iloq.lock.communication.sdk.api.data;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceInfoReadResult;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "NotSupportedIloqDevice", "NotSupportedDevice", "ReadError", "Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceInfoReadResult$NotSupportedDevice;", "Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceInfoReadResult$NotSupportedIloqDevice;", "Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceInfoReadResult$ReadError;", "Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceInfoReadResult$Success;"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class NfcDeviceInfoReadResult {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceInfoReadResult$NotSupportedDevice;", "Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceInfoReadResult;", "<init>", "()V"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NotSupportedDevice extends NfcDeviceInfoReadResult {
        public static final NotSupportedDevice INSTANCE = new NotSupportedDevice();

        private NotSupportedDevice() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotSupportedDevice);
        }

        public final int hashCode() {
            return 58023322;
        }

        public final String toString() {
            return "NotSupportedDevice";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceInfoReadResult$NotSupportedIloqDevice;", "Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceInfoReadResult;", "<init>", "()V"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NotSupportedIloqDevice extends NfcDeviceInfoReadResult {
        public static final NotSupportedIloqDevice INSTANCE = new NotSupportedIloqDevice();

        private NotSupportedIloqDevice() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotSupportedIloqDevice);
        }

        public final int hashCode() {
            return -694034881;
        }

        public final String toString() {
            return "NotSupportedIloqDevice";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceInfoReadResult$ReadError;", "Lcom/iloq/lock/communication/sdk/api/data/NfcDeviceInfoReadResult;", "<init>", "()V"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReadError extends NfcDeviceInfoReadResult {
        public static final ReadError INSTANCE = new ReadError();

        private ReadError() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReadError);
        }

        public final int hashCode() {
            return 2071389097;
        }

        public final String toString() {
            return "ReadError";
        }
    }

    public static final class Success extends NfcDeviceInfoReadResult {
        public final NfcDeviceInfo info;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(NfcDeviceInfo nfcDeviceInfo) {
            super(0);
            Intrinsics.checkNotNullParameter(nfcDeviceInfo, "");
            this.info = nfcDeviceInfo;
        }

        public static Success copy$default(Success success, NfcDeviceInfo nfcDeviceInfo, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                nfcDeviceInfo = success.info;
            }
            success.getClass();
            Intrinsics.checkNotNullParameter(nfcDeviceInfo, "");
            return new Success(nfcDeviceInfo);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && Intrinsics.areEqual(this.info, ((Success) obj).info);
        }

        public final int hashCode() {
            return this.info.hashCode();
        }

        public final String toString() {
            return "Success(info=" + this.info + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private NfcDeviceInfoReadResult() {
    }

    public /* synthetic */ NfcDeviceInfoReadResult(int i2) {
        this();
    }
}
