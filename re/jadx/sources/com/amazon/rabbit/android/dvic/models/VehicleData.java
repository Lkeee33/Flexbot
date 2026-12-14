package com.amazon.rabbit.android.dvic.models;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VehicleData.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/dvic/models/VehicleData;", "", "gvwrClass", "", "serviceTier", "vehicleOperationalStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getGvwrClass", "()Ljava/lang/String;", "getServiceTier", "getVehicleOperationalStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VehicleData {
    public static final int $stable = 0;
    private final String gvwrClass;
    private final String serviceTier;
    private final String vehicleOperationalStatus;

    public VehicleData(String str, String str2, String str3) {
        this.gvwrClass = str;
        this.serviceTier = str2;
        this.vehicleOperationalStatus = str3;
    }

    public static /* synthetic */ VehicleData copy$default(VehicleData vehicleData, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = vehicleData.gvwrClass;
        }
        if ((i2 & 2) != 0) {
            str2 = vehicleData.serviceTier;
        }
        if ((i2 & 4) != 0) {
            str3 = vehicleData.vehicleOperationalStatus;
        }
        return vehicleData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGvwrClass() {
        return this.gvwrClass;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServiceTier() {
        return this.serviceTier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVehicleOperationalStatus() {
        return this.vehicleOperationalStatus;
    }

    public final VehicleData copy(String gvwrClass, String serviceTier, String vehicleOperationalStatus) {
        return new VehicleData(gvwrClass, serviceTier, vehicleOperationalStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleData)) {
            return false;
        }
        VehicleData vehicleData = (VehicleData) other;
        return Intrinsics.areEqual(this.gvwrClass, vehicleData.gvwrClass) && Intrinsics.areEqual(this.serviceTier, vehicleData.serviceTier) && Intrinsics.areEqual(this.vehicleOperationalStatus, vehicleData.vehicleOperationalStatus);
    }

    public final String getGvwrClass() {
        return this.gvwrClass;
    }

    public final String getServiceTier() {
        return this.serviceTier;
    }

    public final String getVehicleOperationalStatus() {
        return this.vehicleOperationalStatus;
    }

    public int hashCode() {
        String str = this.gvwrClass;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.serviceTier;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vehicleOperationalStatus;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.gvwrClass;
        String str2 = this.serviceTier;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("VehicleData(gvwrClass=", str, ", serviceTier=", str2, ", vehicleOperationalStatus="), this.vehicleOperationalStatus, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
