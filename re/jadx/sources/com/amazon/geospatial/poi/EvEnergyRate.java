package com.amazon.geospatial.poi;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.core.Extras;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvStationPointOfInterestInfo.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/amazon/geospatial/poi/EvEnergyRate;", "", Extras.INSTANT_OFFER_START_TIME, "", "endTime", "rate", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;D)V", "getStartTime", "()Ljava/lang/String;", "getEndTime", "getRate", "()D", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EvEnergyRate {
    private final String endTime;
    private final double rate;
    private final String startTime;

    public EvEnergyRate(String startTime, String endTime, double d2) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.startTime = startTime;
        this.endTime = endTime;
        this.rate = d2;
    }

    public static /* synthetic */ EvEnergyRate copy$default(EvEnergyRate evEnergyRate, String str, String str2, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = evEnergyRate.startTime;
        }
        if ((i2 & 2) != 0) {
            str2 = evEnergyRate.endTime;
        }
        if ((i2 & 4) != 0) {
            d2 = evEnergyRate.rate;
        }
        return evEnergyRate.copy(str, str2, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getRate() {
        return this.rate;
    }

    public final EvEnergyRate copy(String startTime, String endTime, double rate) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new EvEnergyRate(startTime, endTime, rate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvEnergyRate)) {
            return false;
        }
        EvEnergyRate evEnergyRate = (EvEnergyRate) other;
        return Intrinsics.areEqual(this.startTime, evEnergyRate.startTime) && Intrinsics.areEqual(this.endTime, evEnergyRate.endTime) && Double.compare(this.rate, evEnergyRate.rate) == 0;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final double getRate() {
        return this.rate;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return Double.hashCode(this.rate) + c$$ExternalSyntheticOutline0.m(this.startTime.hashCode() * 31, 31, this.endTime);
    }

    public String toString() {
        String str = this.startTime;
        String str2 = this.endTime;
        return zzbe$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("EvEnergyRate(startTime=", str, ", endTime=", str2, ", rate="), this.rate, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
