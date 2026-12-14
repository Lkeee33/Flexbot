package com.amazon.rabbit.android.presentation.homescreen;

import com.amazon.rabbit.activityhub.dagger.YourDashboardStateManager;
import com.amazon.rabbit.widgets.homescreen.data.YourDashboardWidgetStateManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: YourDashboardComponent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/homescreen/YourDashboardComponent;", "", "provideYourDashboardWidgetStateManager", "Lcom/amazon/rabbit/widgets/homescreen/data/YourDashboardWidgetStateManager;", "yourDashboardStateManager", "Lcom/amazon/rabbit/activityhub/dagger/YourDashboardStateManager;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface YourDashboardComponent {

    /* JADX INFO: compiled from: YourDashboardComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static YourDashboardWidgetStateManager provideYourDashboardWidgetStateManager(YourDashboardComponent yourDashboardComponent, YourDashboardStateManager yourDashboardStateManager) {
            Intrinsics.checkNotNullParameter(yourDashboardStateManager, "yourDashboardStateManager");
            return YourDashboardComponent.super.provideYourDashboardWidgetStateManager(yourDashboardStateManager);
        }
    }

    default YourDashboardWidgetStateManager provideYourDashboardWidgetStateManager(final YourDashboardStateManager yourDashboardStateManager) {
        Intrinsics.checkNotNullParameter(yourDashboardStateManager, "yourDashboardStateManager");
        return new YourDashboardWidgetStateManager() { // from class: com.amazon.rabbit.android.presentation.homescreen.YourDashboardComponent.provideYourDashboardWidgetStateManager.1
            @Override // com.amazon.rabbit.widgets.homescreen.data.YourDashboardWidgetStateManager
            public boolean isChallengesEnabled() {
                return yourDashboardStateManager.isChallengesEnabled();
            }

            @Override // com.amazon.rabbit.widgets.homescreen.data.YourDashboardWidgetStateManager
            public boolean isComplimentsEnabled() {
                return yourDashboardStateManager.isComplimentsEnabled();
            }

            @Override // com.amazon.rabbit.widgets.homescreen.data.YourDashboardWidgetStateManager
            public boolean isFeatureSpecificWidgetsEnabled() {
                return yourDashboardStateManager.isYourDashboardIndigoStaticWidgetEnabled() || yourDashboardStateManager.isStandingsDynamicWidgetEnabled();
            }

            @Override // com.amazon.rabbit.widgets.homescreen.data.YourDashboardWidgetStateManager
            public boolean isRewardsEnabled() {
                return yourDashboardStateManager.isRewardsEnabled();
            }

            @Override // com.amazon.rabbit.widgets.homescreen.data.YourDashboardWidgetStateManager
            public boolean isStandingsDynamicWidgetsEnabled() {
                return yourDashboardStateManager.isStandingsDynamicWidgetEnabled();
            }

            @Override // com.amazon.rabbit.widgets.homescreen.data.YourDashboardWidgetStateManager
            public boolean isStandingsEnabled() {
                return yourDashboardStateManager.isStandingsEnabled();
            }

            @Override // com.amazon.rabbit.widgets.homescreen.data.YourDashboardWidgetStateManager
            public boolean isYourDashboardEnabled() {
                return yourDashboardStateManager.isYourDashboardEnabled();
            }
        };
    }
}
