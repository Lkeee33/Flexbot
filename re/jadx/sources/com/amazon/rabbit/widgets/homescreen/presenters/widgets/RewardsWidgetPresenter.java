package com.amazon.rabbit.widgets.homescreen.presenters.widgets;

import androidx.compose.foundation.BasicTooltipKt$$ExternalSyntheticOutline2;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.RememberSaveableKt$$ExternalSyntheticLambda1;
import com.amazon.rabbit.platform.tasks.HistoryManagerImpl;
import com.amazon.rabbit.widgets.homescreen.data.YourDashboardWidgetStateManager;
import com.amazon.rabbit.widgets.homescreen.models.WidgetModel;
import com.amazon.rabbit.widgets.homescreen.navigation.WorkflowManager;
import com.amazon.rabbit.widgets.homescreen.presenters.AccentWidgetPresenter;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RewardsWidgetPresenter.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0017¢\u0006\u0002\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/widgets/homescreen/presenters/widgets/RewardsWidgetPresenter;", "Lcom/amazon/rabbit/widgets/homescreen/presenters/AccentWidgetPresenter;", "workflowManager", "Lcom/amazon/rabbit/widgets/homescreen/navigation/WorkflowManager;", "widgetStateManager", "Lcom/amazon/rabbit/widgets/homescreen/data/YourDashboardWidgetStateManager;", "<init>", "(Lcom/amazon/rabbit/widgets/homescreen/navigation/WorkflowManager;Lcom/amazon/rabbit/widgets/homescreen/data/YourDashboardWidgetStateManager;)V", "getWorkflowManager", "()Lcom/amazon/rabbit/widgets/homescreen/navigation/WorkflowManager;", "isRewardsWidgetEnabled", "", "present", "Lcom/amazon/rabbit/widgets/homescreen/models/WidgetModel$AccentWidget;", HistoryManagerImpl.INPUT_KEY, "", "(Lkotlin/Unit;Landroidx/compose/runtime/Composer;I)Lcom/amazon/rabbit/widgets/homescreen/models/WidgetModel$AccentWidget;", "Companion", "widgets-impl.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RewardsWidgetPresenter implements AccentWidgetPresenter {
    public static final String IDENTIFIER = "rewards";
    public static final String SUBTITLE_KEY = "view_rewards";
    public static final String TITLE_KEY = "rewards";
    private final boolean isRewardsWidgetEnabled;
    private final WorkflowManager workflowManager;
    public static final int $stable = 8;

    public RewardsWidgetPresenter(WorkflowManager workflowManager, YourDashboardWidgetStateManager widgetStateManager) {
        Intrinsics.checkNotNullParameter(workflowManager, "workflowManager");
        Intrinsics.checkNotNullParameter(widgetStateManager, "widgetStateManager");
        this.workflowManager = workflowManager;
        this.isRewardsWidgetEnabled = widgetStateManager.isRewardsEnabled() && widgetStateManager.isFeatureSpecificWidgetsEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit present$lambda$0$0(RewardsWidgetPresenter rewardsWidgetPresenter, WidgetModel.SingleEventWidget event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event instanceof WidgetModel.SingleEventWidget.WidgetClicked)) {
            throw new NoWhenBranchMatchedException();
        }
        rewardsWidgetPresenter.workflowManager.launch("rewards");
        return Unit.INSTANCE;
    }

    public final WorkflowManager getWorkflowManager() {
        return this.workflowManager;
    }

    @Override // com.amazon.rabbit.widgets.homescreen.presenters.AccentWidgetPresenter, com.amazon.rabbit.widgets.homescreen.presenters.WidgetPresenter, software.amazon.app.platform.presenter.molecule.MoleculePresenter
    @Composable
    public WidgetModel.AccentWidget present(Unit unit, Composer composer, int i2) {
        if (BasicTooltipKt$$ExternalSyntheticOutline2.m(unit, HistoryManagerImpl.INPUT_KEY, composer, -2104200672)) {
            ComposerKt.traceEventStart(-2104200672, i2, -1, "com.amazon.rabbit.widgets.homescreen.presenters.widgets.RewardsWidgetPresenter.present (RewardsWidgetPresenter.kt:21)");
        }
        if (!this.isRewardsWidgetEnabled) {
            WidgetModel.AccentWidget.Hidden hidden = new WidgetModel.AccentWidget.Hidden("rewards");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return hidden;
        }
        boolean zChangedInstance = composer.changedInstance(this);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new RememberSaveableKt$$ExternalSyntheticLambda1(this, 6);
            composer.updateRememberedValue(objRememberedValue);
        }
        WidgetModel.AccentWidget.Visible visible = new WidgetModel.AccentWidget.Visible("rewards", "rewards", SUBTITLE_KEY, "rewards", (Function1) objRememberedValue);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return visible;
    }
}
