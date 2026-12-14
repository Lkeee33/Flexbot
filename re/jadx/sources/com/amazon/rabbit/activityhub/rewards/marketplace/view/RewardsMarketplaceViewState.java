package com.amazon.rabbit.activityhub.rewards.marketplace.view;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsMarketplaceCategoryViewState.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0006HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/activityhub/rewards/marketplace/view/RewardsMarketplaceViewState;", "", "categories", "", "Lcom/amazon/rabbit/activityhub/rewards/marketplace/view/RewardsMarketplaceCategoryViewState;", "subtitleText", "", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getCategories", "()Ljava/util/List;", "getSubtitleText", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RewardsMarketplaceViewState {
    public static final int $stable = 8;
    private final List<RewardsMarketplaceCategoryViewState> categories;
    private final String subtitleText;

    public RewardsMarketplaceViewState(List<RewardsMarketplaceCategoryViewState> categories, String subtitleText) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(subtitleText, "subtitleText");
        this.categories = categories;
        this.subtitleText = subtitleText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RewardsMarketplaceViewState copy$default(RewardsMarketplaceViewState rewardsMarketplaceViewState, List list, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = rewardsMarketplaceViewState.categories;
        }
        if ((i2 & 2) != 0) {
            str = rewardsMarketplaceViewState.subtitleText;
        }
        return rewardsMarketplaceViewState.copy(list, str);
    }

    public final List<RewardsMarketplaceCategoryViewState> component1() {
        return this.categories;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitleText() {
        return this.subtitleText;
    }

    public final RewardsMarketplaceViewState copy(List<RewardsMarketplaceCategoryViewState> categories, String subtitleText) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(subtitleText, "subtitleText");
        return new RewardsMarketplaceViewState(categories, subtitleText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RewardsMarketplaceViewState)) {
            return false;
        }
        RewardsMarketplaceViewState rewardsMarketplaceViewState = (RewardsMarketplaceViewState) other;
        return Intrinsics.areEqual(this.categories, rewardsMarketplaceViewState.categories) && Intrinsics.areEqual(this.subtitleText, rewardsMarketplaceViewState.subtitleText);
    }

    public final List<RewardsMarketplaceCategoryViewState> getCategories() {
        return this.categories;
    }

    public final String getSubtitleText() {
        return this.subtitleText;
    }

    public int hashCode() {
        return this.subtitleText.hashCode() + (this.categories.hashCode() * 31);
    }

    public String toString() {
        return Fragment$$ExternalSyntheticOutline0.m("RewardsMarketplaceViewState(categories=", ", subtitleText=", this.subtitleText, CrashDetailKeys.CLOSED_PARENTHESIS, this.categories);
    }
}
