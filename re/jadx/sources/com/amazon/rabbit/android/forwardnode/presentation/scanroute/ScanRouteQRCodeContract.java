package com.amazon.rabbit.android.forwardnode.presentation.scanroute;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.facebook.common.util.UriUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanRouteQRCodeContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeContract;", "", UriUtil.LOCAL_RESOURCE_SCHEME, "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeResources;", "alertBanner", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeAlertBanner;", "<init>", "(Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeResources;Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeAlertBanner;)V", "getRes$RabbitForwardNode_Kotlin_release", "()Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeResources;", "getAlertBanner$RabbitForwardNode_Kotlin_release", "()Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeAlertBanner;", "component1", "component1$RabbitForwardNode_Kotlin_release", "component2", "component2$RabbitForwardNode_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanRouteQRCodeContract {
    private final ScanRouteQRCodeAlertBanner alertBanner;
    private final ScanRouteQRCodeResources res;

    public ScanRouteQRCodeContract(ScanRouteQRCodeResources res, ScanRouteQRCodeAlertBanner scanRouteQRCodeAlertBanner) {
        Intrinsics.checkNotNullParameter(res, "res");
        this.res = res;
        this.alertBanner = scanRouteQRCodeAlertBanner;
    }

    public /* synthetic */ ScanRouteQRCodeContract(ScanRouteQRCodeResources scanRouteQRCodeResources, ScanRouteQRCodeAlertBanner scanRouteQRCodeAlertBanner, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(scanRouteQRCodeResources, (i2 & 2) != 0 ? null : scanRouteQRCodeAlertBanner);
    }

    public static /* synthetic */ ScanRouteQRCodeContract copy$default(ScanRouteQRCodeContract scanRouteQRCodeContract, ScanRouteQRCodeResources scanRouteQRCodeResources, ScanRouteQRCodeAlertBanner scanRouteQRCodeAlertBanner, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scanRouteQRCodeResources = scanRouteQRCodeContract.res;
        }
        if ((i2 & 2) != 0) {
            scanRouteQRCodeAlertBanner = scanRouteQRCodeContract.alertBanner;
        }
        return scanRouteQRCodeContract.copy(scanRouteQRCodeResources, scanRouteQRCodeAlertBanner);
    }

    /* JADX INFO: renamed from: component1$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final ScanRouteQRCodeResources getRes() {
        return this.res;
    }

    /* JADX INFO: renamed from: component2$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final ScanRouteQRCodeAlertBanner getAlertBanner() {
        return this.alertBanner;
    }

    public final ScanRouteQRCodeContract copy(ScanRouteQRCodeResources res, ScanRouteQRCodeAlertBanner alertBanner) {
        Intrinsics.checkNotNullParameter(res, "res");
        return new ScanRouteQRCodeContract(res, alertBanner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanRouteQRCodeContract)) {
            return false;
        }
        ScanRouteQRCodeContract scanRouteQRCodeContract = (ScanRouteQRCodeContract) other;
        return Intrinsics.areEqual(this.res, scanRouteQRCodeContract.res) && Intrinsics.areEqual(this.alertBanner, scanRouteQRCodeContract.alertBanner);
    }

    public final ScanRouteQRCodeAlertBanner getAlertBanner$RabbitForwardNode_Kotlin_release() {
        return this.alertBanner;
    }

    public final ScanRouteQRCodeResources getRes$RabbitForwardNode_Kotlin_release() {
        return this.res;
    }

    public int hashCode() {
        int iHashCode = this.res.hashCode() * 31;
        ScanRouteQRCodeAlertBanner scanRouteQRCodeAlertBanner = this.alertBanner;
        return iHashCode + (scanRouteQRCodeAlertBanner == null ? 0 : scanRouteQRCodeAlertBanner.hashCode());
    }

    public String toString() {
        return "ScanRouteQRCodeContract(res=" + this.res + ", alertBanner=" + this.alertBanner + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
