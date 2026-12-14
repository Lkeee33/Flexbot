package com.amazon.rabbit.android.onroad.presentation.displayqrcode;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DisplayQRCodeContract.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u000e\u0010\u0010\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u000e\u0010\u0012\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0015J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/displayqrcode/DisplayQRCodeResources;", "", "title", "", "qrCodeQuantityTitle", "primaryButtonTitle", "secondaryButtonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle$RabbitAndroidOnRoad_release", "()Ljava/lang/String;", "getQrCodeQuantityTitle$RabbitAndroidOnRoad_release", "getPrimaryButtonTitle$RabbitAndroidOnRoad_release", "getSecondaryButtonTitle$RabbitAndroidOnRoad_release", "component1", "component1$RabbitAndroidOnRoad_release", "component2", "component2$RabbitAndroidOnRoad_release", "component3", "component3$RabbitAndroidOnRoad_release", "component4", "component4$RabbitAndroidOnRoad_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DisplayQRCodeResources {
    private final String primaryButtonTitle;
    private final String qrCodeQuantityTitle;
    private final String secondaryButtonTitle;
    private final String title;

    public DisplayQRCodeResources(String title, String qrCodeQuantityTitle, String primaryButtonTitle, String str) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(qrCodeQuantityTitle, "qrCodeQuantityTitle");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        this.title = title;
        this.qrCodeQuantityTitle = qrCodeQuantityTitle;
        this.primaryButtonTitle = primaryButtonTitle;
        this.secondaryButtonTitle = str;
    }

    public /* synthetic */ DisplayQRCodeResources(String str, String str2, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ DisplayQRCodeResources copy$default(DisplayQRCodeResources displayQRCodeResources, String str, String str2, String str3, String str4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = displayQRCodeResources.title;
        }
        if ((i2 & 2) != 0) {
            str2 = displayQRCodeResources.qrCodeQuantityTitle;
        }
        if ((i2 & 4) != 0) {
            str3 = displayQRCodeResources.primaryButtonTitle;
        }
        if ((i2 & 8) != 0) {
            str4 = displayQRCodeResources.secondaryButtonTitle;
        }
        return displayQRCodeResources.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getQrCodeQuantityTitle() {
        return this.qrCodeQuantityTitle;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getPrimaryButtonTitle() {
        return this.primaryButtonTitle;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidOnRoad_release, reason: from getter */
    public final String getSecondaryButtonTitle() {
        return this.secondaryButtonTitle;
    }

    public final DisplayQRCodeResources copy(String title, String qrCodeQuantityTitle, String primaryButtonTitle, String secondaryButtonTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(qrCodeQuantityTitle, "qrCodeQuantityTitle");
        Intrinsics.checkNotNullParameter(primaryButtonTitle, "primaryButtonTitle");
        return new DisplayQRCodeResources(title, qrCodeQuantityTitle, primaryButtonTitle, secondaryButtonTitle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DisplayQRCodeResources)) {
            return false;
        }
        DisplayQRCodeResources displayQRCodeResources = (DisplayQRCodeResources) other;
        return Intrinsics.areEqual(this.title, displayQRCodeResources.title) && Intrinsics.areEqual(this.qrCodeQuantityTitle, displayQRCodeResources.qrCodeQuantityTitle) && Intrinsics.areEqual(this.primaryButtonTitle, displayQRCodeResources.primaryButtonTitle) && Intrinsics.areEqual(this.secondaryButtonTitle, displayQRCodeResources.secondaryButtonTitle);
    }

    public final String getPrimaryButtonTitle$RabbitAndroidOnRoad_release() {
        return this.primaryButtonTitle;
    }

    public final String getQrCodeQuantityTitle$RabbitAndroidOnRoad_release() {
        return this.qrCodeQuantityTitle;
    }

    public final String getSecondaryButtonTitle$RabbitAndroidOnRoad_release() {
        return this.secondaryButtonTitle;
    }

    public final String getTitle$RabbitAndroidOnRoad_release() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.qrCodeQuantityTitle), 31, this.primaryButtonTitle);
        String str = this.secondaryButtonTitle;
        return iM + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.title;
        String str2 = this.qrCodeQuantityTitle;
        return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("DisplayQRCodeResources(title=", str, ", qrCodeQuantityTitle=", str2, ", primaryButtonTitle="), this.primaryButtonTitle, ", secondaryButtonTitle=", this.secondaryButtonTitle, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
