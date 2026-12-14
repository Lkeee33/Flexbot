package com.amazon.rabbit.lapin.compose.meridian;

import android.view.View;
import com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.PreferredSchedulingActivity;
import com.amazon.lastmile.incidentreport.presentation.ActionableContentPresenter;
import com.amazon.rabbit.activityhub.rewards.widget.bric.RewardsWidgetView;
import com.amazon.rabbit.android.accesspoints.presentation.connecttocoreblelockers.ConnectToCoreBleView;
import com.amazon.rabbit.android.presentation.core.OptionsDialog;
import com.amazon.rabbit.android.presentation.displayactionabletext.DisplayActionableTextView;
import com.amazon.rabbit.business.arrivalscan.ArrivalScanIncorrectLocationView;
import com.amazon.rabbit.incidentreport.presentation.ActionableContentRenderer;
import com.amazon.rabbit.platform.authentication.ui.brics.accountmigrationnotice.AccountMigrationNoticeView;
import com.withpersona.sdk2.inquiry.steps.ui.components.InputCheckboxComponentKt;
import com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiInputCheckboxBinding;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class MIconKt$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MIconKt$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Function0) obj).invoke();
                break;
            case 1:
                PreferredSchedulingActivity.onCreate$lambda$1$0((PreferredSchedulingActivity) obj, view);
                break;
            case 2:
                RewardsWidgetView.renderRewardsBody$lambda$0((RewardsWidgetView) obj, view);
                break;
            case 3:
                ConnectToCoreBleView._init_$lambda$0((ConnectToCoreBleView) obj, view);
                break;
            case 4:
                ((OptionsDialog) obj).lambda$setupIncidentReport$3(view);
                break;
            case 5:
                DisplayActionableTextView.setButton$lambda$0$1$0((DisplayActionableTextView) obj, view);
                break;
            case 6:
                ArrivalScanIncorrectLocationView._init_$lambda$0((ArrivalScanIncorrectLocationView) obj, view);
                break;
            case 7:
                ActionableContentRenderer.renderModel$lambda$1$1$0((ActionableContentPresenter.Model) obj, view);
                break;
            case 8:
                AccountMigrationNoticeView.render$lambda$0((AccountMigrationNoticeView) obj, view);
                break;
            default:
                InputCheckboxComponentKt.makeView$lambda$12$lambda$4((Pi2UiInputCheckboxBinding) obj, view);
                break;
        }
    }
}
