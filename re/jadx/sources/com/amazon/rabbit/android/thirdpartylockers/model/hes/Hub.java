package com.amazon.rabbit.android.thirdpartylockers.model.hes;

import com.amazon.rabbit.android.data.deg.PlaceEnrichmentDaoImpl;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HesCommonModels.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Hub;", "", "hubId", "", PlaceEnrichmentDaoImpl.COL_PLACE_ADDRESS, "Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Address;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Address;)V", "getHubId", "()Ljava/lang/String;", "getAddress", "()Lcom/amazon/rabbit/android/thirdpartylockers/model/hes/Address;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroid3PLockers_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Hub {
    private final Address address;
    private final String hubId;

    /* JADX WARN: Multi-variable type inference failed */
    public Hub() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public Hub(String str, Address address) {
        this.hubId = str;
        this.address = address;
    }

    public /* synthetic */ Hub(String str, Address address, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : address);
    }

    public static /* synthetic */ Hub copy$default(Hub hub, String str, Address address, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = hub.hubId;
        }
        if ((i2 & 2) != 0) {
            address = hub.address;
        }
        return hub.copy(str, address);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHubId() {
        return this.hubId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    public final Hub copy(String hubId, Address address) {
        return new Hub(hubId, address);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Hub)) {
            return false;
        }
        Hub hub = (Hub) other;
        return Intrinsics.areEqual(this.hubId, hub.hubId) && Intrinsics.areEqual(this.address, hub.address);
    }

    public final Address getAddress() {
        return this.address;
    }

    public final String getHubId() {
        return this.hubId;
    }

    public int hashCode() {
        String str = this.hubId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Address address = this.address;
        return iHashCode + (address != null ? address.hashCode() : 0);
    }

    public String toString() {
        return "Hub(hubId=" + this.hubId + ", address=" + this.address + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
