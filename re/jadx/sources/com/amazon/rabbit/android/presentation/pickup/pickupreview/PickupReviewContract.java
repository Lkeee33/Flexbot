package com.amazon.rabbit.android.presentation.pickup.pickupreview;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.data.scan.ScanContextType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.itinerarycontract.tr.TransportObjectReason;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupReviewContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u000eHÆ\u0003Jk\u0010%\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010&\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J\n\u0010*\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001c¨\u0006+"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewContract;", "", "pickedUpTrIds", "Ljava/util/ArrayList;", "", "pickupType", "taskConvertedTrIds", "stopId", "scanContextType", "Lcom/amazon/rabbit/android/data/scan/ScanContextType;", "stopExceptionReason", "Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "unpickupableTrIds", "isScanlessWorkflow", "", "<init>", "(Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Lcom/amazon/rabbit/android/data/scan/ScanContextType;Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;Ljava/util/ArrayList;Z)V", "getPickedUpTrIds", "()Ljava/util/ArrayList;", "getPickupType", "()Ljava/lang/String;", "getTaskConvertedTrIds", "getStopId", "getScanContextType", "()Lcom/amazon/rabbit/android/data/scan/ScanContextType;", "getStopExceptionReason", "()Lcom/amazon/rabbit/itinerarycontract/tr/TransportObjectReason;", "getUnpickupableTrIds", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupReviewContract {
    public static final int $stable = 8;
    private final boolean isScanlessWorkflow;
    private final ArrayList<String> pickedUpTrIds;
    private final String pickupType;
    private final ScanContextType scanContextType;
    private final TransportObjectReason stopExceptionReason;
    private final String stopId;
    private final ArrayList<String> taskConvertedTrIds;
    private final ArrayList<String> unpickupableTrIds;

    public PickupReviewContract(ArrayList<String> pickedUpTrIds, String pickupType, ArrayList<String> taskConvertedTrIds, String stopId, ScanContextType scanContextType, TransportObjectReason stopExceptionReason, ArrayList<String> unpickupableTrIds, boolean z2) {
        Intrinsics.checkNotNullParameter(pickedUpTrIds, "pickedUpTrIds");
        Intrinsics.checkNotNullParameter(pickupType, "pickupType");
        Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(scanContextType, "scanContextType");
        Intrinsics.checkNotNullParameter(stopExceptionReason, "stopExceptionReason");
        Intrinsics.checkNotNullParameter(unpickupableTrIds, "unpickupableTrIds");
        this.pickedUpTrIds = pickedUpTrIds;
        this.pickupType = pickupType;
        this.taskConvertedTrIds = taskConvertedTrIds;
        this.stopId = stopId;
        this.scanContextType = scanContextType;
        this.stopExceptionReason = stopExceptionReason;
        this.unpickupableTrIds = unpickupableTrIds;
        this.isScanlessWorkflow = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickupReviewContract copy$default(PickupReviewContract pickupReviewContract, ArrayList arrayList, String str, ArrayList arrayList2, String str2, ScanContextType scanContextType, TransportObjectReason transportObjectReason, ArrayList arrayList3, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = pickupReviewContract.pickedUpTrIds;
        }
        if ((i2 & 2) != 0) {
            str = pickupReviewContract.pickupType;
        }
        if ((i2 & 4) != 0) {
            arrayList2 = pickupReviewContract.taskConvertedTrIds;
        }
        if ((i2 & 8) != 0) {
            str2 = pickupReviewContract.stopId;
        }
        if ((i2 & 16) != 0) {
            scanContextType = pickupReviewContract.scanContextType;
        }
        if ((i2 & 32) != 0) {
            transportObjectReason = pickupReviewContract.stopExceptionReason;
        }
        if ((i2 & 64) != 0) {
            arrayList3 = pickupReviewContract.unpickupableTrIds;
        }
        if ((i2 & 128) != 0) {
            z2 = pickupReviewContract.isScanlessWorkflow;
        }
        ArrayList arrayList4 = arrayList3;
        boolean z3 = z2;
        ScanContextType scanContextType2 = scanContextType;
        TransportObjectReason transportObjectReason2 = transportObjectReason;
        return pickupReviewContract.copy(arrayList, str, arrayList2, str2, scanContextType2, transportObjectReason2, arrayList4, z3);
    }

    public final ArrayList<String> component1() {
        return this.pickedUpTrIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPickupType() {
        return this.pickupType;
    }

    public final ArrayList<String> component3() {
        return this.taskConvertedTrIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final ScanContextType getScanContextType() {
        return this.scanContextType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TransportObjectReason getStopExceptionReason() {
        return this.stopExceptionReason;
    }

    public final ArrayList<String> component7() {
        return this.unpickupableTrIds;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsScanlessWorkflow() {
        return this.isScanlessWorkflow;
    }

    public final PickupReviewContract copy(ArrayList<String> pickedUpTrIds, String pickupType, ArrayList<String> taskConvertedTrIds, String stopId, ScanContextType scanContextType, TransportObjectReason stopExceptionReason, ArrayList<String> unpickupableTrIds, boolean isScanlessWorkflow) {
        Intrinsics.checkNotNullParameter(pickedUpTrIds, "pickedUpTrIds");
        Intrinsics.checkNotNullParameter(pickupType, "pickupType");
        Intrinsics.checkNotNullParameter(taskConvertedTrIds, "taskConvertedTrIds");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(scanContextType, "scanContextType");
        Intrinsics.checkNotNullParameter(stopExceptionReason, "stopExceptionReason");
        Intrinsics.checkNotNullParameter(unpickupableTrIds, "unpickupableTrIds");
        return new PickupReviewContract(pickedUpTrIds, pickupType, taskConvertedTrIds, stopId, scanContextType, stopExceptionReason, unpickupableTrIds, isScanlessWorkflow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupReviewContract)) {
            return false;
        }
        PickupReviewContract pickupReviewContract = (PickupReviewContract) other;
        return Intrinsics.areEqual(this.pickedUpTrIds, pickupReviewContract.pickedUpTrIds) && Intrinsics.areEqual(this.pickupType, pickupReviewContract.pickupType) && Intrinsics.areEqual(this.taskConvertedTrIds, pickupReviewContract.taskConvertedTrIds) && Intrinsics.areEqual(this.stopId, pickupReviewContract.stopId) && this.scanContextType == pickupReviewContract.scanContextType && this.stopExceptionReason == pickupReviewContract.stopExceptionReason && Intrinsics.areEqual(this.unpickupableTrIds, pickupReviewContract.unpickupableTrIds) && this.isScanlessWorkflow == pickupReviewContract.isScanlessWorkflow;
    }

    public final ArrayList<String> getPickedUpTrIds() {
        return this.pickedUpTrIds;
    }

    public final String getPickupType() {
        return this.pickupType;
    }

    public final ScanContextType getScanContextType() {
        return this.scanContextType;
    }

    public final TransportObjectReason getStopExceptionReason() {
        return this.stopExceptionReason;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final ArrayList<String> getTaskConvertedTrIds() {
        return this.taskConvertedTrIds;
    }

    public final ArrayList<String> getUnpickupableTrIds() {
        return this.unpickupableTrIds;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isScanlessWorkflow) + DescriptorProtos$$ExternalSyntheticOutline0.m(this.unpickupableTrIds, (this.stopExceptionReason.hashCode() + ((this.scanContextType.hashCode() + c$$ExternalSyntheticOutline0.m(DescriptorProtos$$ExternalSyntheticOutline0.m(this.taskConvertedTrIds, c$$ExternalSyntheticOutline0.m(this.pickedUpTrIds.hashCode() * 31, 31, this.pickupType), 31), 31, this.stopId)) * 31)) * 31, 31);
    }

    public final boolean isScanlessWorkflow() {
        return this.isScanlessWorkflow;
    }

    public String toString() {
        return "PickupReviewContract(pickedUpTrIds=" + this.pickedUpTrIds + ", pickupType=" + this.pickupType + ", taskConvertedTrIds=" + this.taskConvertedTrIds + ", stopId=" + this.stopId + ", scanContextType=" + this.scanContextType + ", stopExceptionReason=" + this.stopExceptionReason + ", unpickupableTrIds=" + this.unpickupableTrIds + ", isScanlessWorkflow=" + this.isScanlessWorkflow + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
