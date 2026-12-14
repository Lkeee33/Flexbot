package com.amazon.rabbit.android.presentation.autoassign;

import a.F$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.autoassign.waiting.AutoAssignWaitBuilder;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoAssignContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0016\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001dJ\u000e\u0010\u001e\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b\u001fJ\u000e\u0010 \u001a\u00020\nHÀ\u0003¢\u0006\u0002\b!JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\bHÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\t\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/AutoAssignContract;", "", "stagingLocation", "", "routeNumber", "waitScreenTitle", "confirmScanScreenTitle", "initialViewState", "", "isDeliveryAreaMatch", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "getStagingLocation$app_StandaloneDefaultPermProdRelease", "()Ljava/lang/String;", "getRouteNumber$app_StandaloneDefaultPermProdRelease", "getWaitScreenTitle$app_StandaloneDefaultPermProdRelease", "getConfirmScanScreenTitle$app_StandaloneDefaultPermProdRelease", "getInitialViewState$app_StandaloneDefaultPermProdRelease", "()I", "isDeliveryAreaMatch$app_StandaloneDefaultPermProdRelease", "()Z", "component1", "component1$app_StandaloneDefaultPermProdRelease", "component2", "component2$app_StandaloneDefaultPermProdRelease", "component3", "component3$app_StandaloneDefaultPermProdRelease", "component4", "component4$app_StandaloneDefaultPermProdRelease", "component5", "component5$app_StandaloneDefaultPermProdRelease", "component6", "component6$app_StandaloneDefaultPermProdRelease", "copy", "equals", "other", "hashCode", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AutoAssignContract {
    public static final int $stable = 0;
    private final String confirmScanScreenTitle;
    private final int initialViewState;
    private final boolean isDeliveryAreaMatch;
    private final String routeNumber;
    private final String stagingLocation;
    private final String waitScreenTitle;

    public AutoAssignContract() {
        this(null, null, null, null, 0, false, 63, null);
    }

    public AutoAssignContract(String stagingLocation, String routeNumber, String waitScreenTitle, String confirmScanScreenTitle, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        Intrinsics.checkNotNullParameter(routeNumber, "routeNumber");
        Intrinsics.checkNotNullParameter(waitScreenTitle, "waitScreenTitle");
        Intrinsics.checkNotNullParameter(confirmScanScreenTitle, "confirmScanScreenTitle");
        this.stagingLocation = stagingLocation;
        this.routeNumber = routeNumber;
        this.waitScreenTitle = waitScreenTitle;
        this.confirmScanScreenTitle = confirmScanScreenTitle;
        this.initialViewState = i2;
        this.isDeliveryAreaMatch = z2;
    }

    public /* synthetic */ AutoAssignContract(String str, String str2, String str3, String str4, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? AutoAssignWaitBuilder.INSTANCE.getSTATE_DEFAULT() : i2, (i3 & 32) != 0 ? false : z2);
    }

    public static /* synthetic */ AutoAssignContract copy$default(AutoAssignContract autoAssignContract, String str, String str2, String str3, String str4, int i2, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = autoAssignContract.stagingLocation;
        }
        if ((i3 & 2) != 0) {
            str2 = autoAssignContract.routeNumber;
        }
        if ((i3 & 4) != 0) {
            str3 = autoAssignContract.waitScreenTitle;
        }
        if ((i3 & 8) != 0) {
            str4 = autoAssignContract.confirmScanScreenTitle;
        }
        if ((i3 & 16) != 0) {
            i2 = autoAssignContract.initialViewState;
        }
        if ((i3 & 32) != 0) {
            z2 = autoAssignContract.isDeliveryAreaMatch;
        }
        int i4 = i2;
        boolean z3 = z2;
        return autoAssignContract.copy(str, str2, str3, str4, i4, z3);
    }

    /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getStagingLocation() {
        return this.stagingLocation;
    }

    /* JADX INFO: renamed from: component2$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getRouteNumber() {
        return this.routeNumber;
    }

    /* JADX INFO: renamed from: component3$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getWaitScreenTitle() {
        return this.waitScreenTitle;
    }

    /* JADX INFO: renamed from: component4$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final String getConfirmScanScreenTitle() {
        return this.confirmScanScreenTitle;
    }

    /* JADX INFO: renamed from: component5$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final int getInitialViewState() {
        return this.initialViewState;
    }

    /* JADX INFO: renamed from: component6$app_StandaloneDefaultPermProdRelease, reason: from getter */
    public final boolean getIsDeliveryAreaMatch() {
        return this.isDeliveryAreaMatch;
    }

    public final AutoAssignContract copy(String stagingLocation, String routeNumber, String waitScreenTitle, String confirmScanScreenTitle, int initialViewState, boolean isDeliveryAreaMatch) {
        Intrinsics.checkNotNullParameter(stagingLocation, "stagingLocation");
        Intrinsics.checkNotNullParameter(routeNumber, "routeNumber");
        Intrinsics.checkNotNullParameter(waitScreenTitle, "waitScreenTitle");
        Intrinsics.checkNotNullParameter(confirmScanScreenTitle, "confirmScanScreenTitle");
        return new AutoAssignContract(stagingLocation, routeNumber, waitScreenTitle, confirmScanScreenTitle, initialViewState, isDeliveryAreaMatch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutoAssignContract)) {
            return false;
        }
        AutoAssignContract autoAssignContract = (AutoAssignContract) other;
        return Intrinsics.areEqual(this.stagingLocation, autoAssignContract.stagingLocation) && Intrinsics.areEqual(this.routeNumber, autoAssignContract.routeNumber) && Intrinsics.areEqual(this.waitScreenTitle, autoAssignContract.waitScreenTitle) && Intrinsics.areEqual(this.confirmScanScreenTitle, autoAssignContract.confirmScanScreenTitle) && this.initialViewState == autoAssignContract.initialViewState && this.isDeliveryAreaMatch == autoAssignContract.isDeliveryAreaMatch;
    }

    public final String getConfirmScanScreenTitle$app_StandaloneDefaultPermProdRelease() {
        return this.confirmScanScreenTitle;
    }

    public final int getInitialViewState$app_StandaloneDefaultPermProdRelease() {
        return this.initialViewState;
    }

    public final String getRouteNumber$app_StandaloneDefaultPermProdRelease() {
        return this.routeNumber;
    }

    public final String getStagingLocation$app_StandaloneDefaultPermProdRelease() {
        return this.stagingLocation;
    }

    public final String getWaitScreenTitle$app_StandaloneDefaultPermProdRelease() {
        return this.waitScreenTitle;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isDeliveryAreaMatch) + F$$ExternalSyntheticOutline0.m(this.initialViewState, c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.stagingLocation.hashCode() * 31, 31, this.routeNumber), 31, this.waitScreenTitle), 31, this.confirmScanScreenTitle), 31);
    }

    public final boolean isDeliveryAreaMatch$app_StandaloneDefaultPermProdRelease() {
        return this.isDeliveryAreaMatch;
    }

    public String toString() {
        String str = this.stagingLocation;
        String str2 = this.routeNumber;
        String str3 = this.waitScreenTitle;
        String str4 = this.confirmScanScreenTitle;
        int i2 = this.initialViewState;
        boolean z2 = this.isDeliveryAreaMatch;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AutoAssignContract(stagingLocation=", str, ", routeNumber=", str2, ", waitScreenTitle=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", confirmScanScreenTitle=", str4, ", initialViewState=");
        sbM.append(i2);
        sbM.append(", isDeliveryAreaMatch=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
