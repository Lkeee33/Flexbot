package com.amazon.rabbit.android.business.localrushretail;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RetrieveLocalRushRetailInput.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/business/localrushretail/RetrieveLocalRushRetailInput;", "", "pickupInput", "Lcom/amazon/rabbit/android/business/localrushretail/RetrieveLocalRushRetailPickupInput;", "returnInput", "Lcom/amazon/rabbit/android/business/localrushretail/RetrieveLocalRushRetailReturnInput;", "<init>", "(Lcom/amazon/rabbit/android/business/localrushretail/RetrieveLocalRushRetailPickupInput;Lcom/amazon/rabbit/android/business/localrushretail/RetrieveLocalRushRetailReturnInput;)V", "getPickupInput", "()Lcom/amazon/rabbit/android/business/localrushretail/RetrieveLocalRushRetailPickupInput;", "getReturnInput", "()Lcom/amazon/rabbit/android/business/localrushretail/RetrieveLocalRushRetailReturnInput;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RetrieveLocalRushRetailInput {
    public static final int $stable = 0;
    private final RetrieveLocalRushRetailPickupInput pickupInput;
    private final RetrieveLocalRushRetailReturnInput returnInput;

    /* JADX WARN: Multi-variable type inference failed */
    public RetrieveLocalRushRetailInput() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public RetrieveLocalRushRetailInput(RetrieveLocalRushRetailPickupInput retrieveLocalRushRetailPickupInput, RetrieveLocalRushRetailReturnInput retrieveLocalRushRetailReturnInput) {
        this.pickupInput = retrieveLocalRushRetailPickupInput;
        this.returnInput = retrieveLocalRushRetailReturnInput;
    }

    public /* synthetic */ RetrieveLocalRushRetailInput(RetrieveLocalRushRetailPickupInput retrieveLocalRushRetailPickupInput, RetrieveLocalRushRetailReturnInput retrieveLocalRushRetailReturnInput, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : retrieveLocalRushRetailPickupInput, (i2 & 2) != 0 ? null : retrieveLocalRushRetailReturnInput);
    }

    public static /* synthetic */ RetrieveLocalRushRetailInput copy$default(RetrieveLocalRushRetailInput retrieveLocalRushRetailInput, RetrieveLocalRushRetailPickupInput retrieveLocalRushRetailPickupInput, RetrieveLocalRushRetailReturnInput retrieveLocalRushRetailReturnInput, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            retrieveLocalRushRetailPickupInput = retrieveLocalRushRetailInput.pickupInput;
        }
        if ((i2 & 2) != 0) {
            retrieveLocalRushRetailReturnInput = retrieveLocalRushRetailInput.returnInput;
        }
        return retrieveLocalRushRetailInput.copy(retrieveLocalRushRetailPickupInput, retrieveLocalRushRetailReturnInput);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final RetrieveLocalRushRetailPickupInput getPickupInput() {
        return this.pickupInput;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RetrieveLocalRushRetailReturnInput getReturnInput() {
        return this.returnInput;
    }

    public final RetrieveLocalRushRetailInput copy(RetrieveLocalRushRetailPickupInput pickupInput, RetrieveLocalRushRetailReturnInput returnInput) {
        return new RetrieveLocalRushRetailInput(pickupInput, returnInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RetrieveLocalRushRetailInput)) {
            return false;
        }
        RetrieveLocalRushRetailInput retrieveLocalRushRetailInput = (RetrieveLocalRushRetailInput) other;
        return Intrinsics.areEqual(this.pickupInput, retrieveLocalRushRetailInput.pickupInput) && Intrinsics.areEqual(this.returnInput, retrieveLocalRushRetailInput.returnInput);
    }

    public final RetrieveLocalRushRetailPickupInput getPickupInput() {
        return this.pickupInput;
    }

    public final RetrieveLocalRushRetailReturnInput getReturnInput() {
        return this.returnInput;
    }

    public int hashCode() {
        RetrieveLocalRushRetailPickupInput retrieveLocalRushRetailPickupInput = this.pickupInput;
        int iHashCode = (retrieveLocalRushRetailPickupInput == null ? 0 : retrieveLocalRushRetailPickupInput.hashCode()) * 31;
        RetrieveLocalRushRetailReturnInput retrieveLocalRushRetailReturnInput = this.returnInput;
        return iHashCode + (retrieveLocalRushRetailReturnInput != null ? retrieveLocalRushRetailReturnInput.hashCode() : 0);
    }

    public String toString() {
        return "RetrieveLocalRushRetailInput(pickupInput=" + this.pickupInput + ", returnInput=" + this.returnInput + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
