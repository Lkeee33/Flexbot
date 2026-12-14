package com.amazon.rabbit.android.onroad.core.offroutetransfer;

import a.F$$ExternalSyntheticOutline0;
import a.F$$ExternalSyntheticOutline3;
import a.Z$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OffRoutePackageTransferData.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/offroutetransfer/OffRouteConstraintRecord;", "", "rtsStateTag", "", "rtsLimit", "", "deliverStateTag", "deliverLimit", "routeId", "updatedAt", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;J)V", "getRtsStateTag", "()Ljava/lang/String;", "getRtsLimit", "()I", "getDeliverStateTag", "getDeliverLimit", "getRouteId", "getUpdatedAt", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OffRouteConstraintRecord {
    private final int deliverLimit;
    private final String deliverStateTag;
    private final String routeId;
    private final int rtsLimit;
    private final String rtsStateTag;
    private final long updatedAt;

    public OffRouteConstraintRecord(String str, int i2, String str2, int i3, String str3, long j2) {
        this.rtsStateTag = str;
        this.rtsLimit = i2;
        this.deliverStateTag = str2;
        this.deliverLimit = i3;
        this.routeId = str3;
        this.updatedAt = j2;
    }

    public /* synthetic */ OffRouteConstraintRecord(String str, int i2, String str2, int i3, String str3, long j2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : str, (i4 & 2) != 0 ? -1 : i2, (i4 & 4) != 0 ? null : str2, (i4 & 8) != 0 ? -1 : i3, (i4 & 16) != 0 ? null : str3, j2);
    }

    public static /* synthetic */ OffRouteConstraintRecord copy$default(OffRouteConstraintRecord offRouteConstraintRecord, String str, int i2, String str2, int i3, String str3, long j2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = offRouteConstraintRecord.rtsStateTag;
        }
        if ((i4 & 2) != 0) {
            i2 = offRouteConstraintRecord.rtsLimit;
        }
        if ((i4 & 4) != 0) {
            str2 = offRouteConstraintRecord.deliverStateTag;
        }
        if ((i4 & 8) != 0) {
            i3 = offRouteConstraintRecord.deliverLimit;
        }
        if ((i4 & 16) != 0) {
            str3 = offRouteConstraintRecord.routeId;
        }
        if ((i4 & 32) != 0) {
            j2 = offRouteConstraintRecord.updatedAt;
        }
        long j3 = j2;
        String str4 = str3;
        String str5 = str2;
        return offRouteConstraintRecord.copy(str, i2, str5, i3, str4, j3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRtsStateTag() {
        return this.rtsStateTag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRtsLimit() {
        return this.rtsLimit;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeliverStateTag() {
        return this.deliverStateTag;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDeliverLimit() {
        return this.deliverLimit;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRouteId() {
        return this.routeId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final OffRouteConstraintRecord copy(String rtsStateTag, int rtsLimit, String deliverStateTag, int deliverLimit, String routeId, long updatedAt) {
        return new OffRouteConstraintRecord(rtsStateTag, rtsLimit, deliverStateTag, deliverLimit, routeId, updatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OffRouteConstraintRecord)) {
            return false;
        }
        OffRouteConstraintRecord offRouteConstraintRecord = (OffRouteConstraintRecord) other;
        return Intrinsics.areEqual(this.rtsStateTag, offRouteConstraintRecord.rtsStateTag) && this.rtsLimit == offRouteConstraintRecord.rtsLimit && Intrinsics.areEqual(this.deliverStateTag, offRouteConstraintRecord.deliverStateTag) && this.deliverLimit == offRouteConstraintRecord.deliverLimit && Intrinsics.areEqual(this.routeId, offRouteConstraintRecord.routeId) && this.updatedAt == offRouteConstraintRecord.updatedAt;
    }

    public final int getDeliverLimit() {
        return this.deliverLimit;
    }

    public final String getDeliverStateTag() {
        return this.deliverStateTag;
    }

    public final String getRouteId() {
        return this.routeId;
    }

    public final int getRtsLimit() {
        return this.rtsLimit;
    }

    public final String getRtsStateTag() {
        return this.rtsStateTag;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public int hashCode() {
        String str = this.rtsStateTag;
        int iM = F$$ExternalSyntheticOutline0.m(this.rtsLimit, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.deliverStateTag;
        int iM2 = F$$ExternalSyntheticOutline0.m(this.deliverLimit, (iM + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.routeId;
        return Long.hashCode(this.updatedAt) + ((iM2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.rtsStateTag;
        int i2 = this.rtsLimit;
        String str2 = this.deliverStateTag;
        int i3 = this.deliverLimit;
        String str3 = this.routeId;
        long j2 = this.updatedAt;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "OffRouteConstraintRecord(rtsStateTag=", str, ", rtsLimit=", ", deliverStateTag=");
        F$$ExternalSyntheticOutline3.m(i3, str2, ", deliverLimit=", ", routeId=", sbM);
        Z$$ExternalSyntheticOutline0.m(j2, str3, ", updatedAt=", sbM);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
