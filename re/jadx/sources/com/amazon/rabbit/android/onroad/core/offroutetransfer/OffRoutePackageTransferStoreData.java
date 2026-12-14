package com.amazon.rabbit.android.onroad.core.offroutetransfer;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffRoutePackageTransferData.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/offroutetransfer/OffRoutePackageTransferStoreData;", "", "transporterData", "", "", "Lcom/amazon/rabbit/android/onroad/core/offroutetransfer/OffRoutePackageTransferData;", "<init>", "(Ljava/util/Map;)V", "getTransporterData", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OffRoutePackageTransferStoreData {
    private final Map<String, OffRoutePackageTransferData> transporterData;

    /* JADX WARN: Multi-variable type inference failed */
    public OffRoutePackageTransferStoreData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public OffRoutePackageTransferStoreData(Map<String, OffRoutePackageTransferData> map) {
        this.transporterData = map;
    }

    public /* synthetic */ OffRoutePackageTransferStoreData(Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OffRoutePackageTransferStoreData copy$default(OffRoutePackageTransferStoreData offRoutePackageTransferStoreData, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = offRoutePackageTransferStoreData.transporterData;
        }
        return offRoutePackageTransferStoreData.copy(map);
    }

    public final Map<String, OffRoutePackageTransferData> component1() {
        return this.transporterData;
    }

    public final OffRoutePackageTransferStoreData copy(Map<String, OffRoutePackageTransferData> transporterData) {
        return new OffRoutePackageTransferStoreData(transporterData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OffRoutePackageTransferStoreData) && Intrinsics.areEqual(this.transporterData, ((OffRoutePackageTransferStoreData) other).transporterData);
    }

    public final Map<String, OffRoutePackageTransferData> getTransporterData() {
        return this.transporterData;
    }

    public int hashCode() {
        Map<String, OffRoutePackageTransferData> map = this.transporterData;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("OffRoutePackageTransferStoreData(transporterData=", CrashDetailKeys.CLOSED_PARENTHESIS, this.transporterData);
    }
}
