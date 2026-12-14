package com.amazon.rabbit.activityhub.challengesV2.home;

import a.D$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.challengesV2.home.adapter.ChallengesV2HomeWidgetViewState;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengesV2HomeViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/home/ChallengesV2HomeViewState;", "", "promotionsWidgetViewState", "Lcom/amazon/rabbit/activityhub/challengesV2/home/adapter/ChallengesV2HomeWidgetViewState;", "achievementsWidgetViewState", "historicChallenges", "", "<init>", "(Lcom/amazon/rabbit/activityhub/challengesV2/home/adapter/ChallengesV2HomeWidgetViewState;Lcom/amazon/rabbit/activityhub/challengesV2/home/adapter/ChallengesV2HomeWidgetViewState;Ljava/util/List;)V", "getPromotionsWidgetViewState", "()Lcom/amazon/rabbit/activityhub/challengesV2/home/adapter/ChallengesV2HomeWidgetViewState;", "getAchievementsWidgetViewState", "getHistoricChallenges", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChallengesV2HomeViewState {
    public static final int $stable = 8;
    private final ChallengesV2HomeWidgetViewState achievementsWidgetViewState;
    private final List<ChallengesV2HomeWidgetViewState> historicChallenges;
    private final ChallengesV2HomeWidgetViewState promotionsWidgetViewState;

    public ChallengesV2HomeViewState(ChallengesV2HomeWidgetViewState challengesV2HomeWidgetViewState, ChallengesV2HomeWidgetViewState challengesV2HomeWidgetViewState2, List<ChallengesV2HomeWidgetViewState> historicChallenges) {
        Intrinsics.checkNotNullParameter(historicChallenges, "historicChallenges");
        this.promotionsWidgetViewState = challengesV2HomeWidgetViewState;
        this.achievementsWidgetViewState = challengesV2HomeWidgetViewState2;
        this.historicChallenges = historicChallenges;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChallengesV2HomeViewState copy$default(ChallengesV2HomeViewState challengesV2HomeViewState, ChallengesV2HomeWidgetViewState challengesV2HomeWidgetViewState, ChallengesV2HomeWidgetViewState challengesV2HomeWidgetViewState2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            challengesV2HomeWidgetViewState = challengesV2HomeViewState.promotionsWidgetViewState;
        }
        if ((i2 & 2) != 0) {
            challengesV2HomeWidgetViewState2 = challengesV2HomeViewState.achievementsWidgetViewState;
        }
        if ((i2 & 4) != 0) {
            list = challengesV2HomeViewState.historicChallenges;
        }
        return challengesV2HomeViewState.copy(challengesV2HomeWidgetViewState, challengesV2HomeWidgetViewState2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChallengesV2HomeWidgetViewState getPromotionsWidgetViewState() {
        return this.promotionsWidgetViewState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ChallengesV2HomeWidgetViewState getAchievementsWidgetViewState() {
        return this.achievementsWidgetViewState;
    }

    public final List<ChallengesV2HomeWidgetViewState> component3() {
        return this.historicChallenges;
    }

    public final ChallengesV2HomeViewState copy(ChallengesV2HomeWidgetViewState promotionsWidgetViewState, ChallengesV2HomeWidgetViewState achievementsWidgetViewState, List<ChallengesV2HomeWidgetViewState> historicChallenges) {
        Intrinsics.checkNotNullParameter(historicChallenges, "historicChallenges");
        return new ChallengesV2HomeViewState(promotionsWidgetViewState, achievementsWidgetViewState, historicChallenges);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChallengesV2HomeViewState)) {
            return false;
        }
        ChallengesV2HomeViewState challengesV2HomeViewState = (ChallengesV2HomeViewState) other;
        return Intrinsics.areEqual(this.promotionsWidgetViewState, challengesV2HomeViewState.promotionsWidgetViewState) && Intrinsics.areEqual(this.achievementsWidgetViewState, challengesV2HomeViewState.achievementsWidgetViewState) && Intrinsics.areEqual(this.historicChallenges, challengesV2HomeViewState.historicChallenges);
    }

    public final ChallengesV2HomeWidgetViewState getAchievementsWidgetViewState() {
        return this.achievementsWidgetViewState;
    }

    public final List<ChallengesV2HomeWidgetViewState> getHistoricChallenges() {
        return this.historicChallenges;
    }

    public final ChallengesV2HomeWidgetViewState getPromotionsWidgetViewState() {
        return this.promotionsWidgetViewState;
    }

    public int hashCode() {
        ChallengesV2HomeWidgetViewState challengesV2HomeWidgetViewState = this.promotionsWidgetViewState;
        int iHashCode = (challengesV2HomeWidgetViewState == null ? 0 : challengesV2HomeWidgetViewState.hashCode()) * 31;
        ChallengesV2HomeWidgetViewState challengesV2HomeWidgetViewState2 = this.achievementsWidgetViewState;
        return this.historicChallenges.hashCode() + ((iHashCode + (challengesV2HomeWidgetViewState2 != null ? challengesV2HomeWidgetViewState2.hashCode() : 0)) * 31);
    }

    public String toString() {
        ChallengesV2HomeWidgetViewState challengesV2HomeWidgetViewState = this.promotionsWidgetViewState;
        ChallengesV2HomeWidgetViewState challengesV2HomeWidgetViewState2 = this.achievementsWidgetViewState;
        List<ChallengesV2HomeWidgetViewState> list = this.historicChallenges;
        StringBuilder sb = new StringBuilder("ChallengesV2HomeViewState(promotionsWidgetViewState=");
        sb.append(challengesV2HomeWidgetViewState);
        sb.append(", achievementsWidgetViewState=");
        sb.append(challengesV2HomeWidgetViewState2);
        sb.append(", historicChallenges=");
        return D$$ExternalSyntheticOutline0.m(sb, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
