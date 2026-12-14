package com.amazon.geospatial.poi;

import a.B$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EvStationPointOfInterestInfo.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/geospatial/poi/EvPriceSchedule;", "", "currency", "", "sessionFee", "", "energyRates", "", "Lcom/amazon/geospatial/poi/EvEnergyRate;", "idlingRates", "Lcom/amazon/geospatial/poi/EvIdlingRate;", "<init>", "(Ljava/lang/String;DLjava/util/List;Ljava/util/List;)V", "getCurrency", "()Ljava/lang/String;", "getSessionFee", "()D", "getEnergyRates", "()Ljava/util/List;", "getIdlingRates", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "GeospatialAndroidModel_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EvPriceSchedule {
    private final String currency;
    private final List<EvEnergyRate> energyRates;
    private final List<EvIdlingRate> idlingRates;
    private final double sessionFee;

    public EvPriceSchedule(String currency, double d2, List<EvEnergyRate> energyRates, List<EvIdlingRate> idlingRates) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(energyRates, "energyRates");
        Intrinsics.checkNotNullParameter(idlingRates, "idlingRates");
        this.currency = currency;
        this.sessionFee = d2;
        this.energyRates = energyRates;
        this.idlingRates = idlingRates;
    }

    public /* synthetic */ EvPriceSchedule(String str, double d2, List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d2, (i2 & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EvPriceSchedule copy$default(EvPriceSchedule evPriceSchedule, String str, double d2, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = evPriceSchedule.currency;
        }
        if ((i2 & 2) != 0) {
            d2 = evPriceSchedule.sessionFee;
        }
        if ((i2 & 4) != 0) {
            list = evPriceSchedule.energyRates;
        }
        if ((i2 & 8) != 0) {
            list2 = evPriceSchedule.idlingRates;
        }
        return evPriceSchedule.copy(str, d2, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getSessionFee() {
        return this.sessionFee;
    }

    public final List<EvEnergyRate> component3() {
        return this.energyRates;
    }

    public final List<EvIdlingRate> component4() {
        return this.idlingRates;
    }

    public final EvPriceSchedule copy(String currency, double sessionFee, List<EvEnergyRate> energyRates, List<EvIdlingRate> idlingRates) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(energyRates, "energyRates");
        Intrinsics.checkNotNullParameter(idlingRates, "idlingRates");
        return new EvPriceSchedule(currency, sessionFee, energyRates, idlingRates);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvPriceSchedule)) {
            return false;
        }
        EvPriceSchedule evPriceSchedule = (EvPriceSchedule) other;
        return Intrinsics.areEqual(this.currency, evPriceSchedule.currency) && Double.compare(this.sessionFee, evPriceSchedule.sessionFee) == 0 && Intrinsics.areEqual(this.energyRates, evPriceSchedule.energyRates) && Intrinsics.areEqual(this.idlingRates, evPriceSchedule.idlingRates);
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final List<EvEnergyRate> getEnergyRates() {
        return this.energyRates;
    }

    public final List<EvIdlingRate> getIdlingRates() {
        return this.idlingRates;
    }

    public final double getSessionFee() {
        return this.sessionFee;
    }

    public int hashCode() {
        return this.idlingRates.hashCode() + B$$ExternalSyntheticOutline0.m(ByteBufferAllocator$$ExternalSyntheticLambda0.m(this.sessionFee, this.currency.hashCode() * 31, 31), 31, this.energyRates);
    }

    public String toString() {
        return "EvPriceSchedule(currency=" + this.currency + ", sessionFee=" + this.sessionFee + ", energyRates=" + this.energyRates + ", idlingRates=" + this.idlingRates + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
