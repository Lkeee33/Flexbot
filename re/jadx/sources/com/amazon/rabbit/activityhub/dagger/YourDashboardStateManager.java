package com.amazon.rabbit.activityhub.dagger;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.activityhub.statemachine.ActivityHubStateMachineSynchronizer;
import com.amazon.rabbit.android.business.weblabs.Weblab;
import com.amazon.rabbit.android.business.weblabs.WeblabManager;
import com.amazon.rabbit.android.data.behaviors.TransporterBehaviorStore;
import com.amazon.rabbit.android.data.behaviors.model.RabbitYourDashboardBehavior;
import com.amazon.rabbit.android.data.behaviors.model.YourDashboardBehavior;
import com.amazon.rabbit.android.data.remoteconfig.RemoteConfigFacade;
import com.amazon.rabbit.android.data.remoteconfig.RemoteFeature;
import com.amazon.rabbit.android.log.RLog;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: YourDashboardStateManager.kt */
/* JADX INFO: loaded from: classes26.dex */
@StabilityInferred(parameters = 0)
@Singleton
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u000bJ\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0012\u001a\u00020\u000bJ\u0006\u0010\u0013\u001a\u00020\u000bJ\b\u0010\u0014\u001a\u00020\u000bH\u0002J\b\u0010\u0015\u001a\u00020\u000bH\u0002J\b\u0010\u0016\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/amazon/rabbit/activityhub/dagger/YourDashboardStateManager;", "", "weblabManager", "Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;", "remoteConfig", "Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;", "transporterBehaviorStore", "Lcom/amazon/rabbit/android/data/behaviors/TransporterBehaviorStore;", "<init>", "(Lcom/amazon/rabbit/android/business/weblabs/WeblabManager;Lcom/amazon/rabbit/android/data/remoteconfig/RemoteConfigFacade;Lcom/amazon/rabbit/android/data/behaviors/TransporterBehaviorStore;)V", "isYourDashboardEnabled", "", "isStandingsEnabled", ActivityHubStateMachineSynchronizer.IS_REWARDS_ENABLED, "isChallengesEnabled", "isChallengesV1Enabled", "isChallengesV2Enabled", ActivityHubStateMachineSynchronizer.IS_COMPLIMENTS_ENABLED, "isYourDashboardIndigoStaticWidgetEnabled", "isStandingsDynamicWidgetEnabled", ActivityHubStateMachineSynchronizer.IS_ACTIVITY_HUB_ENABLED, "isWeblabEnabled", "isYourDashboardTASBehaviorEnabled", "FlexDriverPerformanceActivityHub-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class YourDashboardStateManager {
    public static final int $stable = 8;
    private final RemoteConfigFacade remoteConfig;
    private final TransporterBehaviorStore transporterBehaviorStore;
    private final WeblabManager weblabManager;

    @Inject
    public YourDashboardStateManager(WeblabManager weblabManager, RemoteConfigFacade remoteConfig, TransporterBehaviorStore transporterBehaviorStore) {
        Intrinsics.checkNotNullParameter(weblabManager, "weblabManager");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(transporterBehaviorStore, "transporterBehaviorStore");
        this.weblabManager = weblabManager;
        this.remoteConfig = remoteConfig;
        this.transporterBehaviorStore = transporterBehaviorStore;
    }

    private final boolean isActivityHubEnabled() {
        return this.remoteConfig.isFeatureEnabled(RemoteFeature.GAMIFICATION_STANDING);
    }

    private final boolean isWeblabEnabled() {
        return this.weblabManager.isTreatment(Weblab.RABBIT_ACTIVITY_HUB_GAMIFICATION_COUNTRY_ENABLED_ANDROID, "T1");
    }

    private final boolean isYourDashboardTASBehaviorEnabled() {
        try {
            return ((RabbitYourDashboardBehavior) this.transporterBehaviorStore.getBehaviorValue(new YourDashboardBehavior())) == RabbitYourDashboardBehavior.Enabled;
        } catch (Exception unused) {
            return true;
        }
    }

    public final boolean isChallengesEnabled() {
        return isYourDashboardEnabled() && isChallengesV2Enabled();
    }

    public final boolean isChallengesV1Enabled() {
        return !isChallengesV2Enabled();
    }

    public final boolean isChallengesV2Enabled() {
        WeblabManager weblabManager = this.weblabManager;
        Weblab weblab = Weblab.RABBIT_ACTIVITY_HUB_CHALLENGES_V2;
        return weblabManager.isTreatment(weblab, "T1") || this.weblabManager.isTreatment(weblab, "T2");
    }

    public final boolean isComplimentsEnabled() {
        return isYourDashboardEnabled() && this.remoteConfig.isFeatureEnabled(RemoteFeature.ACTIVITY_HUB_COMPLIMENTS);
    }

    public final boolean isRewardsEnabled() {
        return isYourDashboardEnabled() && this.weblabManager.isTreatment(Weblab.RABBIT_ACTIVITY_HUB_REWARDS_ANDROID, "T1");
    }

    public final boolean isStandingsDynamicWidgetEnabled() {
        return isYourDashboardEnabled() && this.weblabManager.isTreatment(Weblab.RABBIT_YOUR_DASHBOARD_INDIGO, "T2");
    }

    public final boolean isStandingsEnabled() {
        return isYourDashboardEnabled();
    }

    public final boolean isYourDashboardEnabled() {
        boolean zIsActivityHubEnabled = isActivityHubEnabled();
        boolean zIsWeblabEnabled = isWeblabEnabled();
        boolean zIsYourDashboardTASBehaviorEnabled = isYourDashboardTASBehaviorEnabled();
        boolean z2 = zIsActivityHubEnabled && zIsWeblabEnabled && zIsYourDashboardTASBehaviorEnabled;
        StringBuilder sbM = SavedStateReader$$ExternalSyntheticOutline0.m("ActivityHub Status: ", ". SRECon: ", ", Weblab: ", z2, zIsActivityHubEnabled);
        sbM.append(zIsWeblabEnabled);
        sbM.append(", YDB Behavior: ");
        sbM.append(zIsYourDashboardTASBehaviorEnabled);
        RLog.i("YourDashboardStateManager", sbM.toString(), (Throwable) null);
        return z2;
    }

    public final boolean isYourDashboardIndigoStaticWidgetEnabled() {
        return isYourDashboardEnabled() && this.weblabManager.isTreatment(Weblab.RABBIT_YOUR_DASHBOARD_INDIGO, "T1");
    }
}
