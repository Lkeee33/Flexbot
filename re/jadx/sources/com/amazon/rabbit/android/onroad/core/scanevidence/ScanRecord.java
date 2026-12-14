package com.amazon.rabbit.android.onroad.core.scanevidence;

import a.F$$ExternalSyntheticOutline1;
import aws.sdk.kotlin.services.comprehend.serde.DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ScanEvidenceData.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J:\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/scanevidence/ScanRecord;", "", "trId", "", "scanTimestamp", "", "scanLatitude", "", "scanLongitude", "<init>", "(Ljava/lang/String;JLjava/lang/Double;Ljava/lang/Double;)V", "getTrId", "()Ljava/lang/String;", "getScanTimestamp", "()J", "getScanLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getScanLongitude", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;JLjava/lang/Double;Ljava/lang/Double;)Lcom/amazon/rabbit/android/onroad/core/scanevidence/ScanRecord;", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ScanRecord {
    private final Double scanLatitude;
    private final Double scanLongitude;
    private final long scanTimestamp;
    private final String trId;

    public ScanRecord(String trId, long j2, Double d2, Double d3) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        this.trId = trId;
        this.scanTimestamp = j2;
        this.scanLatitude = d2;
        this.scanLongitude = d3;
    }

    public static /* synthetic */ ScanRecord copy$default(ScanRecord scanRecord, String str, long j2, Double d2, Double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = scanRecord.trId;
        }
        if ((i2 & 2) != 0) {
            j2 = scanRecord.scanTimestamp;
        }
        if ((i2 & 4) != 0) {
            d2 = scanRecord.scanLatitude;
        }
        if ((i2 & 8) != 0) {
            d3 = scanRecord.scanLongitude;
        }
        return scanRecord.copy(str, j2, d2, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTrId() {
        return this.trId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getScanTimestamp() {
        return this.scanTimestamp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getScanLatitude() {
        return this.scanLatitude;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getScanLongitude() {
        return this.scanLongitude;
    }

    public final ScanRecord copy(String trId, long scanTimestamp, Double scanLatitude, Double scanLongitude) {
        Intrinsics.checkNotNullParameter(trId, "trId");
        return new ScanRecord(trId, scanTimestamp, scanLatitude, scanLongitude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanRecord)) {
            return false;
        }
        ScanRecord scanRecord = (ScanRecord) other;
        return Intrinsics.areEqual(this.trId, scanRecord.trId) && this.scanTimestamp == scanRecord.scanTimestamp && Intrinsics.areEqual((Object) this.scanLatitude, (Object) scanRecord.scanLatitude) && Intrinsics.areEqual((Object) this.scanLongitude, (Object) scanRecord.scanLongitude);
    }

    public final Double getScanLatitude() {
        return this.scanLatitude;
    }

    public final Double getScanLongitude() {
        return this.scanLongitude;
    }

    public final long getScanTimestamp() {
        return this.scanTimestamp;
    }

    public final String getTrId() {
        return this.trId;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline1.m(this.trId.hashCode() * 31, 31, this.scanTimestamp);
        Double d2 = this.scanLatitude;
        int iHashCode = (iM + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.scanLongitude;
        return iHashCode + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        String str = this.trId;
        long j2 = this.scanTimestamp;
        Double d2 = this.scanLatitude;
        Double d3 = this.scanLongitude;
        StringBuilder sbM = DetectDominantLanguageOperationDeserializerKt$$ExternalSyntheticOutline0.m(j2, "ScanRecord(trId=", str, ", scanTimestamp=");
        sbM.append(", scanLatitude=");
        sbM.append(d2);
        sbM.append(", scanLongitude=");
        sbM.append(d3);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
