package com.amazon.rabbit.android.data.model;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupScanConstraintsEnrichment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003HÆ\u0003J%\u0010\u000b\u001a\u00020\u00002\u001a\b\u0002\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/data/model/PickupScanConstraintsDataBlobItem;", "", "scanTypeMap", "", "", "", "<init>", "(Ljava/util/Map;)V", "getScanTypeMap", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupScanConstraintsDataBlobItem {
    private final Map<String, List<String>> scanTypeMap;

    /* JADX WARN: Multi-variable type inference failed */
    public PickupScanConstraintsDataBlobItem(Map<String, ? extends List<String>> scanTypeMap) {
        Intrinsics.checkNotNullParameter(scanTypeMap, "scanTypeMap");
        this.scanTypeMap = scanTypeMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PickupScanConstraintsDataBlobItem copy$default(PickupScanConstraintsDataBlobItem pickupScanConstraintsDataBlobItem, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = pickupScanConstraintsDataBlobItem.scanTypeMap;
        }
        return pickupScanConstraintsDataBlobItem.copy(map);
    }

    public final Map<String, List<String>> component1() {
        return this.scanTypeMap;
    }

    public final PickupScanConstraintsDataBlobItem copy(Map<String, ? extends List<String>> scanTypeMap) {
        Intrinsics.checkNotNullParameter(scanTypeMap, "scanTypeMap");
        return new PickupScanConstraintsDataBlobItem(scanTypeMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PickupScanConstraintsDataBlobItem) && Intrinsics.areEqual(this.scanTypeMap, ((PickupScanConstraintsDataBlobItem) other).scanTypeMap);
    }

    public final Map<String, List<String>> getScanTypeMap() {
        return this.scanTypeMap;
    }

    public int hashCode() {
        return this.scanTypeMap.hashCode();
    }

    public String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("PickupScanConstraintsDataBlobItem(scanTypeMap=", CrashDetailKeys.CLOSED_PARENTHESIS, this.scanTypeMap);
    }
}
