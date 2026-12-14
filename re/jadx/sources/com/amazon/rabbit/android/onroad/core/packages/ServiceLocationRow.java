package com.amazon.rabbit.android.onroad.core.packages;

import a.Q$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.treeadapter.TreeNodeValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageTreeRows.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/ServiceLocationRow;", "Lcom/amazon/treeadapter/TreeNodeValue;", "parcelId", "", "serviceLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getParcelId", "()Ljava/lang/String;", "getServiceLocation", "isSameItemAs", "", "other", "", "component1", "component2", "copy", "equals", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServiceLocationRow implements TreeNodeValue {
    private final String parcelId;
    private final String serviceLocation;

    public ServiceLocationRow(String parcelId, String serviceLocation) {
        Intrinsics.checkNotNullParameter(parcelId, "parcelId");
        Intrinsics.checkNotNullParameter(serviceLocation, "serviceLocation");
        this.parcelId = parcelId;
        this.serviceLocation = serviceLocation;
    }

    public static /* synthetic */ ServiceLocationRow copy$default(ServiceLocationRow serviceLocationRow, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = serviceLocationRow.parcelId;
        }
        if ((i2 & 2) != 0) {
            str2 = serviceLocationRow.serviceLocation;
        }
        return serviceLocationRow.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getParcelId() {
        return this.parcelId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServiceLocation() {
        return this.serviceLocation;
    }

    public final ServiceLocationRow copy(String parcelId, String serviceLocation) {
        Intrinsics.checkNotNullParameter(parcelId, "parcelId");
        Intrinsics.checkNotNullParameter(serviceLocation, "serviceLocation");
        return new ServiceLocationRow(parcelId, serviceLocation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceLocationRow)) {
            return false;
        }
        ServiceLocationRow serviceLocationRow = (ServiceLocationRow) other;
        return Intrinsics.areEqual(this.parcelId, serviceLocationRow.parcelId) && Intrinsics.areEqual(this.serviceLocation, serviceLocationRow.serviceLocation);
    }

    public final String getParcelId() {
        return this.parcelId;
    }

    public final String getServiceLocation() {
        return this.serviceLocation;
    }

    public int hashCode() {
        return this.serviceLocation.hashCode() + (this.parcelId.hashCode() * 31);
    }

    @Override // com.amazon.treeadapter.TreeNodeValue
    public boolean isSameItemAs(Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return (other instanceof ServiceLocationRow) && Intrinsics.areEqual(this.parcelId, ((ServiceLocationRow) other).parcelId);
    }

    public String toString() {
        return Q$$ExternalSyntheticOutline0.m("ServiceLocationRow(parcelId=", this.parcelId, ", serviceLocation=", this.serviceLocation, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
