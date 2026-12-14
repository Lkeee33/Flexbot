package com.amazon.rabbit.android.payment.ezetap;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EzetapDataClass.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/payment/ezetap/PrepareDeviceErrorData;", "", "error", "Lcom/amazon/rabbit/android/payment/ezetap/PrepareDeviceError;", "status", "", "<init>", "(Lcom/amazon/rabbit/android/payment/ezetap/PrepareDeviceError;Ljava/lang/String;)V", "getError", "()Lcom/amazon/rabbit/android/payment/ezetap/PrepareDeviceError;", "getStatus", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "MposProvider_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PrepareDeviceErrorData {
    private final PrepareDeviceError error;
    private final String status;

    public PrepareDeviceErrorData(PrepareDeviceError error, String status) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(status, "status");
        this.error = error;
        this.status = status;
    }

    public static /* synthetic */ PrepareDeviceErrorData copy$default(PrepareDeviceErrorData prepareDeviceErrorData, PrepareDeviceError prepareDeviceError, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            prepareDeviceError = prepareDeviceErrorData.error;
        }
        if ((i2 & 2) != 0) {
            str = prepareDeviceErrorData.status;
        }
        return prepareDeviceErrorData.copy(prepareDeviceError, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PrepareDeviceError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final PrepareDeviceErrorData copy(PrepareDeviceError error, String status) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(status, "status");
        return new PrepareDeviceErrorData(error, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrepareDeviceErrorData)) {
            return false;
        }
        PrepareDeviceErrorData prepareDeviceErrorData = (PrepareDeviceErrorData) other;
        return Intrinsics.areEqual(this.error, prepareDeviceErrorData.error) && Intrinsics.areEqual(this.status, prepareDeviceErrorData.status);
    }

    public final PrepareDeviceError getError() {
        return this.error;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.status.hashCode() + (this.error.hashCode() * 31);
    }

    public String toString() {
        return "PrepareDeviceErrorData(error=" + this.error + ", status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
