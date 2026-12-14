package com.amazon.rabbit.android.dvic.presentation.dvicposttrip;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.models.VehicleType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DvicPostTripContract.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/dvic/presentation/dvicposttrip/DvicPostTripContract;", "", "vehicleOperationalStatus", "", "vehicleType", "Lcom/amazon/rabbit/android/dvic/models/VehicleType;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/dvic/models/VehicleType;)V", "getVehicleOperationalStatus", "()Ljava/lang/String;", "getVehicleType", "()Lcom/amazon/rabbit/android/dvic/models/VehicleType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DvicPostTripContract {
    public static final int $stable = 0;
    private final String vehicleOperationalStatus;
    private final VehicleType vehicleType;

    public DvicPostTripContract(String vehicleOperationalStatus, VehicleType vehicleType) {
        Intrinsics.checkNotNullParameter(vehicleOperationalStatus, "vehicleOperationalStatus");
        this.vehicleOperationalStatus = vehicleOperationalStatus;
        this.vehicleType = vehicleType;
    }

    public static /* synthetic */ DvicPostTripContract copy$default(DvicPostTripContract dvicPostTripContract, String str, VehicleType vehicleType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dvicPostTripContract.vehicleOperationalStatus;
        }
        if ((i2 & 2) != 0) {
            vehicleType = dvicPostTripContract.vehicleType;
        }
        return dvicPostTripContract.copy(str, vehicleType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVehicleOperationalStatus() {
        return this.vehicleOperationalStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VehicleType getVehicleType() {
        return this.vehicleType;
    }

    public final DvicPostTripContract copy(String vehicleOperationalStatus, VehicleType vehicleType) {
        Intrinsics.checkNotNullParameter(vehicleOperationalStatus, "vehicleOperationalStatus");
        return new DvicPostTripContract(vehicleOperationalStatus, vehicleType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DvicPostTripContract)) {
            return false;
        }
        DvicPostTripContract dvicPostTripContract = (DvicPostTripContract) other;
        return Intrinsics.areEqual(this.vehicleOperationalStatus, dvicPostTripContract.vehicleOperationalStatus) && this.vehicleType == dvicPostTripContract.vehicleType;
    }

    public final String getVehicleOperationalStatus() {
        return this.vehicleOperationalStatus;
    }

    public final VehicleType getVehicleType() {
        return this.vehicleType;
    }

    public int hashCode() {
        int iHashCode = this.vehicleOperationalStatus.hashCode() * 31;
        VehicleType vehicleType = this.vehicleType;
        return iHashCode + (vehicleType == null ? 0 : vehicleType.hashCode());
    }

    public String toString() {
        return "DvicPostTripContract(vehicleOperationalStatus=" + this.vehicleOperationalStatus + ", vehicleType=" + this.vehicleType + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
