package com.amazon.rabbit.android.dvic.presentation.dvicscanvin.overview;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.dvic.models.VehicleType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanVINOverviewContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u000fJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÀ\u0003¢\u0006\u0002\b\u0013J+\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicscanvin/overview/ScanVINOverviewContract;", "", "transporterId", "", DVICStateMachineParams.RESCAN_ERROR_TYPE, "vehicleType", "Lcom/amazon/rabbit/android/dvic/models/VehicleType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/models/VehicleType;)V", "getTransporterId$RabbitDriverToVehicle_Android_release", "()Ljava/lang/String;", "getRescanErrorType$RabbitDriverToVehicle_Android_release", "getVehicleType$RabbitDriverToVehicle_Android_release", "()Lcom/amazon/rabbit/android/dvic/models/VehicleType;", "component1", "component1$RabbitDriverToVehicle_Android_release", "component2", "component2$RabbitDriverToVehicle_Android_release", "component3", "component3$RabbitDriverToVehicle_Android_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanVINOverviewContract {
    public static final int $stable = 0;
    private final String rescanErrorType;
    private final String transporterId;
    private final VehicleType vehicleType;

    public ScanVINOverviewContract(String transporterId, String str, VehicleType vehicleType) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        this.transporterId = transporterId;
        this.rescanErrorType = str;
        this.vehicleType = vehicleType;
    }

    public /* synthetic */ ScanVINOverviewContract(String str, String str2, VehicleType vehicleType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2, vehicleType);
    }

    public static /* synthetic */ ScanVINOverviewContract copy$default(ScanVINOverviewContract scanVINOverviewContract, String str, String str2, VehicleType vehicleType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanVINOverviewContract.transporterId;
        }
        if ((i2 & 2) != 0) {
            str2 = scanVINOverviewContract.rescanErrorType;
        }
        if ((i2 & 4) != 0) {
            vehicleType = scanVINOverviewContract.vehicleType;
        }
        return scanVINOverviewContract.copy(str, str2, vehicleType);
    }

    /* JADX INFO: renamed from: component1$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    /* JADX INFO: renamed from: component2$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final String getRescanErrorType() {
        return this.rescanErrorType;
    }

    /* JADX INFO: renamed from: component3$RabbitDriverToVehicle_Android_release, reason: from getter */
    public final VehicleType getVehicleType() {
        return this.vehicleType;
    }

    public final ScanVINOverviewContract copy(String transporterId, String rescanErrorType, VehicleType vehicleType) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        return new ScanVINOverviewContract(transporterId, rescanErrorType, vehicleType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanVINOverviewContract)) {
            return false;
        }
        ScanVINOverviewContract scanVINOverviewContract = (ScanVINOverviewContract) other;
        return Intrinsics.areEqual(this.transporterId, scanVINOverviewContract.transporterId) && Intrinsics.areEqual(this.rescanErrorType, scanVINOverviewContract.rescanErrorType) && this.vehicleType == scanVINOverviewContract.vehicleType;
    }

    public final String getRescanErrorType$RabbitDriverToVehicle_Android_release() {
        return this.rescanErrorType;
    }

    public final String getTransporterId$RabbitDriverToVehicle_Android_release() {
        return this.transporterId;
    }

    public final VehicleType getVehicleType$RabbitDriverToVehicle_Android_release() {
        return this.vehicleType;
    }

    public int hashCode() {
        int iHashCode = this.transporterId.hashCode() * 31;
        String str = this.rescanErrorType;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        VehicleType vehicleType = this.vehicleType;
        return iHashCode2 + (vehicleType != null ? vehicleType.hashCode() : 0);
    }

    public String toString() {
        String str = this.transporterId;
        String str2 = this.rescanErrorType;
        VehicleType vehicleType = this.vehicleType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ScanVINOverviewContract(transporterId=", str, ", rescanErrorType=", str2, ", vehicleType=");
        sbM.append(vehicleType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
