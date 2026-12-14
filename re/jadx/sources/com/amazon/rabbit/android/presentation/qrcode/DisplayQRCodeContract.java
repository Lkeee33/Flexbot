package com.amazon.rabbit.android.presentation.qrcode;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayQRCodeContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/qrcode/DisplayQRCodeContract;", "", "qrCodeAttributes", "Lcom/amazon/rabbit/android/presentation/qrcode/QRCodeAttributes;", "<init>", "(Lcom/amazon/rabbit/android/presentation/qrcode/QRCodeAttributes;)V", "getQrCodeAttributes$RabbitAndroidCommon_release", "()Lcom/amazon/rabbit/android/presentation/qrcode/QRCodeAttributes;", "component1", "component1$RabbitAndroidCommon_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayQRCodeContract {
    public static final int $stable = 8;
    private final QRCodeAttributes qrCodeAttributes;

    public DisplayQRCodeContract(QRCodeAttributes qrCodeAttributes) {
        Intrinsics.checkNotNullParameter(qrCodeAttributes, "qrCodeAttributes");
        this.qrCodeAttributes = qrCodeAttributes;
    }

    public static /* synthetic */ DisplayQRCodeContract copy$default(DisplayQRCodeContract displayQRCodeContract, QRCodeAttributes qRCodeAttributes, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            qRCodeAttributes = displayQRCodeContract.qrCodeAttributes;
        }
        return displayQRCodeContract.copy(qRCodeAttributes);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
    public final QRCodeAttributes getQrCodeAttributes() {
        return this.qrCodeAttributes;
    }

    public final DisplayQRCodeContract copy(QRCodeAttributes qrCodeAttributes) {
        Intrinsics.checkNotNullParameter(qrCodeAttributes, "qrCodeAttributes");
        return new DisplayQRCodeContract(qrCodeAttributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DisplayQRCodeContract) && Intrinsics.areEqual(this.qrCodeAttributes, ((DisplayQRCodeContract) other).qrCodeAttributes);
    }

    public final QRCodeAttributes getQrCodeAttributes$RabbitAndroidCommon_release() {
        return this.qrCodeAttributes;
    }

    public int hashCode() {
        return this.qrCodeAttributes.hashCode();
    }

    public String toString() {
        return "DisplayQRCodeContract(qrCodeAttributes=" + this.qrCodeAttributes + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
