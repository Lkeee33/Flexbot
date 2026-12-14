package com.amazon.rabbit.pickup.pickupsummary;

import a.B$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupSummaryContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00124\u0010\b\u001a0\u0012(\u0012&\u0012\b\u0012\u00060\u0003j\u0002`\u000b\u0012\u0018\u0012\u0016\u0012\b\u0012\u00060\u0003j\u0002`\r\u0012\u0004\u0012\u00020\u000e0\fj\u0002`\u000f0\n0\tj\u0002`\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J7\u0010,\u001a0\u0012(\u0012&\u0012\b\u0012\u00060\u0003j\u0002`\u000b\u0012\u0018\u0012\u0016\u0012\b\u0012\u00060\u0003j\u0002`\r\u0012\u0004\u0012\u00020\u000e0\fj\u0002`\u000f0\n0\tj\u0002`\u0010HÆ\u0003J\t\u0010-\u001a\u00020\u0012HÆ\u0003J\t\u0010.\u001a\u00020\u0012HÆ\u0003J}\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u000526\b\u0002\u0010\b\u001a0\u0012(\u0012&\u0012\b\u0012\u00060\u0003j\u0002`\u000b\u0012\u0018\u0012\u0016\u0012\b\u0012\u00060\u0003j\u0002`\r\u0012\u0004\u0012\u00020\u000e0\fj\u0002`\u000f0\n0\tj\u0002`\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0012HÆ\u0001J\u0014\u00100\u001a\u00020\u00122\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00102\u001a\u00020\u0005HÖ\u0081\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0019\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001cRH\u0010\b\u001a0\u0012(\u0012&\u0012\b\u0012\u00060\u0003j\u0002`\u000b\u0012\u0018\u0012\u0016\u0012\b\u0012\u00060\u0003j\u0002`\r\u0012\u0004\u0012\u00020\u000e0\fj\u0002`\u000f0\n0\tj\u0002`\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0013\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%¨\u00064"}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/PickupSummaryContract;", "", "routeNumber", "", "numCarts", "", "numBags", "numOverflowPackages", "stagingAreas", "", "Lkotlin/Pair;", "Lcom/amazon/rabbit/pickup/pickupsummary/StagingLocation;", "Ljava/util/LinkedHashMap;", "Lcom/amazon/rabbit/pickup/pickupsummary/CartName;", "Lcom/amazon/rabbit/pickup/pickupsummary/StagingAreaCart;", "Lcom/amazon/rabbit/pickup/pickupsummary/StagingAreaCartList;", "Lcom/amazon/rabbit/pickup/pickupsummary/StagingAreas;", "isCartScanEnabled", "", "showMissingCartHelpBanner", "<init>", "(Ljava/lang/String;IIILjava/util/List;ZZ)V", "getRouteNumber", "()Ljava/lang/String;", "getNumCarts", "()I", "getNumBags", "setNumBags", "(I)V", "getNumOverflowPackages", "setNumOverflowPackages", "getStagingAreas", "()Ljava/util/List;", "setStagingAreas", "(Ljava/util/List;)V", "()Z", "setCartScanEnabled", "(Z)V", "getShowMissingCartHelpBanner", "setShowMissingCartHelpBanner", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupSummaryContract {
    private boolean isCartScanEnabled;
    private int numBags;
    private final int numCarts;
    private int numOverflowPackages;
    private final String routeNumber;
    private boolean showMissingCartHelpBanner;
    private List<Pair<String, LinkedHashMap<String, StagingAreaCart>>> stagingAreas;

    public PickupSummaryContract(String routeNumber, int i2, int i3, int i4, List<Pair<String, LinkedHashMap<String, StagingAreaCart>>> stagingAreas, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(routeNumber, "routeNumber");
        Intrinsics.checkNotNullParameter(stagingAreas, "stagingAreas");
        this.routeNumber = routeNumber;
        this.numCarts = i2;
        this.numBags = i3;
        this.numOverflowPackages = i4;
        this.stagingAreas = stagingAreas;
        this.isCartScanEnabled = z2;
        this.showMissingCartHelpBanner = z3;
    }

    public /* synthetic */ PickupSummaryContract(String str, int i2, int i3, int i4, List list, boolean z2, boolean z3, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, i3, i4, list, z2, (i5 & 64) != 0 ? false : z3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickupSummaryContract copy$default(PickupSummaryContract pickupSummaryContract, String str, int i2, int i3, int i4, List list, boolean z2, boolean z3, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = pickupSummaryContract.routeNumber;
        }
        if ((i5 & 2) != 0) {
            i2 = pickupSummaryContract.numCarts;
        }
        if ((i5 & 4) != 0) {
            i3 = pickupSummaryContract.numBags;
        }
        if ((i5 & 8) != 0) {
            i4 = pickupSummaryContract.numOverflowPackages;
        }
        if ((i5 & 16) != 0) {
            list = pickupSummaryContract.stagingAreas;
        }
        if ((i5 & 32) != 0) {
            z2 = pickupSummaryContract.isCartScanEnabled;
        }
        if ((i5 & 64) != 0) {
            z3 = pickupSummaryContract.showMissingCartHelpBanner;
        }
        boolean z4 = z2;
        boolean z5 = z3;
        List list2 = list;
        int i6 = i3;
        return pickupSummaryContract.copy(str, i2, i6, i4, list2, z4, z5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRouteNumber() {
        return this.routeNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNumCarts() {
        return this.numCarts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNumBags() {
        return this.numBags;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNumOverflowPackages() {
        return this.numOverflowPackages;
    }

    public final List<Pair<String, LinkedHashMap<String, StagingAreaCart>>> component5() {
        return this.stagingAreas;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsCartScanEnabled() {
        return this.isCartScanEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getShowMissingCartHelpBanner() {
        return this.showMissingCartHelpBanner;
    }

    public final PickupSummaryContract copy(String routeNumber, int numCarts, int numBags, int numOverflowPackages, List<Pair<String, LinkedHashMap<String, StagingAreaCart>>> stagingAreas, boolean isCartScanEnabled, boolean showMissingCartHelpBanner) {
        Intrinsics.checkNotNullParameter(routeNumber, "routeNumber");
        Intrinsics.checkNotNullParameter(stagingAreas, "stagingAreas");
        return new PickupSummaryContract(routeNumber, numCarts, numBags, numOverflowPackages, stagingAreas, isCartScanEnabled, showMissingCartHelpBanner);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupSummaryContract)) {
            return false;
        }
        PickupSummaryContract pickupSummaryContract = (PickupSummaryContract) other;
        return Intrinsics.areEqual(this.routeNumber, pickupSummaryContract.routeNumber) && this.numCarts == pickupSummaryContract.numCarts && this.numBags == pickupSummaryContract.numBags && this.numOverflowPackages == pickupSummaryContract.numOverflowPackages && Intrinsics.areEqual(this.stagingAreas, pickupSummaryContract.stagingAreas) && this.isCartScanEnabled == pickupSummaryContract.isCartScanEnabled && this.showMissingCartHelpBanner == pickupSummaryContract.showMissingCartHelpBanner;
    }

    public final int getNumBags() {
        return this.numBags;
    }

    public final int getNumCarts() {
        return this.numCarts;
    }

    public final int getNumOverflowPackages() {
        return this.numOverflowPackages;
    }

    public final String getRouteNumber() {
        return this.routeNumber;
    }

    public final boolean getShowMissingCartHelpBanner() {
        return this.showMissingCartHelpBanner;
    }

    public final List<Pair<String, LinkedHashMap<String, StagingAreaCart>>> getStagingAreas() {
        return this.stagingAreas;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showMissingCartHelpBanner) + J$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.numOverflowPackages, F$$ExternalSyntheticOutline0.m(this.numBags, F$$ExternalSyntheticOutline0.m(this.numCarts, this.routeNumber.hashCode() * 31, 31), 31), 31), 31, this.stagingAreas), 31, this.isCartScanEnabled);
    }

    public final boolean isCartScanEnabled() {
        return this.isCartScanEnabled;
    }

    public final void setCartScanEnabled(boolean z2) {
        this.isCartScanEnabled = z2;
    }

    public final void setNumBags(int i2) {
        this.numBags = i2;
    }

    public final void setNumOverflowPackages(int i2) {
        this.numOverflowPackages = i2;
    }

    public final void setShowMissingCartHelpBanner(boolean z2) {
        this.showMissingCartHelpBanner = z2;
    }

    public final void setStagingAreas(List<Pair<String, LinkedHashMap<String, StagingAreaCart>>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.stagingAreas = list;
    }

    public String toString() {
        String str = this.routeNumber;
        int i2 = this.numCarts;
        int i3 = this.numBags;
        int i4 = this.numOverflowPackages;
        List<Pair<String, LinkedHashMap<String, StagingAreaCart>>> list = this.stagingAreas;
        boolean z2 = this.isCartScanEnabled;
        boolean z3 = this.showMissingCartHelpBanner;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "PickupSummaryContract(routeNumber=", str, ", numCarts=", ", numBags=");
        MetricSchema$$ExternalSyntheticOutline1.m(i3, i4, ", numOverflowPackages=", ", stagingAreas=", sbM);
        F$$ExternalSyntheticOutline3.m(sbM, list, ", isCartScanEnabled=", z2, ", showMissingCartHelpBanner=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
