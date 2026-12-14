package com.amazon.rabbit.widgets.homescreen.data;

import com.amazon.rabbit.activityhub.statemachine.ActivityHubStateMachineSynchronizer;
import kotlin.Metadata;

/* JADX INFO: compiled from: YourDashboardWidgetStateManager.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/data/YourDashboardWidgetStateManager;", "", "isYourDashboardEnabled", "", "isStandingsEnabled", ActivityHubStateMachineSynchronizer.IS_REWARDS_ENABLED, "isChallengesEnabled", ActivityHubStateMachineSynchronizer.IS_COMPLIMENTS_ENABLED, "isFeatureSpecificWidgetsEnabled", "isStandingsDynamicWidgetsEnabled", "widgets-public.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface YourDashboardWidgetStateManager {
    boolean isChallengesEnabled();

    boolean isComplimentsEnabled();

    boolean isFeatureSpecificWidgetsEnabled();

    boolean isRewardsEnabled();

    boolean isStandingsDynamicWidgetsEnabled();

    boolean isStandingsEnabled();

    boolean isYourDashboardEnabled();
}
