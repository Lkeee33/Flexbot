package com.amazon.rabbit.android.thirdpartylockers.model.hes;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HesCommonModels.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Slot;", "", "slotId", "", "dropOffAccessDetails", "Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/SlotAccessDetails;", "pickUpAccessDetails", "abandonRecoveryAccessDetails", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/SlotAccessDetails;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/SlotAccessDetails;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/SlotAccessDetails;)V", "getSlotId", "()Ljava/lang/String;", "getDropOffAccessDetails", "()Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/SlotAccessDetails;", "getPickUpAccessDetails", "getAbandonRecoveryAccessDetails", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Slot {
    private final SlotAccessDetails abandonRecoveryAccessDetails;
    private final SlotAccessDetails dropOffAccessDetails;
    private final SlotAccessDetails pickUpAccessDetails;
    private final String slotId;

    public Slot(String slotId, SlotAccessDetails slotAccessDetails, SlotAccessDetails slotAccessDetails2, SlotAccessDetails slotAccessDetails3) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        this.slotId = slotId;
        this.dropOffAccessDetails = slotAccessDetails;
        this.pickUpAccessDetails = slotAccessDetails2;
        this.abandonRecoveryAccessDetails = slotAccessDetails3;
    }

    public /* synthetic */ Slot(String str, SlotAccessDetails slotAccessDetails, SlotAccessDetails slotAccessDetails2, SlotAccessDetails slotAccessDetails3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : slotAccessDetails, (i2 & 4) != 0 ? null : slotAccessDetails2, (i2 & 8) != 0 ? null : slotAccessDetails3);
    }

    public static /* synthetic */ Slot copy$default(Slot slot, String str, SlotAccessDetails slotAccessDetails, SlotAccessDetails slotAccessDetails2, SlotAccessDetails slotAccessDetails3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = slot.slotId;
        }
        if ((i2 & 2) != 0) {
            slotAccessDetails = slot.dropOffAccessDetails;
        }
        if ((i2 & 4) != 0) {
            slotAccessDetails2 = slot.pickUpAccessDetails;
        }
        if ((i2 & 8) != 0) {
            slotAccessDetails3 = slot.abandonRecoveryAccessDetails;
        }
        return slot.copy(str, slotAccessDetails, slotAccessDetails2, slotAccessDetails3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSlotId() {
        return this.slotId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SlotAccessDetails getDropOffAccessDetails() {
        return this.dropOffAccessDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SlotAccessDetails getPickUpAccessDetails() {
        return this.pickUpAccessDetails;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SlotAccessDetails getAbandonRecoveryAccessDetails() {
        return this.abandonRecoveryAccessDetails;
    }

    public final Slot copy(String slotId, SlotAccessDetails dropOffAccessDetails, SlotAccessDetails pickUpAccessDetails, SlotAccessDetails abandonRecoveryAccessDetails) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        return new Slot(slotId, dropOffAccessDetails, pickUpAccessDetails, abandonRecoveryAccessDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Slot)) {
            return false;
        }
        Slot slot = (Slot) other;
        return Intrinsics.areEqual(this.slotId, slot.slotId) && Intrinsics.areEqual(this.dropOffAccessDetails, slot.dropOffAccessDetails) && Intrinsics.areEqual(this.pickUpAccessDetails, slot.pickUpAccessDetails) && Intrinsics.areEqual(this.abandonRecoveryAccessDetails, slot.abandonRecoveryAccessDetails);
    }

    public final SlotAccessDetails getAbandonRecoveryAccessDetails() {
        return this.abandonRecoveryAccessDetails;
    }

    public final SlotAccessDetails getDropOffAccessDetails() {
        return this.dropOffAccessDetails;
    }

    public final SlotAccessDetails getPickUpAccessDetails() {
        return this.pickUpAccessDetails;
    }

    public final String getSlotId() {
        return this.slotId;
    }

    public int hashCode() {
        int iHashCode = this.slotId.hashCode() * 31;
        SlotAccessDetails slotAccessDetails = this.dropOffAccessDetails;
        int iHashCode2 = (iHashCode + (slotAccessDetails == null ? 0 : slotAccessDetails.hashCode())) * 31;
        SlotAccessDetails slotAccessDetails2 = this.pickUpAccessDetails;
        int iHashCode3 = (iHashCode2 + (slotAccessDetails2 == null ? 0 : slotAccessDetails2.hashCode())) * 31;
        SlotAccessDetails slotAccessDetails3 = this.abandonRecoveryAccessDetails;
        return iHashCode3 + (slotAccessDetails3 != null ? slotAccessDetails3.hashCode() : 0);
    }

    public String toString() {
        return "Slot(slotId=" + this.slotId + ", dropOffAccessDetails=" + this.dropOffAccessDetails + ", pickUpAccessDetails=" + this.pickUpAccessDetails + ", abandonRecoveryAccessDetails=" + this.abandonRecoveryAccessDetails + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
