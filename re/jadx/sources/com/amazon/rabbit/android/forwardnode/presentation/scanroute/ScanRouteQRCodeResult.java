package com.amazon.rabbit.android.forwardnode.presentation.scanroute;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanRouteQRCodeContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0005HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeResult;", "", "status", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeStatus;", "value", "", "<init>", "(Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeStatus;Ljava/lang/String;)V", "getStatus$RabbitForwardNode_Kotlin_release", "()Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeStatus;", "getValue$RabbitForwardNode_Kotlin_release", "()Ljava/lang/String;", "component1", "component1$RabbitForwardNode_Kotlin_release", "component2", "component2$RabbitForwardNode_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanRouteQRCodeResult {
    private final ScanRouteQRCodeStatus status;
    private final String value;

    public ScanRouteQRCodeResult(ScanRouteQRCodeStatus status, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.value = str;
    }

    public /* synthetic */ ScanRouteQRCodeResult(ScanRouteQRCodeStatus scanRouteQRCodeStatus, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(scanRouteQRCodeStatus, (i2 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ ScanRouteQRCodeResult copy$default(ScanRouteQRCodeResult scanRouteQRCodeResult, ScanRouteQRCodeStatus scanRouteQRCodeStatus, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scanRouteQRCodeStatus = scanRouteQRCodeResult.status;
        }
        if ((i2 & 2) != 0) {
            str = scanRouteQRCodeResult.value;
        }
        return scanRouteQRCodeResult.copy(scanRouteQRCodeStatus, str);
    }

    /* JADX INFO: renamed from: component1$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final ScanRouteQRCodeStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final ScanRouteQRCodeResult copy(ScanRouteQRCodeStatus status, String value) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ScanRouteQRCodeResult(status, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanRouteQRCodeResult)) {
            return false;
        }
        ScanRouteQRCodeResult scanRouteQRCodeResult = (ScanRouteQRCodeResult) other;
        return this.status == scanRouteQRCodeResult.status && Intrinsics.areEqual(this.value, scanRouteQRCodeResult.value);
    }

    public final ScanRouteQRCodeStatus getStatus$RabbitForwardNode_Kotlin_release() {
        return this.status;
    }

    public final String getValue$RabbitForwardNode_Kotlin_release() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.status.hashCode() * 31;
        String str = this.value;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ScanRouteQRCodeResult(status=" + this.status + ", value=" + this.value + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
