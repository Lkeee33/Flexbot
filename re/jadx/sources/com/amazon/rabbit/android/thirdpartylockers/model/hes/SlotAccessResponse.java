package com.amazon.rabbit.android.thirdpartylockers.model.hes;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HesSlotAccessModels.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/SlotAccessResponse;", "", "requestId", "", "slot", "Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Slot;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Slot;)V", "getRequestId", "()Ljava/lang/String;", "getSlot", "()Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Slot;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SlotAccessResponse {
    private final String requestId;
    private final Slot slot;

    public SlotAccessResponse(String requestId, Slot slot) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.requestId = requestId;
        this.slot = slot;
    }

    public static /* synthetic */ SlotAccessResponse copy$default(SlotAccessResponse slotAccessResponse, String str, Slot slot, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = slotAccessResponse.requestId;
        }
        if ((i2 & 2) != 0) {
            slot = slotAccessResponse.slot;
        }
        return slotAccessResponse.copy(str, slot);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Slot getSlot() {
        return this.slot;
    }

    public final SlotAccessResponse copy(String requestId, Slot slot) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(slot, "slot");
        return new SlotAccessResponse(requestId, slot);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlotAccessResponse)) {
            return false;
        }
        SlotAccessResponse slotAccessResponse = (SlotAccessResponse) other;
        return Intrinsics.areEqual(this.requestId, slotAccessResponse.requestId) && Intrinsics.areEqual(this.slot, slotAccessResponse.slot);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Slot getSlot() {
        return this.slot;
    }

    public int hashCode() {
        return this.slot.hashCode() + (this.requestId.hashCode() * 31);
    }

    public String toString() {
        return "SlotAccessResponse(requestId=" + this.requestId + ", slot=" + this.slot + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
