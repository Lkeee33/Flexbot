package com.amazon.rabbit.android.presentation.autoassign.grocery;

import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import a.g$$ExternalSyntheticOutline1;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroceryAutoAssignContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0014\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u000e\u0010\u0016\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0007HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u001dJ;\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0014\u0010\t\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/grocery/GroceryAutoAssignContract;", "", "carts", "", "isCartScanEnabled", "", "initialViewState", "", "stagingLocation", "shouldTravelForPickup", "<init>", "(Ljava/lang/String;ZILjava/lang/String;Z)V", "getCarts$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "isCartScanEnabled$app_StandaloneDefaultPermProdRelease", "()Z", "getInitialViewState$app_StandaloneDefaultPermProdRelease", "()I", "getStagingLocation$app_StandaloneDefaultPermProdRelease", "getShouldTravelForPickup$app_StandaloneDefaultPermProdRelease", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "component3", "component3$app_StandaloneDefaultPermProdRelease", "component4", "component4$app_StandaloneDefaultPermProdRelease", "component5", "component5$app_StandaloneDefaultPermProdRelease", "copy", "equals", "other", "hashCode", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GroceryAutoAssignContract {
    public static final int $stable = 0;
    private final String carts;
    private final int initialViewState;
    private final boolean isCartScanEnabled;
    private final boolean shouldTravelForPickup;
    private final String stagingLocation;

    public GroceryAutoAssignContract() {
        this(null, false, 0, null, false, 31, null);
    }

    public GroceryAutoAssignContract(String carts, boolean z2, int i2, String stagingLocation, boolean z3) {
        Intrinsics.checkNotNullParameter(carts, "carts");
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        this.carts = carts;
        this.isCartScanEnabled = z2;
        this.initialViewState = i2;
        this.stagingLocation = stagingLocation;
        this.shouldTravelForPickup = z3;
    }

    public /* synthetic */ GroceryAutoAssignContract(String str, boolean z2, int i2, String str2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? false : z2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? false : z3);
    }

    public static /* synthetic */ GroceryAutoAssignContract copy$default(GroceryAutoAssignContract groceryAutoAssignContract, String str, boolean z2, int i2, String str2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = groceryAutoAssignContract.carts;
        }
        if ((i3 & 2) != 0) {
            z2 = groceryAutoAssignContract.isCartScanEnabled;
        }
        if ((i3 & 4) != 0) {
            i2 = groceryAutoAssignContract.initialViewState;
        }
        if ((i3 & 8) != 0) {
            str2 = groceryAutoAssignContract.stagingLocation;
        }
        if ((i3 & 16) != 0) {
            z3 = groceryAutoAssignContract.shouldTravelForPickup;
        }
        boolean z4 = z3;
        int i4 = i2;
        return groceryAutoAssignContract.copy(str, z2, i4, str2, z4);
    }

    /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getCarts() {
        return this.carts;
    }

    /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final boolean getIsCartScanEnabled() {
        return this.isCartScanEnabled;
    }

    /* JADX INFO: renamed from: component3$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final int getInitialViewState() {
        return this.initialViewState;
    }

    /* JADX INFO: renamed from: component4$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    /* JADX INFO: renamed from: component5$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final boolean getShouldTravelForPickup() {
        return this.shouldTravelForPickup;
    }

    public final GroceryAutoAssignContract copy(String carts, boolean isCartScanEnabled, int initialViewState, String stagingLocation, boolean shouldTravelForPickup) {
        Intrinsics.checkNotNullParameter(carts, "carts");
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        return new GroceryAutoAssignContract(carts, isCartScanEnabled, initialViewState, stagingLocation, shouldTravelForPickup);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroceryAutoAssignContract)) {
            return false;
        }
        GroceryAutoAssignContract groceryAutoAssignContract = (GroceryAutoAssignContract) other;
        return Intrinsics.areEqual(this.carts, groceryAutoAssignContract.carts) && this.isCartScanEnabled == groceryAutoAssignContract.isCartScanEnabled && this.initialViewState == groceryAutoAssignContract.initialViewState && Intrinsics.areEqual(this.stagingLocation, groceryAutoAssignContract.stagingLocation) && this.shouldTravelForPickup == groceryAutoAssignContract.shouldTravelForPickup;
    }

    public final String getCarts$app_StandaloneDefaultPermProdRelease() {
        return this.carts;
    }

    public final int getInitialViewState$app_StandaloneDefaultPermProdRelease() {
        return this.initialViewState;
    }

    public final boolean getShouldTravelForPickup$app_StandaloneDefaultPermProdRelease() {
        return this.shouldTravelForPickup;
    }

    public final String getStagingLocation$app_StandaloneDefaultPermProdRelease() {
        return this.stagingLocation;
    }

    public int hashCode() {
        return Boolean.hashCode(this.shouldTravelForPickup) + c$$ExternalSyntheticOutline0.m(F$$ExternalSyntheticOutline0.m(this.initialViewState, J$$ExternalSyntheticOutline0.m(this.carts.hashCode() * 31, 31, this.isCartScanEnabled), 31), 31, this.stagingLocation);
    }

    public final boolean isCartScanEnabled$app_StandaloneDefaultPermProdRelease() {
        return this.isCartScanEnabled;
    }

    public String toString() {
        String str = this.carts;
        boolean z2 = this.isCartScanEnabled;
        int i2 = this.initialViewState;
        String str2 = this.stagingLocation;
        boolean z3 = this.shouldTravelForPickup;
        StringBuilder sbM = AppLaunchChecker$$ExternalSyntheticOutline0.m("GroceryAutoAssignContract(carts=", str, ", isCartScanEnabled=", ", initialViewState=", z2);
        g$$ExternalSyntheticOutline1.m(i2, ", stagingLocation=", str2, ", shouldTravelForPickup=", sbM);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
