package com.amazon.flex.scheduling.offers.reserveoffers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReserveOffersInteractor.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0002\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0004\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;", "", "isAvailableForIO", "", "isAvailableUntilTime", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Long;)V", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Long;)Lcom/amazon/flex/scheduling/offers/reserveoffers/AvailableNowInfo;", "equals", "other", "hashCode", "", "toString", "", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AvailableNowInfo {
    public static final int $stable = 0;
    private final Boolean isAvailableForIO;
    private final Long isAvailableUntilTime;

    /* JADX WARN: Multi-variable type inference failed */
    public AvailableNowInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public AvailableNowInfo(Boolean bool, Long l2) {
        this.isAvailableForIO = bool;
        this.isAvailableUntilTime = l2;
    }

    public /* synthetic */ AvailableNowInfo(Boolean bool, Long l2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : bool, (i2 & 2) != 0 ? null : l2);
    }

    public static /* synthetic */ AvailableNowInfo copy$default(AvailableNowInfo availableNowInfo, Boolean bool, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bool = availableNowInfo.isAvailableForIO;
        }
        if ((i2 & 2) != 0) {
            l2 = availableNowInfo.isAvailableUntilTime;
        }
        return availableNowInfo.copy(bool, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getIsAvailableForIO() {
        return this.isAvailableForIO;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getIsAvailableUntilTime() {
        return this.isAvailableUntilTime;
    }

    public final AvailableNowInfo copy(Boolean isAvailableForIO, Long isAvailableUntilTime) {
        return new AvailableNowInfo(isAvailableForIO, isAvailableUntilTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvailableNowInfo)) {
            return false;
        }
        AvailableNowInfo availableNowInfo = (AvailableNowInfo) other;
        return Intrinsics.areEqual(this.isAvailableForIO, availableNowInfo.isAvailableForIO) && Intrinsics.areEqual(this.isAvailableUntilTime, availableNowInfo.isAvailableUntilTime);
    }

    public int hashCode() {
        Boolean bool = this.isAvailableForIO;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l2 = this.isAvailableUntilTime;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final Boolean isAvailableForIO() {
        return this.isAvailableForIO;
    }

    public final Long isAvailableUntilTime() {
        return this.isAvailableUntilTime;
    }

    public String toString() {
        return "AvailableNowInfo(isAvailableForIO=" + this.isAvailableForIO + ", isAvailableUntilTime=" + this.isAvailableUntilTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
