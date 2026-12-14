package com.amazon.rabbit.android.accesspoints.business.elockers.openslot;

import a.D$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerOpenSlotFailureReason;
import com.amazon.rabbit.android.accesspoints.data.elockers.ELockerSlotStatus;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OpenELockerSlotContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0005HÀ\u0003¢\u0006\u0002\b\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÀ\u0003¢\u0006\u0002\b\u001dJ\u000e\u0010\u001e\u001a\u00020\tHÀ\u0003¢\u0006\u0002\b\u001fJ\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u000bHÀ\u0003¢\u0006\u0002\b!JE\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bHÆ\u0001J\u0014\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0007HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006("}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/elockers/openslot/OpenELockerSlotResult;", "", "lockerStatus", "Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerSlotStatus;", "failureReason", "Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerOpenSlotFailureReason;", "failureSubState", "", "isLockerConnected", "", "scannableIdsInSlot", "", "<init>", "(Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerSlotStatus;Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerOpenSlotFailureReason;Ljava/lang/String;ZLjava/util/List;)V", "getLockerStatus$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerSlotStatus;", "getFailureReason$RabbitAndroidAccessPoints_release", "()Lcom/amazon/rabbit/android/accesspoints/data/elockers/ELockerOpenSlotFailureReason;", "getFailureSubState$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "isLockerConnected$RabbitAndroidAccessPoints_release", "()Z", "getScannableIdsInSlot$RabbitAndroidAccessPoints_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "component5", "component5$RabbitAndroidAccessPoints_release", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OpenELockerSlotResult {
    private final ELockerOpenSlotFailureReason failureReason;
    private final String failureSubState;
    private final boolean isLockerConnected;
    private final ELockerSlotStatus lockerStatus;
    private final List<String> scannableIdsInSlot;

    public OpenELockerSlotResult(ELockerSlotStatus eLockerSlotStatus, ELockerOpenSlotFailureReason failureReason, String str, boolean z2, List<String> scannableIdsInSlot) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(scannableIdsInSlot, "scannableIdsInSlot");
        this.lockerStatus = eLockerSlotStatus;
        this.failureReason = failureReason;
        this.failureSubState = str;
        this.isLockerConnected = z2;
        this.scannableIdsInSlot = scannableIdsInSlot;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OpenELockerSlotResult(ELockerSlotStatus eLockerSlotStatus, ELockerOpenSlotFailureReason eLockerOpenSlotFailureReason, String str, boolean z2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        List<String> scannableIdsInSlot;
        ELockerOpenSlotFailureReason eLockerOpenSlotFailureReason2 = (i2 & 2) != 0 ? ELockerOpenSlotFailureReason.NONE : eLockerOpenSlotFailureReason;
        String str2 = (i2 & 4) != 0 ? null : str;
        boolean z3 = (i2 & 8) != 0 ? true : z2;
        if ((i2 & 16) != 0) {
            list = (eLockerSlotStatus == null || (scannableIdsInSlot = eLockerSlotStatus.getScannableIdsInSlot()) == null) ? CollectionsKt__CollectionsKt.emptyList() : scannableIdsInSlot;
        }
        this(eLockerSlotStatus, eLockerOpenSlotFailureReason2, str2, z3, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OpenELockerSlotResult copy$default(OpenELockerSlotResult openELockerSlotResult, ELockerSlotStatus eLockerSlotStatus, ELockerOpenSlotFailureReason eLockerOpenSlotFailureReason, String str, boolean z2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eLockerSlotStatus = openELockerSlotResult.lockerStatus;
        }
        if ((i2 & 2) != 0) {
            eLockerOpenSlotFailureReason = openELockerSlotResult.failureReason;
        }
        if ((i2 & 4) != 0) {
            str = openELockerSlotResult.failureSubState;
        }
        if ((i2 & 8) != 0) {
            z2 = openELockerSlotResult.isLockerConnected;
        }
        if ((i2 & 16) != 0) {
            list = openELockerSlotResult.scannableIdsInSlot;
        }
        List list2 = list;
        String str2 = str;
        return openELockerSlotResult.copy(eLockerSlotStatus, eLockerOpenSlotFailureReason, str2, z2, list2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final ELockerSlotStatus getLockerStatus() {
        return this.lockerStatus;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final ELockerOpenSlotFailureReason getFailureReason() {
        return this.failureReason;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getFailureSubState() {
        return this.failureSubState;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final boolean getIsLockerConnected() {
        return this.isLockerConnected;
    }

    public final List<String> component5$RabbitAndroidAccessPoints_release() {
        return this.scannableIdsInSlot;
    }

    public final OpenELockerSlotResult copy(ELockerSlotStatus lockerStatus, ELockerOpenSlotFailureReason failureReason, String failureSubState, boolean isLockerConnected, List<String> scannableIdsInSlot) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(scannableIdsInSlot, "scannableIdsInSlot");
        return new OpenELockerSlotResult(lockerStatus, failureReason, failureSubState, isLockerConnected, scannableIdsInSlot);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenELockerSlotResult)) {
            return false;
        }
        OpenELockerSlotResult openELockerSlotResult = (OpenELockerSlotResult) other;
        return Intrinsics.areEqual(this.lockerStatus, openELockerSlotResult.lockerStatus) && this.failureReason == openELockerSlotResult.failureReason && Intrinsics.areEqual(this.failureSubState, openELockerSlotResult.failureSubState) && this.isLockerConnected == openELockerSlotResult.isLockerConnected && Intrinsics.areEqual(this.scannableIdsInSlot, openELockerSlotResult.scannableIdsInSlot);
    }

    public final ELockerOpenSlotFailureReason getFailureReason$RabbitAndroidAccessPoints_release() {
        return this.failureReason;
    }

    public final String getFailureSubState$RabbitAndroidAccessPoints_release() {
        return this.failureSubState;
    }

    public final ELockerSlotStatus getLockerStatus$RabbitAndroidAccessPoints_release() {
        return this.lockerStatus;
    }

    public final List<String> getScannableIdsInSlot$RabbitAndroidAccessPoints_release() {
        return this.scannableIdsInSlot;
    }

    public int hashCode() {
        ELockerSlotStatus eLockerSlotStatus = this.lockerStatus;
        int iHashCode = (this.failureReason.hashCode() + ((eLockerSlotStatus == null ? 0 : eLockerSlotStatus.hashCode()) * 31)) * 31;
        String str = this.failureSubState;
        return this.scannableIdsInSlot.hashCode() + J$$ExternalSyntheticOutline0.m((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.isLockerConnected);
    }

    public final boolean isLockerConnected$RabbitAndroidAccessPoints_release() {
        return this.isLockerConnected;
    }

    public String toString() {
        ELockerSlotStatus eLockerSlotStatus = this.lockerStatus;
        ELockerOpenSlotFailureReason eLockerOpenSlotFailureReason = this.failureReason;
        String str = this.failureSubState;
        boolean z2 = this.isLockerConnected;
        List<String> list = this.scannableIdsInSlot;
        StringBuilder sb = new StringBuilder("OpenELockerSlotResult(lockerStatus=");
        sb.append(eLockerSlotStatus);
        sb.append(", failureReason=");
        sb.append(eLockerOpenSlotFailureReason);
        sb.append(", failureSubState=");
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str, ", isLockerConnected=", ", scannableIdsInSlot=", sb, z2);
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
