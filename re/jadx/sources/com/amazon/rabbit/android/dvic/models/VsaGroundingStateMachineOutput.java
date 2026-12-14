package com.amazon.rabbit.android.dvic.models;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DVICStateMachineDataModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/android/dvic/models/VsaGroundingStateMachineOutput;", "", "vin", "", "endState", "Lcom/amazon/rabbit/android/dvic/models/EndState;", "vehicleStatus", "Lcom/amazon/rabbit/android/dvic/models/WrappedResponse;", "vehicleStatusFailed", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/models/EndState;Lcom/amazon/rabbit/android/dvic/models/WrappedResponse;Lcom/amazon/rabbit/android/dvic/models/WrappedResponse;)V", "getVin", "()Ljava/lang/String;", "getEndState", "()Lcom/amazon/rabbit/android/dvic/models/EndState;", "getVehicleStatus", "()Lcom/amazon/rabbit/android/dvic/models/WrappedResponse;", "getVehicleStatusFailed", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VsaGroundingStateMachineOutput {
    public static final int $stable = 8;
    private final EndState endState;
    private final WrappedResponse vehicleStatus;
    private final WrappedResponse vehicleStatusFailed;
    private final String vin;

    public VsaGroundingStateMachineOutput() {
        this(null, null, null, null, 15, null);
    }

    public VsaGroundingStateMachineOutput(String str, EndState endState, WrappedResponse wrappedResponse, WrappedResponse wrappedResponse2) {
        this.vin = str;
        this.endState = endState;
        this.vehicleStatus = wrappedResponse;
        this.vehicleStatusFailed = wrappedResponse2;
    }

    public /* synthetic */ VsaGroundingStateMachineOutput(String str, EndState endState, WrappedResponse wrappedResponse, WrappedResponse wrappedResponse2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : endState, (i2 & 4) != 0 ? null : wrappedResponse, (i2 & 8) != 0 ? null : wrappedResponse2);
    }

    public static /* synthetic */ VsaGroundingStateMachineOutput copy$default(VsaGroundingStateMachineOutput vsaGroundingStateMachineOutput, String str, EndState endState, WrappedResponse wrappedResponse, WrappedResponse wrappedResponse2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = vsaGroundingStateMachineOutput.vin;
        }
        if ((i2 & 2) != 0) {
            endState = vsaGroundingStateMachineOutput.endState;
        }
        if ((i2 & 4) != 0) {
            wrappedResponse = vsaGroundingStateMachineOutput.vehicleStatus;
        }
        if ((i2 & 8) != 0) {
            wrappedResponse2 = vsaGroundingStateMachineOutput.vehicleStatusFailed;
        }
        return vsaGroundingStateMachineOutput.copy(str, endState, wrappedResponse, wrappedResponse2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EndState getEndState() {
        return this.endState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WrappedResponse getVehicleStatus() {
        return this.vehicleStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WrappedResponse getVehicleStatusFailed() {
        return this.vehicleStatusFailed;
    }

    public final VsaGroundingStateMachineOutput copy(String vin, EndState endState, WrappedResponse vehicleStatus, WrappedResponse vehicleStatusFailed) {
        return new VsaGroundingStateMachineOutput(vin, endState, vehicleStatus, vehicleStatusFailed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VsaGroundingStateMachineOutput)) {
            return false;
        }
        VsaGroundingStateMachineOutput vsaGroundingStateMachineOutput = (VsaGroundingStateMachineOutput) other;
        return Intrinsics.areEqual(this.vin, vsaGroundingStateMachineOutput.vin) && Intrinsics.areEqual(this.endState, vsaGroundingStateMachineOutput.endState) && Intrinsics.areEqual(this.vehicleStatus, vsaGroundingStateMachineOutput.vehicleStatus) && Intrinsics.areEqual(this.vehicleStatusFailed, vsaGroundingStateMachineOutput.vehicleStatusFailed);
    }

    public final EndState getEndState() {
        return this.endState;
    }

    public final WrappedResponse getVehicleStatus() {
        return this.vehicleStatus;
    }

    public final WrappedResponse getVehicleStatusFailed() {
        return this.vehicleStatusFailed;
    }

    public final String getVin() {
        return this.vin;
    }

    public int hashCode() {
        String str = this.vin;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        EndState endState = this.endState;
        int iHashCode2 = (iHashCode + (endState == null ? 0 : endState.hashCode())) * 31;
        WrappedResponse wrappedResponse = this.vehicleStatus;
        int iHashCode3 = (iHashCode2 + (wrappedResponse == null ? 0 : wrappedResponse.hashCode())) * 31;
        WrappedResponse wrappedResponse2 = this.vehicleStatusFailed;
        return iHashCode3 + (wrappedResponse2 != null ? wrappedResponse2.hashCode() : 0);
    }

    public String toString() {
        return "VsaGroundingStateMachineOutput(vin=" + this.vin + ", endState=" + this.endState + ", vehicleStatus=" + this.vehicleStatus + ", vehicleStatusFailed=" + this.vehicleStatusFailed + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
