package com.amazon.rabbit.android.forwardnode.presentation.pickupsummary;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.containers.ContainerColor;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupSummaryTreeRows.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J5\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\bHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/presentation/pickupsummary/PickupContainerRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "scannableId", "", "containerColor", "Lcom/amazon/rabbit/android/onroad/core/containers/ContainerColor;", "containerLabel", "numberOfPackages", "", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/onroad/core/containers/ContainerColor;Ljava/lang/String;I)V", "getScannableId", "()Ljava/lang/String;", "getContainerColor", "()Lcom/amazon/rabbit/android/onroad/core/containers/ContainerColor;", "getContainerLabel", "getNumberOfPackages", "()I", "setNumberOfPackages", "(I)V", "isSameItemAs", "", "other", "", "component1", "component2", "component3", "component4", "copy", "equals", "hashCode", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupContainerRow implements TreeNodeValue {
    private final ContainerColor containerColor;
    private final String containerLabel;
    private int numberOfPackages;
    private final String scannableId;

    public PickupContainerRow(String scannableId, ContainerColor containerColor, String str, int i2) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        this.scannableId = scannableId;
        this.containerColor = containerColor;
        this.containerLabel = str;
        this.numberOfPackages = i2;
    }

    public /* synthetic */ PickupContainerRow(String str, ContainerColor containerColor, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? null : containerColor, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? 0 : i2);
    }

    public static /* synthetic */ PickupContainerRow copy$default(PickupContainerRow pickupContainerRow, String str, ContainerColor containerColor, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = pickupContainerRow.scannableId;
        }
        if ((i3 & 2) != 0) {
            containerColor = pickupContainerRow.containerColor;
        }
        if ((i3 & 4) != 0) {
            str2 = pickupContainerRow.containerLabel;
        }
        if ((i3 & 8) != 0) {
            i2 = pickupContainerRow.numberOfPackages;
        }
        return pickupContainerRow.copy(str, containerColor, str2, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContainerColor getContainerColor() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContainerLabel() {
        return this.containerLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNumberOfPackages() {
        return this.numberOfPackages;
    }

    public final PickupContainerRow copy(String scannableId, ContainerColor containerColor, String containerLabel, int numberOfPackages) {
        Intrinsics.checkNotNullParameter(scannableId, "scannableId");
        return new PickupContainerRow(scannableId, containerColor, containerLabel, numberOfPackages);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupContainerRow)) {
            return false;
        }
        PickupContainerRow pickupContainerRow = (PickupContainerRow) other;
        return Intrinsics.areEqual(this.scannableId, pickupContainerRow.scannableId) && this.containerColor == pickupContainerRow.containerColor && Intrinsics.areEqual(this.containerLabel, pickupContainerRow.containerLabel) && this.numberOfPackages == pickupContainerRow.numberOfPackages;
    }

    public final ContainerColor getContainerColor() {
        return this.containerColor;
    }

    public final String getContainerLabel() {
        return this.containerLabel;
    }

    public final int getNumberOfPackages() {
        return this.numberOfPackages;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public int hashCode() {
        int iHashCode = this.scannableId.hashCode() * 31;
        ContainerColor containerColor = this.containerColor;
        int iHashCode2 = (iHashCode + (containerColor == null ? 0 : containerColor.hashCode())) * 31;
        String str = this.containerLabel;
        return Integer.hashCode(this.numberOfPackages) + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof PickupContainerRow) && Intrinsics.areEqual(this.scannableId, ((PickupContainerRow) other).scannableId);
    }

    public final void setNumberOfPackages(int i2) {
        this.numberOfPackages = i2;
    }

    public String toString() {
        return "PickupContainerRow(scannableId=" + this.scannableId + ", containerColor=" + this.containerColor + ", containerLabel=" + this.containerLabel + ", numberOfPackages=" + this.numberOfPackages + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
