package com.amazon.flex.scheduling.dashboard;

import a.D$$ExternalSyntheticOutline0;
import androidx.collection.DoubleList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.offercards.OfferCardModel;
import com.amazon.flex.scheduling.offers.offerdetails.OfferGroupMetricKeys;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TodayDashboardSnapshot.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u0000 '2\u00020\u0001:\u0001'B]\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0000J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0003J_\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tHÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0007HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006("}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/TodayDashboardSnapshot;", "", "exclusiveOfferCount", "", "entranceSummaries", "", "Lcom/amazon/flex/scheduling/dashboard/TodayDashboardEntrance;", "", "scheduledBlocks", "", "Lcom/amazon/flex/scheduling/dashboard/TodayDashboardScheduledBlock;", "availableEntrances", "", "exclusiveOffers", "Lcom/amazon/flex/scheduling/offercards/OfferCardModel;", "<init>", "(ILjava/util/Map;Ljava/util/List;Ljava/util/Set;Ljava/util/List;)V", "getExclusiveOfferCount", "()I", "getEntranceSummaries", "()Ljava/util/Map;", "getScheduledBlocks", "()Ljava/util/List;", "getAvailableEntrances", "()Ljava/util/Set;", "getExclusiveOffers", "keepingExclusiveOffers", "previous", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class TodayDashboardSnapshot {
    private final Set<TodayDashboardEntrance> availableEntrances;
    private final Map<TodayDashboardEntrance, String> entranceSummaries;
    private final int exclusiveOfferCount;
    private final List<OfferCardModel> exclusiveOffers;
    private final List<TodayDashboardScheduledBlock> scheduledBlocks;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final TodayDashboardSnapshot EMPTY = new TodayDashboardSnapshot(0, null, null, null, null, 31, null);

    /* JADX INFO: compiled from: TodayDashboardSnapshot.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/TodayDashboardSnapshot$Companion;", "", "<init>", "()V", OfferGroupMetricKeys.EMPTY, "Lcom/amazon/flex/scheduling/dashboard/TodayDashboardSnapshot;", "getEMPTY", "()Lcom/amazon/flex/scheduling/dashboard/TodayDashboardSnapshot;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TodayDashboardSnapshot getEMPTY() {
            return TodayDashboardSnapshot.EMPTY;
        }
    }

    public TodayDashboardSnapshot() {
        this(0, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TodayDashboardSnapshot(int i2, Map<TodayDashboardEntrance, String> entranceSummaries, List<TodayDashboardScheduledBlock> list, Set<? extends TodayDashboardEntrance> set, List<OfferCardModel> list2) {
        Intrinsics.checkNotNullParameter(entranceSummaries, "entranceSummaries");
        this.exclusiveOfferCount = i2;
        this.entranceSummaries = entranceSummaries;
        this.scheduledBlocks = list;
        this.availableEntrances = set;
        this.exclusiveOffers = list2;
    }

    public /* synthetic */ TodayDashboardSnapshot(int i2, Map map, List list, Set set, List list2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i3 & 4) != 0 ? null : list, (i3 & 8) != 0 ? null : set, (i3 & 16) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TodayDashboardSnapshot copy$default(TodayDashboardSnapshot todayDashboardSnapshot, int i2, Map map, List list, Set set, List list2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = todayDashboardSnapshot.exclusiveOfferCount;
        }
        if ((i3 & 2) != 0) {
            map = todayDashboardSnapshot.entranceSummaries;
        }
        if ((i3 & 4) != 0) {
            list = todayDashboardSnapshot.scheduledBlocks;
        }
        if ((i3 & 8) != 0) {
            set = todayDashboardSnapshot.availableEntrances;
        }
        if ((i3 & 16) != 0) {
            list2 = todayDashboardSnapshot.exclusiveOffers;
        }
        List list3 = list2;
        List list4 = list;
        return todayDashboardSnapshot.copy(i2, map, list4, set, list3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getExclusiveOfferCount() {
        return this.exclusiveOfferCount;
    }

    public final Map<TodayDashboardEntrance, String> component2() {
        return this.entranceSummaries;
    }

    public final List<TodayDashboardScheduledBlock> component3() {
        return this.scheduledBlocks;
    }

    public final Set<TodayDashboardEntrance> component4() {
        return this.availableEntrances;
    }

    public final List<OfferCardModel> component5() {
        return this.exclusiveOffers;
    }

    public final TodayDashboardSnapshot copy(int exclusiveOfferCount, Map<TodayDashboardEntrance, String> entranceSummaries, List<TodayDashboardScheduledBlock> scheduledBlocks, Set<? extends TodayDashboardEntrance> availableEntrances, List<OfferCardModel> exclusiveOffers) {
        Intrinsics.checkNotNullParameter(entranceSummaries, "entranceSummaries");
        return new TodayDashboardSnapshot(exclusiveOfferCount, entranceSummaries, scheduledBlocks, availableEntrances, exclusiveOffers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TodayDashboardSnapshot)) {
            return false;
        }
        TodayDashboardSnapshot todayDashboardSnapshot = (TodayDashboardSnapshot) other;
        return this.exclusiveOfferCount == todayDashboardSnapshot.exclusiveOfferCount && Intrinsics.areEqual(this.entranceSummaries, todayDashboardSnapshot.entranceSummaries) && Intrinsics.areEqual(this.scheduledBlocks, todayDashboardSnapshot.scheduledBlocks) && Intrinsics.areEqual(this.availableEntrances, todayDashboardSnapshot.availableEntrances) && Intrinsics.areEqual(this.exclusiveOffers, todayDashboardSnapshot.exclusiveOffers);
    }

    public final Set<TodayDashboardEntrance> getAvailableEntrances() {
        return this.availableEntrances;
    }

    public final Map<TodayDashboardEntrance, String> getEntranceSummaries() {
        return this.entranceSummaries;
    }

    public final int getExclusiveOfferCount() {
        return this.exclusiveOfferCount;
    }

    public final List<OfferCardModel> getExclusiveOffers() {
        return this.exclusiveOffers;
    }

    public final List<TodayDashboardScheduledBlock> getScheduledBlocks() {
        return this.scheduledBlocks;
    }

    public int hashCode() {
        int iM = DoubleList$$ExternalSyntheticOutline0.m(this.entranceSummaries, Integer.hashCode(this.exclusiveOfferCount) * 31, 31);
        List<TodayDashboardScheduledBlock> list = this.scheduledBlocks;
        int iHashCode = (iM + (list == null ? 0 : list.hashCode())) * 31;
        Set<TodayDashboardEntrance> set = this.availableEntrances;
        int iHashCode2 = (iHashCode + (set == null ? 0 : set.hashCode())) * 31;
        List<OfferCardModel> list2 = this.exclusiveOffers;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final TodayDashboardSnapshot keepingExclusiveOffers(TodayDashboardSnapshot previous) {
        List<OfferCardModel> list;
        Intrinsics.checkNotNullParameter(previous, "previous");
        return (this.exclusiveOffers != null || (list = previous.exclusiveOffers) == null) ? this : copy$default(this, 0, null, null, null, list, 15, null);
    }

    public String toString() {
        int i2 = this.exclusiveOfferCount;
        Map<TodayDashboardEntrance, String> map = this.entranceSummaries;
        List<TodayDashboardScheduledBlock> list = this.scheduledBlocks;
        Set<TodayDashboardEntrance> set = this.availableEntrances;
        List<OfferCardModel> list2 = this.exclusiveOffers;
        StringBuilder sb = new StringBuilder("TodayDashboardSnapshot(exclusiveOfferCount=");
        sb.append(i2);
        sb.append(", entranceSummaries=");
        sb.append(map);
        sb.append(", scheduledBlocks=");
        sb.append(list);
        sb.append(", availableEntrances=");
        sb.append(set);
        sb.append(", exclusiveOffers=");
        return D$$ExternalSyntheticOutline0.m(sb, list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
