package com.amazon.geospatial.poi;

import a.J$$ExternalSyntheticOutline0;
import androidx.core.app.AppLaunchChecker$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.android.gms.internal.clearcut.zzbe$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvStationPointOfInterestInfo.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/amazon/geospatial/poi/EvPriceNow;", "", "currency", "", "onPeak", "", "energyRate", "", "<init>", "(Ljava/lang/String;ZD)V", "getCurrency", "()Ljava/lang/String;", "getOnPeak", "()Z", "getEnergyRate", "()D", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "GeospatialAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EvPriceNow {
    private final String currency;
    private final double energyRate;
    private final boolean onPeak;

    public EvPriceNow(String currency, boolean z2, double d2) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.currency = currency;
        this.onPeak = z2;
        this.energyRate = d2;
    }

    public static /* synthetic */ EvPriceNow copy$default(EvPriceNow evPriceNow, String str, boolean z2, double d2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = evPriceNow.currency;
        }
        if ((i2 & 2) != 0) {
            z2 = evPriceNow.onPeak;
        }
        if ((i2 & 4) != 0) {
            d2 = evPriceNow.energyRate;
        }
        return evPriceNow.copy(str, z2, d2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getOnPeak() {
        return this.onPeak;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getEnergyRate() {
        return this.energyRate;
    }

    public final EvPriceNow copy(String currency, boolean onPeak, double energyRate) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new EvPriceNow(currency, onPeak, energyRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvPriceNow)) {
            return false;
        }
        EvPriceNow evPriceNow = (EvPriceNow) other;
        return Intrinsics.areEqual(this.currency, evPriceNow.currency) && this.onPeak == evPriceNow.onPeak && Double.compare(this.energyRate, evPriceNow.energyRate) == 0;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final double getEnergyRate() {
        return this.energyRate;
    }

    public final boolean getOnPeak() {
        return this.onPeak;
    }

    public int hashCode() {
        return Double.hashCode(this.energyRate) + J$$ExternalSyntheticOutline0.m(this.currency.hashCode() * 31, 31, this.onPeak);
    }

    public String toString() {
        String str = this.currency;
        boolean z2 = this.onPeak;
        return zzbe$$ExternalSyntheticOutline0.m(AppLaunchChecker$$ExternalSyntheticOutline0.m("EvPriceNow(currency=", str, ", onPeak=", ", energyRate=", z2), this.energyRate, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
