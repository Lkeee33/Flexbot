package com.amazon.lmmaps.poisearch;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdaService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaLocation;", "", "targetPoint", "Lcom/amazon/lmmaps/poisearch/CdaCoordinate;", "pointOnRoad", "<init>", "(Lcom/amazon/lmmaps/poisearch/CdaCoordinate;Lcom/amazon/lmmaps/poisearch/CdaCoordinate;)V", "getTargetPoint", "()Lcom/amazon/lmmaps/poisearch/CdaCoordinate;", "getPointOnRoad", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CdaLocation {
    private final CdaCoordinate pointOnRoad;
    private final CdaCoordinate targetPoint;

    /* JADX WARN: Multi-variable type inference failed */
    public CdaLocation() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public CdaLocation(CdaCoordinate cdaCoordinate, CdaCoordinate cdaCoordinate2) {
        this.targetPoint = cdaCoordinate;
        this.pointOnRoad = cdaCoordinate2;
    }

    public /* synthetic */ CdaLocation(CdaCoordinate cdaCoordinate, CdaCoordinate cdaCoordinate2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cdaCoordinate, (i2 & 2) != 0 ? null : cdaCoordinate2);
    }

    public static /* synthetic */ CdaLocation copy$default(CdaLocation cdaLocation, CdaCoordinate cdaCoordinate, CdaCoordinate cdaCoordinate2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cdaCoordinate = cdaLocation.targetPoint;
        }
        if ((i2 & 2) != 0) {
            cdaCoordinate2 = cdaLocation.pointOnRoad;
        }
        return cdaLocation.copy(cdaCoordinate, cdaCoordinate2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CdaCoordinate getTargetPoint() {
        return this.targetPoint;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CdaCoordinate getPointOnRoad() {
        return this.pointOnRoad;
    }

    public final CdaLocation copy(CdaCoordinate targetPoint, CdaCoordinate pointOnRoad) {
        return new CdaLocation(targetPoint, pointOnRoad);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdaLocation)) {
            return false;
        }
        CdaLocation cdaLocation = (CdaLocation) other;
        return Intrinsics.areEqual(this.targetPoint, cdaLocation.targetPoint) && Intrinsics.areEqual(this.pointOnRoad, cdaLocation.pointOnRoad);
    }

    public final CdaCoordinate getPointOnRoad() {
        return this.pointOnRoad;
    }

    public final CdaCoordinate getTargetPoint() {
        return this.targetPoint;
    }

    public int hashCode() {
        CdaCoordinate cdaCoordinate = this.targetPoint;
        int iHashCode = (cdaCoordinate == null ? 0 : cdaCoordinate.hashCode()) * 31;
        CdaCoordinate cdaCoordinate2 = this.pointOnRoad;
        return iHashCode + (cdaCoordinate2 != null ? cdaCoordinate2.hashCode() : 0);
    }

    public String toString() {
        return "CdaLocation(targetPoint=" + this.targetPoint + ", pointOnRoad=" + this.pointOnRoad + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
