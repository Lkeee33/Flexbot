package com.amazon.lmmaps.poisearch;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiSearchService.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/lmmaps/poisearch/EvStationPricing;", "", "priceNow", "Lcom/amazon/lmmaps/poisearch/EvPriceNow;", "prices", "Lcom/amazon/lmmaps/poisearch/EvPriceSchedule;", "<init>", "(Lcom/amazon/lmmaps/poisearch/EvPriceNow;Lcom/amazon/lmmaps/poisearch/EvPriceSchedule;)V", "getPriceNow", "()Lcom/amazon/lmmaps/poisearch/EvPriceNow;", "getPrices", "()Lcom/amazon/lmmaps/poisearch/EvPriceSchedule;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LMMapsPoiSearch-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EvStationPricing {
    private final EvPriceNow priceNow;
    private final EvPriceSchedule prices;

    /* JADX WARN: Multi-variable type inference failed */
    public EvStationPricing() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public EvStationPricing(EvPriceNow evPriceNow, EvPriceSchedule evPriceSchedule) {
        this.priceNow = evPriceNow;
        this.prices = evPriceSchedule;
    }

    public /* synthetic */ EvStationPricing(EvPriceNow evPriceNow, EvPriceSchedule evPriceSchedule, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : evPriceNow, (i2 & 2) != 0 ? null : evPriceSchedule);
    }

    public static /* synthetic */ EvStationPricing copy$default(EvStationPricing evStationPricing, EvPriceNow evPriceNow, EvPriceSchedule evPriceSchedule, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            evPriceNow = evStationPricing.priceNow;
        }
        if ((i2 & 2) != 0) {
            evPriceSchedule = evStationPricing.prices;
        }
        return evStationPricing.copy(evPriceNow, evPriceSchedule);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EvPriceNow getPriceNow() {
        return this.priceNow;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final EvPriceSchedule getPrices() {
        return this.prices;
    }

    public final EvStationPricing copy(EvPriceNow priceNow, EvPriceSchedule prices) {
        return new EvStationPricing(priceNow, prices);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EvStationPricing)) {
            return false;
        }
        EvStationPricing evStationPricing = (EvStationPricing) other;
        return Intrinsics.areEqual(this.priceNow, evStationPricing.priceNow) && Intrinsics.areEqual(this.prices, evStationPricing.prices);
    }

    public final EvPriceNow getPriceNow() {
        return this.priceNow;
    }

    public final EvPriceSchedule getPrices() {
        return this.prices;
    }

    public int hashCode() {
        EvPriceNow evPriceNow = this.priceNow;
        int iHashCode = (evPriceNow == null ? 0 : evPriceNow.hashCode()) * 31;
        EvPriceSchedule evPriceSchedule = this.prices;
        return iHashCode + (evPriceSchedule != null ? evPriceSchedule.hashCode() : 0);
    }

    public String toString() {
        return "EvStationPricing(priceNow=" + this.priceNow + ", prices=" + this.prices + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
