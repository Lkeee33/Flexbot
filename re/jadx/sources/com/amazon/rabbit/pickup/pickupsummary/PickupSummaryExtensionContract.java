package com.amazon.rabbit.pickup.pickupsummary;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupSummaryExtensionContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JK\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0014\u0010&\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0005HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0015\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0018R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006*"}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryExtensionContract;", "", "isCartScanEnabled", "", "routeId", "", "totalCarts", "", "totalBags", "totalOverflowPackages", "stagingAreas", "", "Lcom/amazon/rabbit/pickup/pickupsummary/StagingArea;", "<init>", "(ZLjava/lang/String;IIILjava/util/Collection;)V", "()Z", "setCartScanEnabled", "(Z)V", "getRouteId", "()Ljava/lang/String;", "getTotalCarts", "()I", "getTotalBags", "setTotalBags", "(I)V", "getTotalOverflowPackages", "setTotalOverflowPackages", "getStagingAreas", "()Ljava/util/Collection;", "setStagingAreas", "(Ljava/util/Collection;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupSummaryExtensionContract {
    private boolean isCartScanEnabled;
    private final String routeId;
    private Collection<StagingArea> stagingAreas;
    private int totalBags;
    private final int totalCarts;
    private int totalOverflowPackages;

    public PickupSummaryExtensionContract(boolean z2, String routeId, int i2, int i3, int i4, Collection<StagingArea> stagingAreas) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(stagingAreas, "stagingAreas");
        this.isCartScanEnabled = z2;
        this.routeId = routeId;
        this.totalCarts = i2;
        this.totalBags = i3;
        this.totalOverflowPackages = i4;
        this.stagingAreas = stagingAreas;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickupSummaryExtensionContract copy$default(PickupSummaryExtensionContract pickupSummaryExtensionContract, boolean z2, String str, int i2, int i3, int i4, Collection collection, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = pickupSummaryExtensionContract.isCartScanEnabled;
        }
        if ((i5 & 2) != 0) {
            str = pickupSummaryExtensionContract.routeId;
        }
        if ((i5 & 4) != 0) {
            i2 = pickupSummaryExtensionContract.totalCarts;
        }
        if ((i5 & 8) != 0) {
            i3 = pickupSummaryExtensionContract.totalBags;
        }
        if ((i5 & 16) != 0) {
            i4 = pickupSummaryExtensionContract.totalOverflowPackages;
        }
        if ((i5 & 32) != 0) {
            collection = pickupSummaryExtensionContract.stagingAreas;
        }
        int i6 = i4;
        Collection collection2 = collection;
        return pickupSummaryExtensionContract.copy(z2, str, i2, i3, i6, collection2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsCartScanEnabled() {
        return this.isCartScanEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalCarts() {
        return this.totalCarts;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTotalBags() {
        return this.totalBags;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTotalOverflowPackages() {
        return this.totalOverflowPackages;
    }

    public final Collection<StagingArea> component6() {
        return this.stagingAreas;
    }

    public final PickupSummaryExtensionContract copy(boolean isCartScanEnabled, String routeId, int totalCarts, int totalBags, int totalOverflowPackages, Collection<StagingArea> stagingAreas) {
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        Intrinsics.checkNotNullParameter(stagingAreas, "stagingAreas");
        return new PickupSummaryExtensionContract(isCartScanEnabled, routeId, totalCarts, totalBags, totalOverflowPackages, stagingAreas);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupSummaryExtensionContract)) {
            return false;
        }
        PickupSummaryExtensionContract pickupSummaryExtensionContract = (PickupSummaryExtensionContract) other;
        return this.isCartScanEnabled == pickupSummaryExtensionContract.isCartScanEnabled && Intrinsics.areEqual(this.routeId, pickupSummaryExtensionContract.routeId) && this.totalCarts == pickupSummaryExtensionContract.totalCarts && this.totalBags == pickupSummaryExtensionContract.totalBags && this.totalOverflowPackages == pickupSummaryExtensionContract.totalOverflowPackages && Intrinsics.areEqual(this.stagingAreas, pickupSummaryExtensionContract.stagingAreas);
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final Collection<StagingArea> getStagingAreas() {
        return this.stagingAreas;
    }

    public final int getTotalBags() {
        return this.totalBags;
    }

    public final int getTotalCarts() {
        return this.totalCarts;
    }

    public final int getTotalOverflowPackages() {
        return this.totalOverflowPackages;
    }

    public int hashCode() {
        return this.stagingAreas.hashCode() + F$$ExternalSyntheticOutline0.m(this.totalOverflowPackages, F$$ExternalSyntheticOutline0.m(this.totalBags, F$$ExternalSyntheticOutline0.m(this.totalCarts, c$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isCartScanEnabled) * 31, 31, this.routeId), 31), 31), 31);
    }

    public final boolean isCartScanEnabled() {
        return this.isCartScanEnabled;
    }

    public final void setCartScanEnabled(boolean z2) {
        this.isCartScanEnabled = z2;
    }

    public final void setStagingAreas(Collection<StagingArea> collection) {
        Intrinsics.checkNotNullParameter(collection, "<set-?>");
        this.stagingAreas = collection;
    }

    public final void setTotalBags(int i2) {
        this.totalBags = i2;
    }

    public final void setTotalOverflowPackages(int i2) {
        this.totalOverflowPackages = i2;
    }

    public String toString() {
        boolean z2 = this.isCartScanEnabled;
        String str = this.routeId;
        int i2 = this.totalCarts;
        int i3 = this.totalBags;
        int i4 = this.totalOverflowPackages;
        Collection<StagingArea> collection = this.stagingAreas;
        StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("PickupSummaryExtensionContract(isCartScanEnabled=", ", routeId=", str, ", totalCarts=", z2);
        MetricSchema$$ExternalSyntheticOutline1.m(i2, i3, ", totalBags=", ", totalOverflowPackages=", sbM);
        sbM.append(i4);
        sbM.append(", stagingAreas=");
        sbM.append(collection);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
