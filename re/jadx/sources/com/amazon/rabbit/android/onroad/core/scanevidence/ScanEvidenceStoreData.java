package com.amazon.rabbit.android.onroad.core.scanevidence;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanEvidenceData.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0004HÖ\u0081\u0004R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanevidence/ScanEvidenceStoreData;", "", "partitions", "", "", "Lcom/amazon/rabbit/android/onroad/core/scanevidence/ScanEvidenceData;", "<init>", "(Ljava/util/Map;)V", "getPartitions", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanEvidenceStoreData {
    private final Map<String, ScanEvidenceData> partitions;

    /* JADX WARN: Multi-variable type inference failed */
    public ScanEvidenceStoreData() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public ScanEvidenceStoreData(Map<String, ScanEvidenceData> map) {
        this.partitions = map;
    }

    public /* synthetic */ ScanEvidenceStoreData(Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScanEvidenceStoreData copy$default(ScanEvidenceStoreData scanEvidenceStoreData, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = scanEvidenceStoreData.partitions;
        }
        return scanEvidenceStoreData.copy(map);
    }

    public final Map<String, ScanEvidenceData> component1() {
        return this.partitions;
    }

    public final ScanEvidenceStoreData copy(Map<String, ScanEvidenceData> partitions) {
        return new ScanEvidenceStoreData(partitions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ScanEvidenceStoreData) && Intrinsics.areEqual(this.partitions, ((ScanEvidenceStoreData) other).partitions);
    }

    public final Map<String, ScanEvidenceData> getPartitions() {
        return this.partitions;
    }

    public int hashCode() {
        Map<String, ScanEvidenceData> map = this.partitions;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        return DoubleList$$ExternalSyntheticOutline1.m("ScanEvidenceStoreData(partitions=", CrashDetailKeys.CLOSED_PARENTHESIS, this.partitions);
    }
}
