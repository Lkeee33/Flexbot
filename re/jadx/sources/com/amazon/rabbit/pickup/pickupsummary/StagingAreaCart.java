package com.amazon.rabbit.pickup.pickupsummary;

import a.C0742g$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupSummaryContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\f\b\u0002\u0010\u0007\u001a\u00060\u0004j\u0002`\b\u0012\f\b\u0002\u0010\t\u001a\u00060\u0004j\u0002`\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\r\u0010\u001d\u001a\u00060\u0004j\u0002`\bHÆ\u0003J\r\u0010\u001e\u001a\u00060\u0004j\u0002`\nHÆ\u0003J?\u0010\u001f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\f\b\u0002\u0010\u0007\u001a\u00060\u0004j\u0002`\b2\f\b\u0002\u0010\t\u001a\u00060\u0004j\u0002`\nHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0004HÖ\u0081\u0004R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0007\u001a\u00060\u0004j\u0002`\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\t\u001a\u00060\u0004j\u0002`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/StagingAreaCart;", "", "uniqueBagIds", "", "", "numOverflowPackages", "", "stagingLocation", "Lcom/amazon/rabbit/pickup/pickupsummary/StagingLocation;", "cartName", "Lcom/amazon/rabbit/pickup/pickupsummary/CartName;", "<init>", "(Ljava/util/Set;ILjava/lang/String;Ljava/lang/String;)V", "getUniqueBagIds", "()Ljava/util/Set;", "setUniqueBagIds", "(Ljava/util/Set;)V", "getNumOverflowPackages", "()I", "setNumOverflowPackages", "(I)V", "getStagingLocation", "()Ljava/lang/String;", "setStagingLocation", "(Ljava/lang/String;)V", "getCartName", "setCartName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StagingAreaCart {
    private String cartName;
    private int numOverflowPackages;
    private String stagingLocation;
    private Set<String> uniqueBagIds;

    public StagingAreaCart() {
        this(null, 0, null, null, 15, null);
    }

    public StagingAreaCart(Set<String> uniqueBagIds, int i2, String stagingLocation, String cartName) {
        Intrinsics.checkNotNullParameter(uniqueBagIds, "uniqueBagIds");
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        Intrinsics.checkNotNullParameter(cartName, "cartName");
        this.uniqueBagIds = uniqueBagIds;
        this.numOverflowPackages = i2;
        this.stagingLocation = stagingLocation;
        this.cartName = cartName;
    }

    public /* synthetic */ StagingAreaCart(Set set, int i2, String str, String str2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new LinkedHashSet() : set, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StagingAreaCart copy$default(StagingAreaCart stagingAreaCart, Set set, int i2, String str, String str2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            set = stagingAreaCart.uniqueBagIds;
        }
        if ((i3 & 2) != 0) {
            i2 = stagingAreaCart.numOverflowPackages;
        }
        if ((i3 & 4) != 0) {
            str = stagingAreaCart.stagingLocation;
        }
        if ((i3 & 8) != 0) {
            str2 = stagingAreaCart.cartName;
        }
        return stagingAreaCart.copy(set, i2, str, str2);
    }

    public final Set<String> component1() {
        return this.uniqueBagIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNumOverflowPackages() {
        return this.numOverflowPackages;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCartName() {
        return this.cartName;
    }

    public final StagingAreaCart copy(Set<String> uniqueBagIds, int numOverflowPackages, String stagingLocation, String cartName) {
        Intrinsics.checkNotNullParameter(uniqueBagIds, "uniqueBagIds");
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        Intrinsics.checkNotNullParameter(cartName, "cartName");
        return new StagingAreaCart(uniqueBagIds, numOverflowPackages, stagingLocation, cartName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StagingAreaCart)) {
            return false;
        }
        StagingAreaCart stagingAreaCart = (StagingAreaCart) other;
        return Intrinsics.areEqual(this.uniqueBagIds, stagingAreaCart.uniqueBagIds) && this.numOverflowPackages == stagingAreaCart.numOverflowPackages && Intrinsics.areEqual(this.stagingLocation, stagingAreaCart.stagingLocation) && Intrinsics.areEqual(this.cartName, stagingAreaCart.cartName);
    }

    public final String getCartName() {
        return this.cartName;
    }

    public final int getNumOverflowPackages() {
        return this.numOverflowPackages;
    }

    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    public final Set<String> getUniqueBagIds() {
        return this.uniqueBagIds;
    }

    public int hashCode() {
        return this.cartName.hashCode() + c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.numOverflowPackages, this.uniqueBagIds.hashCode() * 31, 31), 31, this.stagingLocation);
    }

    public final void setCartName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cartName = str;
    }

    public final void setNumOverflowPackages(int i2) {
        this.numOverflowPackages = i2;
    }

    public final void setStagingLocation(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stagingLocation = str;
    }

    public final void setUniqueBagIds(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.uniqueBagIds = set;
    }

    public String toString() {
        Set<String> set = this.uniqueBagIds;
        int i2 = this.numOverflowPackages;
        String str = this.stagingLocation;
        String str2 = this.cartName;
        StringBuilder sb = new StringBuilder("StagingAreaCart(uniqueBagIds=");
        sb.append(set);
        sb.append(", numOverflowPackages=");
        sb.append(i2);
        sb.append(", stagingLocation=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str, ", cartName=", str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
