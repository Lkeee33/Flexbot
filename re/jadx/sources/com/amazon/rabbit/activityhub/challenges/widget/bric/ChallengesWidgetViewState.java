package com.amazon.rabbit.activityhub.challenges.widget.bric;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.achievements.Badge;
import com.amazon.rabbit.activityhub.challenges.model.Challenge;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengesWidgetInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/activityhub/challenges/widget/bric/ChallengesWidgetViewState;", "", "challenges", "", "Lcom/amazon/rabbit/activityhub/challenges/model/Challenge;", "badges", "", "", "Lcom/amazon/rabbit/activityhub/achievements/Badge;", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "getChallenges", "()Ljava/util/List;", "getBadges", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ChallengesWidgetViewState {
    public static final int $stable = 8;
    private final Map<String, Badge> badges;
    private final List<Challenge> challenges;

    /* JADX WARN: Multi-variable type inference failed */
    public ChallengesWidgetViewState(List<? extends Challenge> challenges, Map<String, Badge> badges) {
        Intrinsics.checkNotNullParameter(challenges, "challenges");
        Intrinsics.checkNotNullParameter(badges, "badges");
        this.challenges = challenges;
        this.badges = badges;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChallengesWidgetViewState copy$default(ChallengesWidgetViewState challengesWidgetViewState, List list, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = challengesWidgetViewState.challenges;
        }
        if ((i2 & 2) != 0) {
            map = challengesWidgetViewState.badges;
        }
        return challengesWidgetViewState.copy(list, map);
    }

    public final List<Challenge> component1() {
        return this.challenges;
    }

    public final Map<String, Badge> component2() {
        return this.badges;
    }

    public final ChallengesWidgetViewState copy(List<? extends Challenge> challenges, Map<String, Badge> badges) {
        Intrinsics.checkNotNullParameter(challenges, "challenges");
        Intrinsics.checkNotNullParameter(badges, "badges");
        return new ChallengesWidgetViewState(challenges, badges);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChallengesWidgetViewState)) {
            return false;
        }
        ChallengesWidgetViewState challengesWidgetViewState = (ChallengesWidgetViewState) other;
        return Intrinsics.areEqual(this.challenges, challengesWidgetViewState.challenges) && Intrinsics.areEqual(this.badges, challengesWidgetViewState.badges);
    }

    public final Map<String, Badge> getBadges() {
        return this.badges;
    }

    public final List<Challenge> getChallenges() {
        return this.challenges;
    }

    public int hashCode() {
        return this.badges.hashCode() + (this.challenges.hashCode() * 31);
    }

    public String toString() {
        return "ChallengesWidgetViewState(challenges=" + this.challenges + ", badges=" + this.badges + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
