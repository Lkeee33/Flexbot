package com.amazon.rabbit.android.data.model;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipperPickupContainerData.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J1\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016¨\u0006#"}, d2 = {"Lcom/amazon/rabbit/android/data/model/ShipperPickupContainerDataEntry;", "", "addressId", "", "locationType", "Lcom/amazon/rabbit/android/data/model/ContainerLocationType;", "numContainersCollected", "", "numContainersDropped", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/model/ContainerLocationType;II)V", "getAddressId", "()Ljava/lang/String;", "setAddressId", "(Ljava/lang/String;)V", "getLocationType", "()Lcom/amazon/rabbit/android/data/model/ContainerLocationType;", "setLocationType", "(Lcom/amazon/rabbit/android/data/model/ContainerLocationType;)V", "getNumContainersCollected", "()I", "setNumContainersCollected", "(I)V", "getNumContainersDropped", "setNumContainersDropped", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShipperPickupContainerDataEntry {
    public static final int $stable = 8;
    private String addressId;
    private ContainerLocationType locationType;
    private int numContainersCollected;
    private int numContainersDropped;

    public ShipperPickupContainerDataEntry(String addressId, ContainerLocationType locationType, int i2, int i3) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        this.addressId = addressId;
        this.locationType = locationType;
        this.numContainersCollected = i2;
        this.numContainersDropped = i3;
    }

    public static /* synthetic */ ShipperPickupContainerDataEntry copy$default(ShipperPickupContainerDataEntry shipperPickupContainerDataEntry, String str, ContainerLocationType containerLocationType, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = shipperPickupContainerDataEntry.addressId;
        }
        if ((i4 & 2) != 0) {
            containerLocationType = shipperPickupContainerDataEntry.locationType;
        }
        if ((i4 & 4) != 0) {
            i2 = shipperPickupContainerDataEntry.numContainersCollected;
        }
        if ((i4 & 8) != 0) {
            i3 = shipperPickupContainerDataEntry.numContainersDropped;
        }
        return shipperPickupContainerDataEntry.copy(str, containerLocationType, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContainerLocationType getLocationType() {
        return this.locationType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNumContainersCollected() {
        return this.numContainersCollected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNumContainersDropped() {
        return this.numContainersDropped;
    }

    public final ShipperPickupContainerDataEntry copy(String addressId, ContainerLocationType locationType, int numContainersCollected, int numContainersDropped) {
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(locationType, "locationType");
        return new ShipperPickupContainerDataEntry(addressId, locationType, numContainersCollected, numContainersDropped);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShipperPickupContainerDataEntry)) {
            return false;
        }
        ShipperPickupContainerDataEntry shipperPickupContainerDataEntry = (ShipperPickupContainerDataEntry) other;
        return Intrinsics.areEqual(this.addressId, shipperPickupContainerDataEntry.addressId) && this.locationType == shipperPickupContainerDataEntry.locationType && this.numContainersCollected == shipperPickupContainerDataEntry.numContainersCollected && this.numContainersDropped == shipperPickupContainerDataEntry.numContainersDropped;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final ContainerLocationType getLocationType() {
        return this.locationType;
    }

    public final int getNumContainersCollected() {
        return this.numContainersCollected;
    }

    public final int getNumContainersDropped() {
        return this.numContainersDropped;
    }

    public int hashCode() {
        return Integer.hashCode(this.numContainersDropped) + F$$ExternalSyntheticOutline0.m(this.numContainersCollected, (this.locationType.hashCode() + (this.addressId.hashCode() * 31)) * 31, 31);
    }

    public final void setAddressId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.addressId = str;
    }

    public final void setLocationType(ContainerLocationType containerLocationType) {
        Intrinsics.checkNotNullParameter(containerLocationType, "<set-?>");
        this.locationType = containerLocationType;
    }

    public final void setNumContainersCollected(int i2) {
        this.numContainersCollected = i2;
    }

    public final void setNumContainersDropped(int i2) {
        this.numContainersDropped = i2;
    }

    public String toString() {
        String str = this.addressId;
        ContainerLocationType containerLocationType = this.locationType;
        int i2 = this.numContainersCollected;
        int i3 = this.numContainersDropped;
        StringBuilder sb = new StringBuilder("ShipperPickupContainerDataEntry(addressId=");
        sb.append(str);
        sb.append(", locationType=");
        sb.append(containerLocationType);
        sb.append(", numContainersCollected=");
        return BackEventCompat$$ExternalSyntheticOutline3.m(i2, i3, ", numContainersDropped=", CrashDetailKeys.CLOSED_PARENTHESIS, sb);
    }
}
