package com.amazon.rabbit.android.forwardnode.presentation.scanroute;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.shared.ValidationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanRouteQRCodeContract.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÀ\u0003¢\u0006\u0002\b\u000fJ\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeAlertBanner;", "", "bannerType", "Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeAlertBannerType;", "scanFeedback", "Lcom/amazon/rabbit/android/shared/ValidationType;", "<init>", "(Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeAlertBannerType;Lcom/amazon/rabbit/android/shared/ValidationType;)V", "getBannerType$RabbitForwardNode_Kotlin_release", "()Lcom/amazon/rabbit/android/forwardnode/presentation/scanroute/ScanRouteQRCodeAlertBannerType;", "getScanFeedback$RabbitForwardNode_Kotlin_release", "()Lcom/amazon/rabbit/android/shared/ValidationType;", "component1", "component1$RabbitForwardNode_Kotlin_release", "component2", "component2$RabbitForwardNode_Kotlin_release", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanRouteQRCodeAlertBanner {
    private final ScanRouteQRCodeAlertBannerType bannerType;
    private final ValidationType scanFeedback;

    public ScanRouteQRCodeAlertBanner(ScanRouteQRCodeAlertBannerType bannerType, ValidationType validationType) {
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        this.bannerType = bannerType;
        this.scanFeedback = validationType;
    }

    public static /* synthetic */ ScanRouteQRCodeAlertBanner copy$default(ScanRouteQRCodeAlertBanner scanRouteQRCodeAlertBanner, ScanRouteQRCodeAlertBannerType scanRouteQRCodeAlertBannerType, ValidationType validationType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            scanRouteQRCodeAlertBannerType = scanRouteQRCodeAlertBanner.bannerType;
        }
        if ((i2 & 2) != 0) {
            validationType = scanRouteQRCodeAlertBanner.scanFeedback;
        }
        return scanRouteQRCodeAlertBanner.copy(scanRouteQRCodeAlertBannerType, validationType);
    }

    /* JADX INFO: renamed from: component1$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final ScanRouteQRCodeAlertBannerType getBannerType() {
        return this.bannerType;
    }

    /* JADX INFO: renamed from: component2$RabbitForwardNode_Kotlin_release, reason: from getter */
    public final ValidationType getScanFeedback() {
        return this.scanFeedback;
    }

    public final ScanRouteQRCodeAlertBanner copy(ScanRouteQRCodeAlertBannerType bannerType, ValidationType scanFeedback) {
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        return new ScanRouteQRCodeAlertBanner(bannerType, scanFeedback);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanRouteQRCodeAlertBanner)) {
            return false;
        }
        ScanRouteQRCodeAlertBanner scanRouteQRCodeAlertBanner = (ScanRouteQRCodeAlertBanner) other;
        return this.bannerType == scanRouteQRCodeAlertBanner.bannerType && this.scanFeedback == scanRouteQRCodeAlertBanner.scanFeedback;
    }

    public final ScanRouteQRCodeAlertBannerType getBannerType$RabbitForwardNode_Kotlin_release() {
        return this.bannerType;
    }

    public final ValidationType getScanFeedback$RabbitForwardNode_Kotlin_release() {
        return this.scanFeedback;
    }

    public int hashCode() {
        int iHashCode = this.bannerType.hashCode() * 31;
        ValidationType validationType = this.scanFeedback;
        return iHashCode + (validationType == null ? 0 : validationType.hashCode());
    }

    public String toString() {
        return "ScanRouteQRCodeAlertBanner(bannerType=" + this.bannerType + ", scanFeedback=" + this.scanFeedback + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
