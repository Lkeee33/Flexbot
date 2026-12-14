package com.amazon.rabbit.android.presentation.homescreen;

import com.amazon.rabbit.androidPokedexLibrary.statemachine.LearningPortalStateManager;
import com.amazon.rabbit.widgets.homescreen.data.LearningPortalWidgetStateManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LearningPortalComponent.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0017¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/presentation/homescreen/LearningPortalComponent;", "", "provideLearningPortalStateManager", "Lcom/amazon/rabbit/widgets/homescreen/data/LearningPortalWidgetStateManager;", "learningPortalStateManager", "Lcom/amazon/rabbit/androidPokedexLibrary/statemachine/LearningPortalStateManager;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LearningPortalComponent {

    /* JADX INFO: compiled from: LearningPortalComponent.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static LearningPortalWidgetStateManager provideLearningPortalStateManager(LearningPortalComponent learningPortalComponent, LearningPortalStateManager learningPortalStateManager) {
            Intrinsics.checkNotNullParameter(learningPortalStateManager, "learningPortalStateManager");
            return LearningPortalComponent.super.provideLearningPortalStateManager(learningPortalStateManager);
        }
    }

    default LearningPortalWidgetStateManager provideLearningPortalStateManager(final LearningPortalStateManager learningPortalStateManager) {
        Intrinsics.checkNotNullParameter(learningPortalStateManager, "learningPortalStateManager");
        return new LearningPortalWidgetStateManager() { // from class: com.amazon.rabbit.android.presentation.homescreen.LearningPortalComponent.provideLearningPortalStateManager.1
            @Override // com.amazon.rabbit.widgets.homescreen.data.LearningPortalWidgetStateManager
            public boolean isLearningPortalEnabled() {
                return learningPortalStateManager.isLearningPortalEnabled();
            }

            @Override // com.amazon.rabbit.widgets.homescreen.data.LearningPortalWidgetStateManager
            public boolean isOnboardingLearningPortalEnabled() {
                return learningPortalStateManager.isOnboardingLearningPortalEnabled();
            }
        };
    }
}
