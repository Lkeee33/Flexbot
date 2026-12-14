package com.amazon.rabbit.android.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShipperPickupContainerData.kt */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0004HÖ\u0081\u0004R&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/data/model/ShipperPickupContainerData;", "", "entries", "", "", "Lcom/amazon/rabbit/android/data/model/ShipperPickupContainerDataEntry;", "totalNumContainersCollected", "", "<init>", "(Ljava/util/Map;I)V", "getEntries", "()Ljava/util/Map;", "setEntries", "(Ljava/util/Map;)V", "getTotalNumContainersCollected", "()I", "setTotalNumContainersCollected", "(I)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ShipperPickupContainerData {
    public static final int $stable = 8;
    private Map<String, ShipperPickupContainerDataEntry> entries;
    private int totalNumContainersCollected;

    public ShipperPickupContainerData(Map<String, ShipperPickupContainerDataEntry> entries, int i2) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        this.entries = entries;
        this.totalNumContainersCollected = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShipperPickupContainerData copy$default(ShipperPickupContainerData shipperPickupContainerData, Map map, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            map = shipperPickupContainerData.entries;
        }
        if ((i3 & 2) != 0) {
            i2 = shipperPickupContainerData.totalNumContainersCollected;
        }
        return shipperPickupContainerData.copy(map, i2);
    }

    public final Map<String, ShipperPickupContainerDataEntry> component1() {
        return this.entries;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalNumContainersCollected() {
        return this.totalNumContainersCollected;
    }

    public final ShipperPickupContainerData copy(Map<String, ShipperPickupContainerDataEntry> entries, int totalNumContainersCollected) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        return new ShipperPickupContainerData(entries, totalNumContainersCollected);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShipperPickupContainerData)) {
            return false;
        }
        ShipperPickupContainerData shipperPickupContainerData = (ShipperPickupContainerData) other;
        return Intrinsics.areEqual(this.entries, shipperPickupContainerData.entries) && this.totalNumContainersCollected == shipperPickupContainerData.totalNumContainersCollected;
    }

    public final Map<String, ShipperPickupContainerDataEntry> getEntries() {
        return this.entries;
    }

    public final int getTotalNumContainersCollected() {
        return this.totalNumContainersCollected;
    }

    public int hashCode() {
        return Integer.hashCode(this.totalNumContainersCollected) + (this.entries.hashCode() * 31);
    }

    public final void setEntries(Map<String, ShipperPickupContainerDataEntry> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.entries = map;
    }

    public final void setTotalNumContainersCollected(int i2) {
        this.totalNumContainersCollected = i2;
    }

    public String toString() {
        return "ShipperPickupContainerData(entries=" + this.entries + ", totalNumContainersCollected=" + this.totalNumContainersCollected + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
