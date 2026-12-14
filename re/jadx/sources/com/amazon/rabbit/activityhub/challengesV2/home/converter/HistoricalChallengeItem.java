package com.amazon.rabbit.activityhub.challengesV2.home.converter;

import com.amazon.rabbit.activityhub.challengesV2.widget.ChallengesV2ItemViewState;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChallengesV2ToHistoricalWidgetViewStateConverter.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/activityhub/challengesV2/home/converter/HistoricalChallengeItem;", "", "viewState", "Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState;", "lastUpdatedDateTime", "Ljava/time/ZonedDateTime;", "<init>", "(Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState;Ljava/time/ZonedDateTime;)V", "getViewState", "()Lcom/amazon/rabbit/activityhub/challengesV2/widget/ChallengesV2ItemViewState;", "getLastUpdatedDateTime", "()Ljava/time/ZonedDateTime;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class HistoricalChallengeItem {
    private final ZonedDateTime lastUpdatedDateTime;
    private final ChallengesV2ItemViewState viewState;

    public HistoricalChallengeItem(ChallengesV2ItemViewState viewState, ZonedDateTime lastUpdatedDateTime) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        Intrinsics.checkNotNullParameter(lastUpdatedDateTime, "lastUpdatedDateTime");
        this.viewState = viewState;
        this.lastUpdatedDateTime = lastUpdatedDateTime;
    }

    public static /* synthetic */ HistoricalChallengeItem copy$default(HistoricalChallengeItem historicalChallengeItem, ChallengesV2ItemViewState challengesV2ItemViewState, ZonedDateTime zonedDateTime, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            challengesV2ItemViewState = historicalChallengeItem.viewState;
        }
        if ((i2 & 2) != 0) {
            zonedDateTime = historicalChallengeItem.lastUpdatedDateTime;
        }
        return historicalChallengeItem.copy(challengesV2ItemViewState, zonedDateTime);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChallengesV2ItemViewState getViewState() {
        return this.viewState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ZonedDateTime getLastUpdatedDateTime() {
        return this.lastUpdatedDateTime;
    }

    public final HistoricalChallengeItem copy(ChallengesV2ItemViewState viewState, ZonedDateTime lastUpdatedDateTime) {
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        Intrinsics.checkNotNullParameter(lastUpdatedDateTime, "lastUpdatedDateTime");
        return new HistoricalChallengeItem(viewState, lastUpdatedDateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoricalChallengeItem)) {
            return false;
        }
        HistoricalChallengeItem historicalChallengeItem = (HistoricalChallengeItem) other;
        return Intrinsics.areEqual(this.viewState, historicalChallengeItem.viewState) && Intrinsics.areEqual(this.lastUpdatedDateTime, historicalChallengeItem.lastUpdatedDateTime);
    }

    public final ZonedDateTime getLastUpdatedDateTime() {
        return this.lastUpdatedDateTime;
    }

    public final ChallengesV2ItemViewState getViewState() {
        return this.viewState;
    }

    public int hashCode() {
        return this.lastUpdatedDateTime.hashCode() + (this.viewState.hashCode() * 31);
    }

    public String toString() {
        return "HistoricalChallengeItem(viewState=" + this.viewState + ", lastUpdatedDateTime=" + this.lastUpdatedDateTime + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
