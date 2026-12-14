package com.amazon.lastmile.rabbit.routeassignment.models;

import a.B$$ExternalSyntheticOutline0;
import a.V$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteOffer.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0011JB\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0019J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011¨\u0006 "}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/models/RouteDetails;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/BaseProviderModel;", "departureSetCode", "", "stagingLocations", "", "Lcom/amazon/lastmile/rabbit/routeassignment/models/StagingLocation;", "cartCount", "", "packageCount", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getDepartureSetCode", "()Ljava/lang/String;", "getStagingLocations", "()Ljava/util/List;", "getCartCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPackageCount", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/lastmile/rabbit/routeassignment/models/RouteDetails;", "equals", "", "other", "", "hashCode", "toString", "route-assignment-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteDetails implements BaseProviderModel {
    public static final int $stable = 8;
    private final Integer cartCount;
    private final String departureSetCode;
    private final Integer packageCount;
    private final List<StagingLocation> stagingLocations;

    public RouteDetails(String str, List<StagingLocation> stagingLocations, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(stagingLocations, "stagingLocations");
        this.departureSetCode = str;
        this.stagingLocations = stagingLocations;
        this.cartCount = num;
        this.packageCount = num2;
    }

    public /* synthetic */ RouteDetails(String str, List list, Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : num2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RouteDetails copy$default(RouteDetails routeDetails, String str, List list, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = routeDetails.departureSetCode;
        }
        if ((i2 & 2) != 0) {
            list = routeDetails.stagingLocations;
        }
        if ((i2 & 4) != 0) {
            num = routeDetails.cartCount;
        }
        if ((i2 & 8) != 0) {
            num2 = routeDetails.packageCount;
        }
        return routeDetails.copy(str, list, num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDepartureSetCode() {
        return this.departureSetCode;
    }

    public final List<StagingLocation> component2() {
        return this.stagingLocations;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getCartCount() {
        return this.cartCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getPackageCount() {
        return this.packageCount;
    }

    public final RouteDetails copy(String departureSetCode, List<StagingLocation> stagingLocations, Integer cartCount, Integer packageCount) {
        Intrinsics.checkNotNullParameter(stagingLocations, "stagingLocations");
        return new RouteDetails(departureSetCode, stagingLocations, cartCount, packageCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteDetails)) {
            return false;
        }
        RouteDetails routeDetails = (RouteDetails) other;
        return Intrinsics.areEqual(this.departureSetCode, routeDetails.departureSetCode) && Intrinsics.areEqual(this.stagingLocations, routeDetails.stagingLocations) && Intrinsics.areEqual(this.cartCount, routeDetails.cartCount) && Intrinsics.areEqual(this.packageCount, routeDetails.packageCount);
    }

    public final Integer getCartCount() {
        return this.cartCount;
    }

    public final String getDepartureSetCode() {
        return this.departureSetCode;
    }

    public final Integer getPackageCount() {
        return this.packageCount;
    }

    public final List<StagingLocation> getStagingLocations() {
        return this.stagingLocations;
    }

    public int hashCode() {
        String str = this.departureSetCode;
        int iM = B$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.stagingLocations);
        Integer num = this.cartCount;
        int iHashCode = (iM + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.packageCount;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        String str = this.departureSetCode;
        List<StagingLocation> list = this.stagingLocations;
        Integer num = this.cartCount;
        Integer num2 = this.packageCount;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("RouteDetails(departureSetCode=", str, ", stagingLocations=", ", cartCount=", list);
        sbM.append(num);
        sbM.append(", packageCount=");
        sbM.append(num2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
