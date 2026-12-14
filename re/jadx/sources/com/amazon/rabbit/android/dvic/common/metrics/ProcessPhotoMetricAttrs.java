package com.amazon.rabbit.android.dvic.common.metrics;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.dvic.common.constants.DVICStateMachineParams;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MetricAttrs.kt */
/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/android/dvic/common/metrics/ProcessPhotoMetricAttrs;", "Lcom/amazon/rabbit/android/dvic/common/metrics/SinglePhotoMetricAttrs;", DVICStateMachineParams.IDEMPOTENCE_ID, "", "vin", "inspectionType", "photoUuid", "Ljava/util/UUID;", "photoType", "Lcom/amazon/rabbit/android/dvic/common/metrics/MetricPhotoType;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;Lcom/amazon/rabbit/android/dvic/common/metrics/MetricPhotoType;)V", "getIdempotenceId", "()Ljava/lang/String;", "getVin", "getInspectionType", "getPhotoUuid", "()Ljava/util/UUID;", "getPhotoType", "()Lcom/amazon/rabbit/android/dvic/common/metrics/MetricPhotoType;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitDriverToVehicle-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ProcessPhotoMetricAttrs implements SinglePhotoMetricAttrs {
    public static final int $stable = 8;
    private final String idempotenceId;
    private final String inspectionType;
    private final MetricPhotoType photoType;
    private final UUID photoUuid;
    private final String vin;

    public ProcessPhotoMetricAttrs(String idempotenceId, String vin, String str, UUID photoUuid, MetricPhotoType photoType) {
        Intrinsics.checkNotNullParameter(idempotenceId, "idempotenceId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(photoUuid, "photoUuid");
        Intrinsics.checkNotNullParameter(photoType, "photoType");
        this.idempotenceId = idempotenceId;
        this.vin = vin;
        this.inspectionType = str;
        this.photoUuid = photoUuid;
        this.photoType = photoType;
    }

    public static /* synthetic */ ProcessPhotoMetricAttrs copy$default(ProcessPhotoMetricAttrs processPhotoMetricAttrs, String str, String str2, String str3, UUID uuid, MetricPhotoType metricPhotoType, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = processPhotoMetricAttrs.idempotenceId;
        }
        if ((i2 & 2) != 0) {
            str2 = processPhotoMetricAttrs.vin;
        }
        if ((i2 & 4) != 0) {
            str3 = processPhotoMetricAttrs.inspectionType;
        }
        if ((i2 & 8) != 0) {
            uuid = processPhotoMetricAttrs.photoUuid;
        }
        if ((i2 & 16) != 0) {
            metricPhotoType = processPhotoMetricAttrs.photoType;
        }
        MetricPhotoType metricPhotoType2 = metricPhotoType;
        String str4 = str3;
        return processPhotoMetricAttrs.copy(str, str2, str4, uuid, metricPhotoType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIdempotenceId() {
        return this.idempotenceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVin() {
        return this.vin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getInspectionType() {
        return this.inspectionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final UUID getPhotoUuid() {
        return this.photoUuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MetricPhotoType getPhotoType() {
        return this.photoType;
    }

    public final ProcessPhotoMetricAttrs copy(String idempotenceId, String vin, String inspectionType, UUID photoUuid, MetricPhotoType photoType) {
        Intrinsics.checkNotNullParameter(idempotenceId, "idempotenceId");
        Intrinsics.checkNotNullParameter(vin, "vin");
        Intrinsics.checkNotNullParameter(photoUuid, "photoUuid");
        Intrinsics.checkNotNullParameter(photoType, "photoType");
        return new ProcessPhotoMetricAttrs(idempotenceId, vin, inspectionType, photoUuid, photoType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProcessPhotoMetricAttrs)) {
            return false;
        }
        ProcessPhotoMetricAttrs processPhotoMetricAttrs = (ProcessPhotoMetricAttrs) other;
        return Intrinsics.areEqual(this.idempotenceId, processPhotoMetricAttrs.idempotenceId) && Intrinsics.areEqual(this.vin, processPhotoMetricAttrs.vin) && Intrinsics.areEqual(this.inspectionType, processPhotoMetricAttrs.inspectionType) && Intrinsics.areEqual(this.photoUuid, processPhotoMetricAttrs.photoUuid) && this.photoType == processPhotoMetricAttrs.photoType;
    }

    @Override // com.amazon.rabbit.android.dvic.common.metrics.MetricAttrs
    public String getIdempotenceId() {
        return this.idempotenceId;
    }

    @Override // com.amazon.rabbit.android.dvic.common.metrics.MetricAttrs
    public String getInspectionType() {
        return this.inspectionType;
    }

    @Override // com.amazon.rabbit.android.dvic.common.metrics.SinglePhotoMetricAttrs
    public MetricPhotoType getPhotoType() {
        return this.photoType;
    }

    @Override // com.amazon.rabbit.android.dvic.common.metrics.SinglePhotoMetricAttrs
    public UUID getPhotoUuid() {
        return this.photoUuid;
    }

    @Override // com.amazon.rabbit.android.dvic.common.metrics.MetricAttrs
    public String getVin() {
        return this.vin;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(this.idempotenceId.hashCode() * 31, 31, this.vin);
        String str = this.inspectionType;
        return this.photoType.hashCode() + ((this.photoUuid.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31)) * 31);
    }

    public String toString() {
        String str = this.idempotenceId;
        String str2 = this.vin;
        String str3 = this.inspectionType;
        UUID uuid = this.photoUuid;
        MetricPhotoType metricPhotoType = this.photoType;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("ProcessPhotoMetricAttrs(idempotenceId=", str, ", vin=", str2, ", inspectionType=");
        sbM.append(str3);
        sbM.append(", photoUuid=");
        sbM.append(uuid);
        sbM.append(", photoType=");
        sbM.append(metricPhotoType);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
