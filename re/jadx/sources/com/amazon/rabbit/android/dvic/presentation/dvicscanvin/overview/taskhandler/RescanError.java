package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.overview.taskhandler;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.dvic.models.VehicleData;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanVINOverviewTaskHandlerContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/taskhandler/RescanError;", "", DVICStateMachineParams.RESCAN_ERROR_TYPE, "", DVICStateMachineParams.VEHICLE_DATA, "Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/models/VehicleData;)V", "getRescanErrorType", "()Ljava/lang/String;", "getVehicleData", "()Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RescanError {
    public static final int $stable = 0;
    private final String rescanErrorType;
    private final VehicleData vehicleData;

    public RescanError(String str, VehicleData vehicleData) {
        this.rescanErrorType = str;
        this.vehicleData = vehicleData;
    }

    public static /* synthetic */ RescanError copy$default(RescanError rescanError, String str, VehicleData vehicleData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = rescanError.rescanErrorType;
        }
        if ((i2 & 2) != 0) {
            vehicleData = rescanError.vehicleData;
        }
        return rescanError.copy(str, vehicleData);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRescanErrorType() {
        return this.rescanErrorType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VehicleData getVehicleData() {
        return this.vehicleData;
    }

    public final RescanError copy(String rescanErrorType, VehicleData vehicleData) {
        return new RescanError(rescanErrorType, vehicleData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RescanError)) {
            return false;
        }
        RescanError rescanError = (RescanError) other;
        return Intrinsics.areEqual(this.rescanErrorType, rescanError.rescanErrorType) && Intrinsics.areEqual(this.vehicleData, rescanError.vehicleData);
    }

    public final String getRescanErrorType() {
        return this.rescanErrorType;
    }

    public final VehicleData getVehicleData() {
        return this.vehicleData;
    }

    public int hashCode() {
        String str = this.rescanErrorType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        VehicleData vehicleData = this.vehicleData;
        return iHashCode + (vehicleData != null ? vehicleData.hashCode() : 0);
    }

    public String toString() {
        return "RescanError(rescanErrorType=" + this.rescanErrorType + ", vehicleData=" + this.vehicleData + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
