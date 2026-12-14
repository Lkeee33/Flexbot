package com.amazon.rabbit.android.accesspoints.business.counters.recordextrahaulpickupawarevalues;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.scanpackages.ScanStatus;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecordExtraHaulPickupAwareValuesContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/business/counters/recordextrahaulpickupawarevalues/RecordExtraHaulPickupAwareValuesContract;", "", "extraHaulPickupAwareValues", "", "", "Lcom/amazon/rabbit/android/onroad/core/scanpackages/ScanStatus$EXTRA_HAUL_PICKUP_AWARE;", "<init>", "(Ljava/util/Map;)V", "getExtraHaulPickupAwareValues", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecordExtraHaulPickupAwareValuesContract {
    private final Map<String, ScanStatus.EXTRA_HAUL_PICKUP_AWARE> extraHaulPickupAwareValues;

    public RecordExtraHaulPickupAwareValuesContract(Map<String, ScanStatus.EXTRA_HAUL_PICKUP_AWARE> extraHaulPickupAwareValues) {
        Intrinsics.checkNotNullParameter(extraHaulPickupAwareValues, "extraHaulPickupAwareValues");
        this.extraHaulPickupAwareValues = extraHaulPickupAwareValues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RecordExtraHaulPickupAwareValuesContract copy$default(RecordExtraHaulPickupAwareValuesContract recordExtraHaulPickupAwareValuesContract, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = recordExtraHaulPickupAwareValuesContract.extraHaulPickupAwareValues;
        }
        return recordExtraHaulPickupAwareValuesContract.copy(map);
    }

    public final Map<String, ScanStatus.EXTRA_HAUL_PICKUP_AWARE> component1() {
        return this.extraHaulPickupAwareValues;
    }

    public final RecordExtraHaulPickupAwareValuesContract copy(Map<String, ScanStatus.EXTRA_HAUL_PICKUP_AWARE> extraHaulPickupAwareValues) {
        Intrinsics.checkNotNullParameter(extraHaulPickupAwareValues, "extraHaulPickupAwareValues");
        return new RecordExtraHaulPickupAwareValuesContract(extraHaulPickupAwareValues);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RecordExtraHaulPickupAwareValuesContract) && Intrinsics.areEqual(this.extraHaulPickupAwareValues, ((RecordExtraHaulPickupAwareValuesContract) other).extraHaulPickupAwareValues);
    }

    public final Map<String, ScanStatus.EXTRA_HAUL_PICKUP_AWARE> getExtraHaulPickupAwareValues() {
        return this.extraHaulPickupAwareValues;
    }

    public int hashCode() {
        return this.extraHaulPickupAwareValues.hashCode();
    }

    public String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("RecordExtraHaulPickupAwareValuesContract(extraHaulPickupAwareValues=", CrashDetailKeys.CLOSED_PARENTHESIS, this.extraHaulPickupAwareValues);
    }
}
