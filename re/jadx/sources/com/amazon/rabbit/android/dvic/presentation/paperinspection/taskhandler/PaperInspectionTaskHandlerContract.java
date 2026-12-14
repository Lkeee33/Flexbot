package com.amazon.rabbit.android.dvic.presentation.paperinspection.taskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaperInspectionTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\rJ\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0004\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/paperinspection/taskhandler/PaperInspectionTaskHandlerContract;", "", "isPreTrip", "", "isSwitchVehicle", "<init>", "(ZLjava/lang/Boolean;)V", "()Z", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(ZLjava/lang/Boolean;)Lcom/amazon/rabbit/android/dvic/presentation/paperinspection/taskhandler/PaperInspectionTaskHandlerContract;", "equals", "other", "hashCode", "", "toString", "", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PaperInspectionTaskHandlerContract {
    public static final int $stable = 0;
    private final boolean isPreTrip;
    private final Boolean isSwitchVehicle;

    public PaperInspectionTaskHandlerContract(boolean z2, Boolean bool) {
        this.isPreTrip = z2;
        this.isSwitchVehicle = bool;
    }

    public /* synthetic */ PaperInspectionTaskHandlerContract(boolean z2, Boolean bool, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, (i2 & 2) != 0 ? null : bool);
    }

    public static /* synthetic */ PaperInspectionTaskHandlerContract copy$default(PaperInspectionTaskHandlerContract paperInspectionTaskHandlerContract, boolean z2, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = paperInspectionTaskHandlerContract.isPreTrip;
        }
        if ((i2 & 2) != 0) {
            bool = paperInspectionTaskHandlerContract.isSwitchVehicle;
        }
        return paperInspectionTaskHandlerContract.copy(z2, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsPreTrip() {
        return this.isPreTrip;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getIsSwitchVehicle() {
        return this.isSwitchVehicle;
    }

    public final PaperInspectionTaskHandlerContract copy(boolean isPreTrip, Boolean isSwitchVehicle) {
        return new PaperInspectionTaskHandlerContract(isPreTrip, isSwitchVehicle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaperInspectionTaskHandlerContract)) {
            return false;
        }
        PaperInspectionTaskHandlerContract paperInspectionTaskHandlerContract = (PaperInspectionTaskHandlerContract) other;
        return this.isPreTrip == paperInspectionTaskHandlerContract.isPreTrip && Intrinsics.areEqual(this.isSwitchVehicle, paperInspectionTaskHandlerContract.isSwitchVehicle);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isPreTrip) * 31;
        Boolean bool = this.isSwitchVehicle;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final boolean isPreTrip() {
        return this.isPreTrip;
    }

    public final Boolean isSwitchVehicle() {
        return this.isSwitchVehicle;
    }

    public String toString() {
        return "PaperInspectionTaskHandlerContract(isPreTrip=" + this.isPreTrip + ", isSwitchVehicle=" + this.isSwitchVehicle + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
