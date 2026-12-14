package com.amazon.rabbit.android.presentation.core;

import android.view.View;
import com.amazon.rabbit.activityhub.standingsV3.performanceInsight.modals.PerformanceInsightModalsView;
import com.amazon.rabbit.android.presentation.autoassign.waiting.AutoAssignWaitView;
import com.amazon.rabbit.android.presentation.feedback.BusinessHoursEditFragment;
import com.amazon.rabbit.android.presentation.multiturn.failure.MultiTurnFailureView;
import com.amazon.rabbit.android.presentation.virtualid.PhotoUploadCaptureActivity;
import com.amazon.rabbit.platform.authentication.ui.brics.splashscreen.SplashScreenView;
import com.amazon.visualnav.internal.ui.views.GraduatedNavigationToastView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class RabbitDrawerManager$$ExternalSyntheticLambda24 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RabbitDrawerManager$$ExternalSyntheticLambda24(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RabbitDrawerManager.setupBasicMenuItems$lambda$0((RabbitDrawerManager) obj, view);
                break;
            case 1:
                ((PerformanceInsightModalsView) obj).handleCloseButtonClickEvent();
                break;
            case 2:
                AutoAssignWaitView.proceedToCommingledRouteClickListener$lambda$0((AutoAssignWaitView) obj, view);
                break;
            case 3:
                ((BusinessHoursEditFragment) obj).lambda$onCreateView$1(view);
                break;
            case 4:
                MultiTurnFailureView.refreshClickListener$lambda$0((MultiTurnFailureView) obj, view);
                break;
            case 5:
                ((PhotoUploadCaptureActivity) obj).hideNetworkErrorView();
                break;
            case 6:
                SplashScreenView.render$lambda$0((SplashScreenView) obj, view);
                break;
            default:
                ((GraduatedNavigationToastView) obj).hideToastView();
                break;
        }
    }
}
