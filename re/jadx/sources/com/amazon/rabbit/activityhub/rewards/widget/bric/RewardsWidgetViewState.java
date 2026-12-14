package com.amazon.rabbit.activityhub.rewards.widget.bric;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.activityhub.rewards.widget.model.RewardsBodyContentResource;
import com.amazon.rabbit.activityhub.rewards.widget.model.RewardsProgressInfoResource;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsWidgetInteractor.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006!"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/widget/bric/RewardsWidgetViewState;", "", "atRisk", "", "rewardsBodyContentResources", "Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBodyContentResource;", "rewardsProgressInfoResources", "Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsProgressInfoResource;", "earningWindowStartPrettyDate", "", "earningWindowEndPrettyDate", "<init>", "(ZLcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBodyContentResource;Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsProgressInfoResource;Ljava/lang/String;Ljava/lang/String;)V", "getAtRisk", "()Z", "getRewardsBodyContentResources", "()Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsBodyContentResource;", "getRewardsProgressInfoResources", "()Lcom/amazon/rabbit/activityhub/rewards/widget/model/RewardsProgressInfoResource;", "getEarningWindowStartPrettyDate", "()Ljava/lang/String;", "getEarningWindowEndPrettyDate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsWidgetViewState {
    public static final int $stable = 0;
    private final boolean atRisk;
    private final String earningWindowEndPrettyDate;
    private final String earningWindowStartPrettyDate;
    private final RewardsBodyContentResource rewardsBodyContentResources;
    private final RewardsProgressInfoResource rewardsProgressInfoResources;

    public RewardsWidgetViewState(boolean z2, RewardsBodyContentResource rewardsBodyContentResources, RewardsProgressInfoResource rewardsProgressInfoResources, String earningWindowStartPrettyDate, String earningWindowEndPrettyDate) {
        Intrinsics.checkNotNullParameter(rewardsBodyContentResources, "rewardsBodyContentResources");
        Intrinsics.checkNotNullParameter(rewardsProgressInfoResources, "rewardsProgressInfoResources");
        Intrinsics.checkNotNullParameter(earningWindowStartPrettyDate, "earningWindowStartPrettyDate");
        Intrinsics.checkNotNullParameter(earningWindowEndPrettyDate, "earningWindowEndPrettyDate");
        this.atRisk = z2;
        this.rewardsBodyContentResources = rewardsBodyContentResources;
        this.rewardsProgressInfoResources = rewardsProgressInfoResources;
        this.earningWindowStartPrettyDate = earningWindowStartPrettyDate;
        this.earningWindowEndPrettyDate = earningWindowEndPrettyDate;
    }

    public static /* synthetic */ RewardsWidgetViewState copy$default(RewardsWidgetViewState rewardsWidgetViewState, boolean z2, RewardsBodyContentResource rewardsBodyContentResource, RewardsProgressInfoResource rewardsProgressInfoResource, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = rewardsWidgetViewState.atRisk;
        }
        if ((i2 & 2) != 0) {
            rewardsBodyContentResource = rewardsWidgetViewState.rewardsBodyContentResources;
        }
        if ((i2 & 4) != 0) {
            rewardsProgressInfoResource = rewardsWidgetViewState.rewardsProgressInfoResources;
        }
        if ((i2 & 8) != 0) {
            str = rewardsWidgetViewState.earningWindowStartPrettyDate;
        }
        if ((i2 & 16) != 0) {
            str2 = rewardsWidgetViewState.earningWindowEndPrettyDate;
        }
        String str3 = str2;
        RewardsProgressInfoResource rewardsProgressInfoResource2 = rewardsProgressInfoResource;
        return rewardsWidgetViewState.copy(z2, rewardsBodyContentResource, rewardsProgressInfoResource2, str, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAtRisk() {
        return this.atRisk;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RewardsBodyContentResource getRewardsBodyContentResources() {
        return this.rewardsBodyContentResources;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final RewardsProgressInfoResource getRewardsProgressInfoResources() {
        return this.rewardsProgressInfoResources;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEarningWindowStartPrettyDate() {
        return this.earningWindowStartPrettyDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEarningWindowEndPrettyDate() {
        return this.earningWindowEndPrettyDate;
    }

    public final RewardsWidgetViewState copy(boolean atRisk, RewardsBodyContentResource rewardsBodyContentResources, RewardsProgressInfoResource rewardsProgressInfoResources, String earningWindowStartPrettyDate, String earningWindowEndPrettyDate) {
        Intrinsics.checkNotNullParameter(rewardsBodyContentResources, "rewardsBodyContentResources");
        Intrinsics.checkNotNullParameter(rewardsProgressInfoResources, "rewardsProgressInfoResources");
        Intrinsics.checkNotNullParameter(earningWindowStartPrettyDate, "earningWindowStartPrettyDate");
        Intrinsics.checkNotNullParameter(earningWindowEndPrettyDate, "earningWindowEndPrettyDate");
        return new RewardsWidgetViewState(atRisk, rewardsBodyContentResources, rewardsProgressInfoResources, earningWindowStartPrettyDate, earningWindowEndPrettyDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsWidgetViewState)) {
            return false;
        }
        RewardsWidgetViewState rewardsWidgetViewState = (RewardsWidgetViewState) other;
        return this.atRisk == rewardsWidgetViewState.atRisk && Intrinsics.areEqual(this.rewardsBodyContentResources, rewardsWidgetViewState.rewardsBodyContentResources) && Intrinsics.areEqual(this.rewardsProgressInfoResources, rewardsWidgetViewState.rewardsProgressInfoResources) && Intrinsics.areEqual(this.earningWindowStartPrettyDate, rewardsWidgetViewState.earningWindowStartPrettyDate) && Intrinsics.areEqual(this.earningWindowEndPrettyDate, rewardsWidgetViewState.earningWindowEndPrettyDate);
    }

    public final boolean getAtRisk() {
        return this.atRisk;
    }

    public final String getEarningWindowEndPrettyDate() {
        return this.earningWindowEndPrettyDate;
    }

    public final String getEarningWindowStartPrettyDate() {
        return this.earningWindowStartPrettyDate;
    }

    public final RewardsBodyContentResource getRewardsBodyContentResources() {
        return this.rewardsBodyContentResources;
    }

    public final RewardsProgressInfoResource getRewardsProgressInfoResources() {
        return this.rewardsProgressInfoResources;
    }

    public int hashCode() {
        return this.earningWindowEndPrettyDate.hashCode() + c$$ExternalSyntheticOutline0.m((this.rewardsProgressInfoResources.hashCode() + ((this.rewardsBodyContentResources.hashCode() + (Boolean.hashCode(this.atRisk) * 31)) * 31)) * 31, 31, this.earningWindowStartPrettyDate);
    }

    public String toString() {
        boolean z2 = this.atRisk;
        RewardsBodyContentResource rewardsBodyContentResource = this.rewardsBodyContentResources;
        RewardsProgressInfoResource rewardsProgressInfoResource = this.rewardsProgressInfoResources;
        String str = this.earningWindowStartPrettyDate;
        String str2 = this.earningWindowEndPrettyDate;
        StringBuilder sb = new StringBuilder("RewardsWidgetViewState(atRisk=");
        sb.append(z2);
        sb.append(", rewardsBodyContentResources=");
        sb.append(rewardsBodyContentResource);
        sb.append(", rewardsProgressInfoResources=");
        sb.append(rewardsProgressInfoResource);
        sb.append(", earningWindowStartPrettyDate=");
        sb.append(str);
        sb.append(", earningWindowEndPrettyDate=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
