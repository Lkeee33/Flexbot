package com.amazon.rabbit.android.business.routeassignment;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.nav.triprequest.GraphLocation$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.routeassignment.business.RouteData;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteValidationResult.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/business/routeassignment/RouteValidationResult;", "", "isRouteValid", "", OptionalModuleUtils.BARCODE, "", "failureReason", "routeData", "Lcom/amazon/rabbit/routeassignment/business/RouteData;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/routeassignment/business/RouteData;)V", "()Z", "getBarcode", "()Ljava/lang/String;", "getFailureReason", "getRouteData", "()Lcom/amazon/rabbit/routeassignment/business/RouteData;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteValidationResult {
    public static final int $stable = RouteData.$stable;
    private final String barcode;
    private final String failureReason;
    private final boolean isRouteValid;
    private final RouteData routeData;

    public RouteValidationResult(boolean z2, String barcode, String str, RouteData routeData) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        this.isRouteValid = z2;
        this.barcode = barcode;
        this.failureReason = str;
        this.routeData = routeData;
    }

    public static /* synthetic */ RouteValidationResult copy$default(RouteValidationResult routeValidationResult, boolean z2, String str, String str2, RouteData routeData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = routeValidationResult.isRouteValid;
        }
        if ((i2 & 2) != 0) {
            str = routeValidationResult.barcode;
        }
        if ((i2 & 4) != 0) {
            str2 = routeValidationResult.failureReason;
        }
        if ((i2 & 8) != 0) {
            routeData = routeValidationResult.routeData;
        }
        return routeValidationResult.copy(z2, str, str2, routeData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsRouteValid() {
        return this.isRouteValid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBarcode() {
        return this.barcode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final RouteData getRouteData() {
        return this.routeData;
    }

    public final RouteValidationResult copy(boolean isRouteValid, String barcode, String failureReason, RouteData routeData) {
        Intrinsics.checkNotNullParameter(barcode, "barcode");
        return new RouteValidationResult(isRouteValid, barcode, failureReason, routeData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteValidationResult)) {
            return false;
        }
        RouteValidationResult routeValidationResult = (RouteValidationResult) other;
        return this.isRouteValid == routeValidationResult.isRouteValid && Intrinsics.areEqual(this.barcode, routeValidationResult.barcode) && Intrinsics.areEqual(this.failureReason, routeValidationResult.failureReason) && Intrinsics.areEqual(this.routeData, routeValidationResult.routeData);
    }

    public final String getBarcode() {
        return this.barcode;
    }

    public final String getFailureReason() {
        return this.failureReason;
    }

    public final RouteData getRouteData() {
        return this.routeData;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isRouteValid) * 31, 31, this.barcode);
        String str = this.failureReason;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        RouteData routeData = this.routeData;
        return iHashCode + (routeData != null ? routeData.hashCode() : 0);
    }

    public final boolean isRouteValid() {
        return this.isRouteValid;
    }

    public String toString() {
        boolean z2 = this.isRouteValid;
        String str = this.barcode;
        String str2 = this.failureReason;
        RouteData routeData = this.routeData;
        StringBuilder sbM = GraphLocation$$ExternalSyntheticOutline0.m("RouteValidationResult(isRouteValid=", ", barcode=", str, ", failureReason=", z2);
        sbM.append(str2);
        sbM.append(", routeData=");
        sbM.append(routeData);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
