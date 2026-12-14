package com.amazon.flex.scheduling.dashboard;

import a.F$$ExternalSyntheticOutline1;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.collection.FloatFloatMap$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.util.FtsTableInfo$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.coachmarks.Coachmarks;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TodayDashboardDelegate.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0081\b\u0018\u0000 32\u00020\u0001:\u00013Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0015\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010'\u001a\u00020\u000bHÆ\u0003J\t\u0010(\u001a\u00020\rHÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jm\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0014\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004J\n\u00102\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u00064"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/TodayDashboardContract;", "", "delegate", "Lcom/amazon/flex/scheduling/dashboard/TodayDashboardDelegate;", "availableEntrances", "", "Lcom/amazon/flex/scheduling/dashboard/TodayDashboardEntrance;", "entranceLabels", "", "", "initialSnapshot", "Lcom/amazon/flex/scheduling/dashboard/TodayDashboardSnapshot;", "refreshCooldownMillis", "", "instantOffersCopy", "Lcom/amazon/flex/scheduling/dashboard/InstantOffersCopy;", "instantOffersTimeoutMillis", "coachmarks", "Lcom/amazon/flex/scheduling/coachmarks/Coachmarks;", "<init>", "(Lcom/amazon/flex/scheduling/dashboard/TodayDashboardDelegate;Ljava/util/Set;Ljava/util/Map;Lcom/amazon/flex/scheduling/dashboard/TodayDashboardSnapshot;JLcom/amazon/flex/scheduling/dashboard/InstantOffersCopy;JLcom/amazon/flex/scheduling/coachmarks/Coachmarks;)V", "getDelegate", "()Lcom/amazon/flex/scheduling/dashboard/TodayDashboardDelegate;", "getAvailableEntrances", "()Ljava/util/Set;", "getEntranceLabels", "()Ljava/util/Map;", "getInitialSnapshot", "()Lcom/amazon/flex/scheduling/dashboard/TodayDashboardSnapshot;", "getRefreshCooldownMillis", "()J", "getInstantOffersCopy", "()Lcom/amazon/flex/scheduling/dashboard/InstantOffersCopy;", "getInstantOffersTimeoutMillis", "getCoachmarks", "()Lcom/amazon/flex/scheduling/coachmarks/Coachmarks;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TodayDashboardContract {
    public static final long DEFAULT_REFRESH_COOLDOWN_MILLIS = 60000;
    private final Set<TodayDashboardEntrance> availableEntrances;
    private final Coachmarks coachmarks;
    private final TodayDashboardDelegate delegate;
    private final Map<TodayDashboardEntrance, String> entranceLabels;
    private final TodayDashboardSnapshot initialSnapshot;
    private final InstantOffersCopy instantOffersCopy;
    private final long instantOffersTimeoutMillis;
    private final long refreshCooldownMillis;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: TodayDashboardDelegate.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/TodayDashboardContract$Companion;", "", "<init>", "()V", "DEFAULT_REFRESH_COOLDOWN_MILLIS", "", "unavailable", "Lcom/amazon/flex/scheduling/dashboard/TodayDashboardContract;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TodayDashboardContract unavailable() {
            return new TodayDashboardContract(UnavailableTodayDashboardDelegate.INSTANCE, SetsKt__SetsKt.emptySet(), MapsKt__MapsKt.emptyMap(), null, 0L, null, 0L, null, 248, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TodayDashboardContract(TodayDashboardDelegate delegate, Set<? extends TodayDashboardEntrance> availableEntrances, Map<TodayDashboardEntrance, String> entranceLabels, TodayDashboardSnapshot initialSnapshot, long j2, InstantOffersCopy instantOffersCopy, long j3, Coachmarks coachmarks) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(availableEntrances, "availableEntrances");
        Intrinsics.checkNotNullParameter(entranceLabels, "entranceLabels");
        Intrinsics.checkNotNullParameter(initialSnapshot, "initialSnapshot");
        Intrinsics.checkNotNullParameter(instantOffersCopy, "instantOffersCopy");
        this.delegate = delegate;
        this.availableEntrances = availableEntrances;
        this.entranceLabels = entranceLabels;
        this.initialSnapshot = initialSnapshot;
        this.refreshCooldownMillis = j2;
        this.instantOffersCopy = instantOffersCopy;
        this.instantOffersTimeoutMillis = j3;
        this.coachmarks = coachmarks;
    }

    public /* synthetic */ TodayDashboardContract(TodayDashboardDelegate todayDashboardDelegate, Set set, Map map, TodayDashboardSnapshot todayDashboardSnapshot, long j2, InstantOffersCopy instantOffersCopy, long j3, Coachmarks coachmarks, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(todayDashboardDelegate, set, map, (i2 & 8) != 0 ? TodayDashboardSnapshot.INSTANCE.getEMPTY() : todayDashboardSnapshot, (i2 & 16) != 0 ? 60000L : j2, (i2 & 32) != 0 ? new InstantOffersCopy(null, null, null, 7, null) : instantOffersCopy, (i2 & 64) != 0 ? 20000L : j3, (i2 & 128) != 0 ? null : coachmarks);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TodayDashboardContract copy$default(TodayDashboardContract todayDashboardContract, TodayDashboardDelegate todayDashboardDelegate, Set set, Map map, TodayDashboardSnapshot todayDashboardSnapshot, long j2, InstantOffersCopy instantOffersCopy, long j3, Coachmarks coachmarks, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            todayDashboardDelegate = todayDashboardContract.delegate;
        }
        if ((i2 & 2) != 0) {
            set = todayDashboardContract.availableEntrances;
        }
        if ((i2 & 4) != 0) {
            map = todayDashboardContract.entranceLabels;
        }
        if ((i2 & 8) != 0) {
            todayDashboardSnapshot = todayDashboardContract.initialSnapshot;
        }
        if ((i2 & 16) != 0) {
            j2 = todayDashboardContract.refreshCooldownMillis;
        }
        if ((i2 & 32) != 0) {
            instantOffersCopy = todayDashboardContract.instantOffersCopy;
        }
        if ((i2 & 64) != 0) {
            j3 = todayDashboardContract.instantOffersTimeoutMillis;
        }
        if ((i2 & 128) != 0) {
            coachmarks = todayDashboardContract.coachmarks;
        }
        InstantOffersCopy instantOffersCopy2 = instantOffersCopy;
        long j4 = j2;
        Map map2 = map;
        TodayDashboardSnapshot todayDashboardSnapshot2 = todayDashboardSnapshot;
        return todayDashboardContract.copy(todayDashboardDelegate, set, map2, todayDashboardSnapshot2, j4, instantOffersCopy2, j3, coachmarks);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TodayDashboardDelegate getDelegate() {
        return this.delegate;
    }

    public final Set<TodayDashboardEntrance> component2() {
        return this.availableEntrances;
    }

    public final Map<TodayDashboardEntrance, String> component3() {
        return this.entranceLabels;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final TodayDashboardSnapshot getInitialSnapshot() {
        return this.initialSnapshot;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getRefreshCooldownMillis() {
        return this.refreshCooldownMillis;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final InstantOffersCopy getInstantOffersCopy() {
        return this.instantOffersCopy;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getInstantOffersTimeoutMillis() {
        return this.instantOffersTimeoutMillis;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Coachmarks getCoachmarks() {
        return this.coachmarks;
    }

    public final TodayDashboardContract copy(TodayDashboardDelegate delegate, Set<? extends TodayDashboardEntrance> availableEntrances, Map<TodayDashboardEntrance, String> entranceLabels, TodayDashboardSnapshot initialSnapshot, long refreshCooldownMillis, InstantOffersCopy instantOffersCopy, long instantOffersTimeoutMillis, Coachmarks coachmarks) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(availableEntrances, "availableEntrances");
        Intrinsics.checkNotNullParameter(entranceLabels, "entranceLabels");
        Intrinsics.checkNotNullParameter(initialSnapshot, "initialSnapshot");
        Intrinsics.checkNotNullParameter(instantOffersCopy, "instantOffersCopy");
        return new TodayDashboardContract(delegate, availableEntrances, entranceLabels, initialSnapshot, refreshCooldownMillis, instantOffersCopy, instantOffersTimeoutMillis, coachmarks);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TodayDashboardContract)) {
            return false;
        }
        TodayDashboardContract todayDashboardContract = (TodayDashboardContract) other;
        return Intrinsics.areEqual(this.delegate, todayDashboardContract.delegate) && Intrinsics.areEqual(this.availableEntrances, todayDashboardContract.availableEntrances) && Intrinsics.areEqual(this.entranceLabels, todayDashboardContract.entranceLabels) && Intrinsics.areEqual(this.initialSnapshot, todayDashboardContract.initialSnapshot) && this.refreshCooldownMillis == todayDashboardContract.refreshCooldownMillis && Intrinsics.areEqual(this.instantOffersCopy, todayDashboardContract.instantOffersCopy) && this.instantOffersTimeoutMillis == todayDashboardContract.instantOffersTimeoutMillis && Intrinsics.areEqual(this.coachmarks, todayDashboardContract.coachmarks);
    }

    public final Set<TodayDashboardEntrance> getAvailableEntrances() {
        return this.availableEntrances;
    }

    public final Coachmarks getCoachmarks() {
        return this.coachmarks;
    }

    public final TodayDashboardDelegate getDelegate() {
        return this.delegate;
    }

    public final Map<TodayDashboardEntrance, String> getEntranceLabels() {
        return this.entranceLabels;
    }

    public final TodayDashboardSnapshot getInitialSnapshot() {
        return this.initialSnapshot;
    }

    public final InstantOffersCopy getInstantOffersCopy() {
        return this.instantOffersCopy;
    }

    public final long getInstantOffersTimeoutMillis() {
        return this.instantOffersTimeoutMillis;
    }

    public final long getRefreshCooldownMillis() {
        return this.refreshCooldownMillis;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline1.m((this.instantOffersCopy.hashCode() + F$$ExternalSyntheticOutline1.m((this.initialSnapshot.hashCode() + DoubleList$$ExternalSyntheticOutline0.m(this.entranceLabels, FtsTableInfo$$ExternalSyntheticOutline0.m(this.availableEntrances, this.delegate.hashCode() * 31, 31), 31)) * 31, 31, this.refreshCooldownMillis)) * 31, 31, this.instantOffersTimeoutMillis);
        Coachmarks coachmarks = this.coachmarks;
        return iM + (coachmarks == null ? 0 : coachmarks.hashCode());
    }

    public String toString() {
        TodayDashboardDelegate todayDashboardDelegate = this.delegate;
        Set<TodayDashboardEntrance> set = this.availableEntrances;
        Map<TodayDashboardEntrance, String> map = this.entranceLabels;
        TodayDashboardSnapshot todayDashboardSnapshot = this.initialSnapshot;
        long j2 = this.refreshCooldownMillis;
        InstantOffersCopy instantOffersCopy = this.instantOffersCopy;
        long j3 = this.instantOffersTimeoutMillis;
        Coachmarks coachmarks = this.coachmarks;
        StringBuilder sb = new StringBuilder("TodayDashboardContract(delegate=");
        sb.append(todayDashboardDelegate);
        sb.append(", availableEntrances=");
        sb.append(set);
        sb.append(", entranceLabels=");
        sb.append(map);
        sb.append(", initialSnapshot=");
        sb.append(todayDashboardSnapshot);
        sb.append(", refreshCooldownMillis=");
        sb.append(j2);
        sb.append(", instantOffersCopy=");
        sb.append(instantOffersCopy);
        FloatFloatMap$$ExternalSyntheticOutline1.m(j3, ", instantOffersTimeoutMillis=", ", coachmarks=", sb);
        sb.append(coachmarks);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
