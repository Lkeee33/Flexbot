package com.amazon.rabbit.android.presentation.pickup.swa.containersummary;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContainerSummaryInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011JT\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/swa/containersummary/ContainerSummaryViewState;", "", "toolbarTitleText", "", "shipperNameText", "shipperAddressText", "numContainersPickedUp", "", "numPackagesPickedUp", "numContainersDroppedOff", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getToolbarTitleText", "()Ljava/lang/String;", "getShipperNameText", "getShipperAddressText", "getNumContainersPickedUp", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getNumPackagesPickedUp", "getNumContainersDroppedOff", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/amazon/rabbit/android/presentation/pickup/swa/containersummary/ContainerSummaryViewState;", "equals", "", "other", "hashCode", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContainerSummaryViewState {
    public static final int $stable = 0;
    private final Integer numContainersDroppedOff;
    private final Integer numContainersPickedUp;
    private final Integer numPackagesPickedUp;
    private final String shipperAddressText;
    private final String shipperNameText;
    private final String toolbarTitleText;

    public ContainerSummaryViewState(String toolbarTitleText, String str, String str2, Integer num, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(toolbarTitleText, "toolbarTitleText");
        this.toolbarTitleText = toolbarTitleText;
        this.shipperNameText = str;
        this.shipperAddressText = str2;
        this.numContainersPickedUp = num;
        this.numPackagesPickedUp = num2;
        this.numContainersDroppedOff = num3;
    }

    public /* synthetic */ ContainerSummaryViewState(String str, String str2, String str3, Integer num, Integer num2, Integer num3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : num2, (i2 & 32) != 0 ? null : num3);
    }

    public static /* synthetic */ ContainerSummaryViewState copy$default(ContainerSummaryViewState containerSummaryViewState, String str, String str2, String str3, Integer num, Integer num2, Integer num3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = containerSummaryViewState.toolbarTitleText;
        }
        if ((i2 & 2) != 0) {
            str2 = containerSummaryViewState.shipperNameText;
        }
        if ((i2 & 4) != 0) {
            str3 = containerSummaryViewState.shipperAddressText;
        }
        if ((i2 & 8) != 0) {
            num = containerSummaryViewState.numContainersPickedUp;
        }
        if ((i2 & 16) != 0) {
            num2 = containerSummaryViewState.numPackagesPickedUp;
        }
        if ((i2 & 32) != 0) {
            num3 = containerSummaryViewState.numContainersDroppedOff;
        }
        Integer num4 = num2;
        Integer num5 = num3;
        return containerSummaryViewState.copy(str, str2, str3, num, num4, num5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToolbarTitleText() {
        return this.toolbarTitleText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getShipperNameText() {
        return this.shipperNameText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShipperAddressText() {
        return this.shipperAddressText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getNumContainersPickedUp() {
        return this.numContainersPickedUp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getNumPackagesPickedUp() {
        return this.numPackagesPickedUp;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getNumContainersDroppedOff() {
        return this.numContainersDroppedOff;
    }

    public final ContainerSummaryViewState copy(String toolbarTitleText, String shipperNameText, String shipperAddressText, Integer numContainersPickedUp, Integer numPackagesPickedUp, Integer numContainersDroppedOff) {
        Intrinsics.checkNotNullParameter(toolbarTitleText, "toolbarTitleText");
        return new ContainerSummaryViewState(toolbarTitleText, shipperNameText, shipperAddressText, numContainersPickedUp, numPackagesPickedUp, numContainersDroppedOff);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContainerSummaryViewState)) {
            return false;
        }
        ContainerSummaryViewState containerSummaryViewState = (ContainerSummaryViewState) other;
        return Intrinsics.areEqual(this.toolbarTitleText, containerSummaryViewState.toolbarTitleText) && Intrinsics.areEqual(this.shipperNameText, containerSummaryViewState.shipperNameText) && Intrinsics.areEqual(this.shipperAddressText, containerSummaryViewState.shipperAddressText) && Intrinsics.areEqual(this.numContainersPickedUp, containerSummaryViewState.numContainersPickedUp) && Intrinsics.areEqual(this.numPackagesPickedUp, containerSummaryViewState.numPackagesPickedUp) && Intrinsics.areEqual(this.numContainersDroppedOff, containerSummaryViewState.numContainersDroppedOff);
    }

    public final Integer getNumContainersDroppedOff() {
        return this.numContainersDroppedOff;
    }

    public final Integer getNumContainersPickedUp() {
        return this.numContainersPickedUp;
    }

    public final Integer getNumPackagesPickedUp() {
        return this.numPackagesPickedUp;
    }

    public final String getShipperAddressText() {
        return this.shipperAddressText;
    }

    public final String getShipperNameText() {
        return this.shipperNameText;
    }

    public final String getToolbarTitleText() {
        return this.toolbarTitleText;
    }

    public int hashCode() {
        int iHashCode = this.toolbarTitleText.hashCode() * 31;
        String str = this.shipperNameText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shipperAddressText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.numContainersPickedUp;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.numPackagesPickedUp;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.numContainersDroppedOff;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        String str = this.toolbarTitleText;
        String str2 = this.shipperNameText;
        String str3 = this.shipperAddressText;
        Integer num = this.numContainersPickedUp;
        Integer num2 = this.numPackagesPickedUp;
        Integer num3 = this.numContainersDroppedOff;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ContainerSummaryViewState(toolbarTitleText=", str, ", shipperNameText=", str2, ", shipperAddressText=");
        FtsTableInfo$$ExternalSyntheticOutline0.m(num, str3, ", numContainersPickedUp=", ", numPackagesPickedUp=", sbM);
        sbM.append(num2);
        sbM.append(", numContainersDroppedOff=");
        sbM.append(num3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
