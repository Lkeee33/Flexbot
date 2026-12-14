package com.amazon.rabbit.pickup.pickupsummary;

import a.C0742g$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupSummaryExtensionContract.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J1\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0006HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/pickup/pickupsummary/Cart;", "", "totalBags", "", "totalOverflowPackages", "stagingLocation", "", "cartName", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "getTotalBags", "()I", "setTotalBags", "(I)V", "getTotalOverflowPackages", "setTotalOverflowPackages", "getStagingLocation", "()Ljava/lang/String;", "setStagingLocation", "(Ljava/lang/String;)V", "getCartName", "setCartName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Cart {
    private String cartName;
    private String stagingLocation;
    private int totalBags;
    private int totalOverflowPackages;

    public Cart(int i2, int i3, String stagingLocation, String cartName) {
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        Intrinsics.checkNotNullParameter(cartName, "cartName");
        this.totalBags = i2;
        this.totalOverflowPackages = i3;
        this.stagingLocation = stagingLocation;
        this.cartName = cartName;
    }

    public /* synthetic */ Cart(int i2, int i3, String str, String str2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? "" : str2);
    }

    public static /* synthetic */ Cart copy$default(Cart cart, int i2, int i3, String str, String str2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = cart.totalBags;
        }
        if ((i4 & 2) != 0) {
            i3 = cart.totalOverflowPackages;
        }
        if ((i4 & 4) != 0) {
            str = cart.stagingLocation;
        }
        if ((i4 & 8) != 0) {
            str2 = cart.cartName;
        }
        return cart.copy(i2, i3, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotalBags() {
        return this.totalBags;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalOverflowPackages() {
        return this.totalOverflowPackages;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCartName() {
        return this.cartName;
    }

    public final Cart copy(int totalBags, int totalOverflowPackages, String stagingLocation, String cartName) {
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        Intrinsics.checkNotNullParameter(cartName, "cartName");
        return new Cart(totalBags, totalOverflowPackages, stagingLocation, cartName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Cart)) {
            return false;
        }
        Cart cart = (Cart) other;
        return this.totalBags == cart.totalBags && this.totalOverflowPackages == cart.totalOverflowPackages && Intrinsics.areEqual(this.stagingLocation, cart.stagingLocation) && Intrinsics.areEqual(this.cartName, cart.cartName);
    }

    public final String getCartName() {
        return this.cartName;
    }

    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    public final int getTotalBags() {
        return this.totalBags;
    }

    public final int getTotalOverflowPackages() {
        return this.totalOverflowPackages;
    }

    public int hashCode() {
        return this.cartName.hashCode() + c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.totalOverflowPackages, Integer.hashCode(this.totalBags) * 31, 31), 31, this.stagingLocation);
    }

    public final void setCartName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cartName = str;
    }

    public final void setStagingLocation(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stagingLocation = str;
    }

    public final void setTotalBags(int i2) {
        this.totalBags = i2;
    }

    public final void setTotalOverflowPackages(int i2) {
        this.totalOverflowPackages = i2;
    }

    public String toString() {
        int i2 = this.totalBags;
        int i3 = this.totalOverflowPackages;
        return C0742g$$ExternalSyntheticOutline0.m(Camera2CapturePipeline$$ExternalSyntheticOutline0.m("Cart(totalBags=", i2, ", totalOverflowPackages=", i3, ", stagingLocation="), this.stagingLocation, ", cartName=", this.cartName, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
