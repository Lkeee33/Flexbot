package com.amazon.flex.scheduling.offers.offerexperience;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.flex.scheduling.offers.remoteconfig.FskFeatureToggle;
import com.amazon.flex.scheduling.offers.remoteconfig.FskRemoteConfig;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SchedulingShellFeatures.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J'\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u0011\u0010\t\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/SchedulingShellFeatures;", "", "isShellEnabled", "", "isTodayDashboardEnabled", "isExclusiveOfferCardsEnabled", "<init>", "(ZZZ)V", "()Z", "isInstantOffersDestinationEnabled", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SchedulingShellFeatures {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isExclusiveOfferCardsEnabled;
    private final boolean isShellEnabled;
    private final boolean isTodayDashboardEnabled;

    /* JADX INFO: compiled from: SchedulingShellFeatures.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/offers/offerexperience/SchedulingShellFeatures$Companion;", "", "<init>", "()V", "from", "Lcom/amazon/flex/scheduling/offers/offerexperience/SchedulingShellFeatures;", "remoteConfig", "Lcom/amazon/flex/scheduling/offers/remoteconfig/FskRemoteConfig;", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SchedulingShellFeatures from(FskRemoteConfig remoteConfig) {
            Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
            return new SchedulingShellFeatures(remoteConfig.isFeatureEnabled(FskFeatureToggle.SCHEDULING_NAVIGATION_SHELL), remoteConfig.isFeatureEnabled(FskFeatureToggle.SCHEDULING_TODAY_DASHBOARD), remoteConfig.isFeatureEnabled(FskFeatureToggle.SCHEDULING_TODAY_OFFER_CARDS));
        }
    }

    public SchedulingShellFeatures(boolean z2, boolean z3, boolean z4) {
        this.isShellEnabled = z2;
        this.isTodayDashboardEnabled = z3;
        this.isExclusiveOfferCardsEnabled = z4;
    }

    public static /* synthetic */ SchedulingShellFeatures copy$default(SchedulingShellFeatures schedulingShellFeatures, boolean z2, boolean z3, boolean z4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = schedulingShellFeatures.isShellEnabled;
        }
        if ((i2 & 2) != 0) {
            z3 = schedulingShellFeatures.isTodayDashboardEnabled;
        }
        if ((i2 & 4) != 0) {
            z4 = schedulingShellFeatures.isExclusiveOfferCardsEnabled;
        }
        return schedulingShellFeatures.copy(z2, z3, z4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsShellEnabled() {
        return this.isShellEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsTodayDashboardEnabled() {
        return this.isTodayDashboardEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsExclusiveOfferCardsEnabled() {
        return this.isExclusiveOfferCardsEnabled;
    }

    public final SchedulingShellFeatures copy(boolean isShellEnabled, boolean isTodayDashboardEnabled, boolean isExclusiveOfferCardsEnabled) {
        return new SchedulingShellFeatures(isShellEnabled, isTodayDashboardEnabled, isExclusiveOfferCardsEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SchedulingShellFeatures)) {
            return false;
        }
        SchedulingShellFeatures schedulingShellFeatures = (SchedulingShellFeatures) other;
        return this.isShellEnabled == schedulingShellFeatures.isShellEnabled && this.isTodayDashboardEnabled == schedulingShellFeatures.isTodayDashboardEnabled && this.isExclusiveOfferCardsEnabled == schedulingShellFeatures.isExclusiveOfferCardsEnabled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isExclusiveOfferCardsEnabled) + J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isShellEnabled) * 31, 31, this.isTodayDashboardEnabled);
    }

    public final boolean isExclusiveOfferCardsEnabled() {
        return this.isExclusiveOfferCardsEnabled;
    }

    public final boolean isInstantOffersDestinationEnabled() {
        return this.isTodayDashboardEnabled;
    }

    public final boolean isShellEnabled() {
        return this.isShellEnabled;
    }

    public final boolean isTodayDashboardEnabled() {
        return this.isTodayDashboardEnabled;
    }

    public String toString() {
        boolean z2 = this.isShellEnabled;
        boolean z3 = this.isTodayDashboardEnabled;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(SavedStateReader$$ExternalSyntheticOutline0.m("SchedulingShellFeatures(isShellEnabled=", ", isTodayDashboardEnabled=", ", isExclusiveOfferCardsEnabled=", z2, z3), this.isExclusiveOfferCardsEnabled, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
