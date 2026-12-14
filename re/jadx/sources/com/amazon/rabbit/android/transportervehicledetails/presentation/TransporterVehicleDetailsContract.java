package com.amazon.rabbit.android.transportervehicledetails.presentation;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransporterVehicleDetailsBuilder.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/transportervehicledetails/presentation/TransporterVehicleDetailsContract;", "", "transporterId", "", "<init>", "(Ljava/lang/String;)V", "getTransporterId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitTransporterVehicleDetails-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TransporterVehicleDetailsContract {
    private final String transporterId;

    public TransporterVehicleDetailsContract(String transporterId) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        this.transporterId = transporterId;
    }

    public static /* synthetic */ TransporterVehicleDetailsContract copy$default(TransporterVehicleDetailsContract transporterVehicleDetailsContract, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = transporterVehicleDetailsContract.transporterId;
        }
        return transporterVehicleDetailsContract.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransporterId() {
        return this.transporterId;
    }

    public final TransporterVehicleDetailsContract copy(String transporterId) {
        Intrinsics.checkNotNullParameter(transporterId, "transporterId");
        return new TransporterVehicleDetailsContract(transporterId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TransporterVehicleDetailsContract) && Intrinsics.areEqual(this.transporterId, ((TransporterVehicleDetailsContract) other).transporterId);
    }

    public final String getTransporterId() {
        return this.transporterId;
    }

    public int hashCode() {
        return this.transporterId.hashCode();
    }

    public String toString() {
        return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("TransporterVehicleDetailsContract(transporterId=", this.transporterId, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
