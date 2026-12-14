package com.amazon.lmmaps.poisearch;

import androidx.annotation.Keep;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CdaService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/amazon/lmmaps/poisearch/CdaCoordinate;", "", "lat", "", "lon", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;)V", "getLat", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLon", "component1", "component2", "copy", "(Ljava/lang/Double;Ljava/lang/Double;)Lcom/amazon/lmmaps/poisearch/CdaCoordinate;", "equals", "", "other", "hashCode", "", "toString", "", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CdaCoordinate {
    private final Double lat;
    private final Double lon;

    /* JADX WARN: Multi-variable type inference failed */
    public CdaCoordinate() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public CdaCoordinate(Double d2, Double d3) {
        this.lat = d2;
        this.lon = d3;
    }

    public /* synthetic */ CdaCoordinate(Double d2, Double d3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : d2, (i2 & 2) != 0 ? null : d3);
    }

    public static /* synthetic */ CdaCoordinate copy$default(CdaCoordinate cdaCoordinate, Double d2, Double d3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            d2 = cdaCoordinate.lat;
        }
        if ((i2 & 2) != 0) {
            d3 = cdaCoordinate.lon;
        }
        return cdaCoordinate.copy(d2, d3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Double getLat() {
        return this.lat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Double getLon() {
        return this.lon;
    }

    public final CdaCoordinate copy(Double lat, Double lon) {
        return new CdaCoordinate(lat, lon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CdaCoordinate)) {
            return false;
        }
        CdaCoordinate cdaCoordinate = (CdaCoordinate) other;
        return Intrinsics.areEqual((Object) this.lat, (Object) cdaCoordinate.lat) && Intrinsics.areEqual((Object) this.lon, (Object) cdaCoordinate.lon);
    }

    public final Double getLat() {
        return this.lat;
    }

    public final Double getLon() {
        return this.lon;
    }

    public int hashCode() {
        Double d2 = this.lat;
        int iHashCode = (d2 == null ? 0 : d2.hashCode()) * 31;
        Double d3 = this.lon;
        return iHashCode + (d3 != null ? d3.hashCode() : 0);
    }

    public String toString() {
        return "CdaCoordinate(lat=" + this.lat + ", lon=" + this.lon + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
