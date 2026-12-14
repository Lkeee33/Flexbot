package com.amazon.rabbit.android.onroad.presentation.shipperpickupsummary;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipperPickupSummaryInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016Jh\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010#J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\bHÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0016¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/onroad/presentation/shipperpickupsummary/ShipperPickupSummaryViewState;", "", "title", "", "notificationInfoText", "shipperNameText", "shipperAddressText", "numPackagesScannedTotal", "", "numPackagesScannedPresent", "numPackagesScannedFuture", "numPackagesUnpickupable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getTitle", "()Ljava/lang/String;", "getNotificationInfoText", "getShipperNameText", "getShipperAddressText", "getNumPackagesScannedTotal", "()I", "getNumPackagesScannedPresent", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNumPackagesScannedFuture", "getNumPackagesUnpickupable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/onroad/presentation/shipperpickupsummary/ShipperPickupSummaryViewState;", "equals", "", "other", "hashCode", "toString", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShipperPickupSummaryViewState {
    private final String notificationInfoText;
    private final Integer numPackagesScannedFuture;
    private final Integer numPackagesScannedPresent;
    private final int numPackagesScannedTotal;
    private final Integer numPackagesUnpickupable;
    private final String shipperAddressText;
    private final String shipperNameText;
    private final String title;

    public ShipperPickupSummaryViewState(String title, String notificationInfoText, String str, String str2, int i2, Integer num, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(notificationInfoText, "notificationInfoText");
        this.title = title;
        this.notificationInfoText = notificationInfoText;
        this.shipperNameText = str;
        this.shipperAddressText = str2;
        this.numPackagesScannedTotal = i2;
        this.numPackagesScannedPresent = num;
        this.numPackagesScannedFuture = num2;
        this.numPackagesUnpickupable = num3;
    }

    public /* synthetic */ ShipperPickupSummaryViewState(String str, String str2, String str3, String str4, int i2, Integer num, Integer num2, Integer num3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? null : str4, (i3 & 16) != 0 ? 0 : i2, (i3 & 32) != 0 ? null : num, (i3 & 64) != 0 ? null : num2, (i3 & 128) != 0 ? null : num3);
    }

    public static /* synthetic */ ShipperPickupSummaryViewState copy$default(ShipperPickupSummaryViewState shipperPickupSummaryViewState, String str, String str2, String str3, String str4, int i2, Integer num, Integer num2, Integer num3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = shipperPickupSummaryViewState.title;
        }
        if ((i3 & 2) != 0) {
            str2 = shipperPickupSummaryViewState.notificationInfoText;
        }
        if ((i3 & 4) != 0) {
            str3 = shipperPickupSummaryViewState.shipperNameText;
        }
        if ((i3 & 8) != 0) {
            str4 = shipperPickupSummaryViewState.shipperAddressText;
        }
        if ((i3 & 16) != 0) {
            i2 = shipperPickupSummaryViewState.numPackagesScannedTotal;
        }
        if ((i3 & 32) != 0) {
            num = shipperPickupSummaryViewState.numPackagesScannedPresent;
        }
        if ((i3 & 64) != 0) {
            num2 = shipperPickupSummaryViewState.numPackagesScannedFuture;
        }
        if ((i3 & 128) != 0) {
            num3 = shipperPickupSummaryViewState.numPackagesUnpickupable;
        }
        Integer num4 = num2;
        Integer num5 = num3;
        int i4 = i2;
        Integer num6 = num;
        return shipperPickupSummaryViewState.copy(str, str2, str3, str4, i4, num6, num4, num5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNotificationInfoText() {
        return this.notificationInfoText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShipperNameText() {
        return this.shipperNameText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getShipperAddressText() {
        return this.shipperAddressText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getNumPackagesScannedTotal() {
        return this.numPackagesScannedTotal;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getNumPackagesScannedPresent() {
        return this.numPackagesScannedPresent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getNumPackagesScannedFuture() {
        return this.numPackagesScannedFuture;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getNumPackagesUnpickupable() {
        return this.numPackagesUnpickupable;
    }

    public final ShipperPickupSummaryViewState copy(String title, String notificationInfoText, String shipperNameText, String shipperAddressText, int numPackagesScannedTotal, Integer numPackagesScannedPresent, Integer numPackagesScannedFuture, Integer numPackagesUnpickupable) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(notificationInfoText, "notificationInfoText");
        return new ShipperPickupSummaryViewState(title, notificationInfoText, shipperNameText, shipperAddressText, numPackagesScannedTotal, numPackagesScannedPresent, numPackagesScannedFuture, numPackagesUnpickupable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShipperPickupSummaryViewState)) {
            return false;
        }
        ShipperPickupSummaryViewState shipperPickupSummaryViewState = (ShipperPickupSummaryViewState) other;
        return Intrinsics.areEqual(this.title, shipperPickupSummaryViewState.title) && Intrinsics.areEqual(this.notificationInfoText, shipperPickupSummaryViewState.notificationInfoText) && Intrinsics.areEqual(this.shipperNameText, shipperPickupSummaryViewState.shipperNameText) && Intrinsics.areEqual(this.shipperAddressText, shipperPickupSummaryViewState.shipperAddressText) && this.numPackagesScannedTotal == shipperPickupSummaryViewState.numPackagesScannedTotal && Intrinsics.areEqual(this.numPackagesScannedPresent, shipperPickupSummaryViewState.numPackagesScannedPresent) && Intrinsics.areEqual(this.numPackagesScannedFuture, shipperPickupSummaryViewState.numPackagesScannedFuture) && Intrinsics.areEqual(this.numPackagesUnpickupable, shipperPickupSummaryViewState.numPackagesUnpickupable);
    }

    public final String getNotificationInfoText() {
        return this.notificationInfoText;
    }

    public final Integer getNumPackagesScannedFuture() {
        return this.numPackagesScannedFuture;
    }

    public final Integer getNumPackagesScannedPresent() {
        return this.numPackagesScannedPresent;
    }

    public final int getNumPackagesScannedTotal() {
        return this.numPackagesScannedTotal;
    }

    public final Integer getNumPackagesUnpickupable() {
        return this.numPackagesUnpickupable;
    }

    public final String getShipperAddressText() {
        return this.shipperAddressText;
    }

    public final String getShipperNameText() {
        return this.shipperNameText;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.title.hashCode() * 31, 31, this.notificationInfoText);
        String str = this.shipperNameText;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shipperAddressText;
        int iM2 = F$$ExternalSyntheticOutline0.m(this.numPackagesScannedTotal, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        Integer num = this.numPackagesScannedPresent;
        int iHashCode2 = (iM2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.numPackagesScannedFuture;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.numPackagesUnpickupable;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.notificationInfoText;
        String str3 = this.shipperNameText;
        String str4 = this.shipperAddressText;
        int i2 = this.numPackagesScannedTotal;
        Integer num = this.numPackagesScannedPresent;
        Integer num2 = this.numPackagesScannedFuture;
        Integer num3 = this.numPackagesUnpickupable;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ShipperPickupSummaryViewState(title=", str, ", notificationInfoText=", str2, ", shipperNameText=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", shipperAddressText=", str4, ", numPackagesScannedTotal=");
        sbM.append(i2);
        sbM.append(", numPackagesScannedPresent=");
        sbM.append(num);
        sbM.append(", numPackagesScannedFuture=");
        sbM.append(num2);
        sbM.append(", numPackagesUnpickupable=");
        sbM.append(num3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
