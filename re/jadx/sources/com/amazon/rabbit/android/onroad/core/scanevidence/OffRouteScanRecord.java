package com.amazon.rabbit.android.onroad.core.scanevidence;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanEvidenceData.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanevidence/OffRouteScanRecord;", "", "records", "", "", "", "routeId", "<init>", "(Ljava/util/Map;Ljava/lang/String;)V", "getRecords", "()Ljava/util/Map;", "getRouteId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OffRouteScanRecord {
    private final Map<String, Long> records;
    private final String routeId;

    /* JADX WARN: Multi-variable type inference failed */
    public OffRouteScanRecord() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public OffRouteScanRecord(Map<String, Long> records, String str) {
        Intrinsics.checkNotNullParameter(records, "records");
        this.records = records;
        this.routeId = str;
    }

    public /* synthetic */ OffRouteScanRecord(Map map, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i2 & 2) != 0 ? null : str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OffRouteScanRecord copy$default(OffRouteScanRecord offRouteScanRecord, Map map, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = offRouteScanRecord.records;
        }
        if ((i2 & 2) != 0) {
            str = offRouteScanRecord.routeId;
        }
        return offRouteScanRecord.copy(map, str);
    }

    public final Map<String, Long> component1() {
        return this.records;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    public final OffRouteScanRecord copy(Map<String, Long> records, String routeId) {
        Intrinsics.checkNotNullParameter(records, "records");
        return new OffRouteScanRecord(records, routeId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OffRouteScanRecord)) {
            return false;
        }
        OffRouteScanRecord offRouteScanRecord = (OffRouteScanRecord) other;
        return Intrinsics.areEqual(this.records, offRouteScanRecord.records) && Intrinsics.areEqual(this.routeId, offRouteScanRecord.routeId);
    }

    public final Map<String, Long> getRecords() {
        return this.records;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public int hashCode() {
        int iHashCode = this.records.hashCode() * 31;
        String str = this.routeId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "OffRouteScanRecord(records=" + this.records + ", routeId=" + this.routeId + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
