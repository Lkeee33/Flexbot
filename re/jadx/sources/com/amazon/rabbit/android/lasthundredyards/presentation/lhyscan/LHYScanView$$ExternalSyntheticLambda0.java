package com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import com.amazon.rabbit.activityhub.standingsV3.details.overview.StandingOverviewWidgetV3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class LHYScanView$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ ViewGroup f$0;

    public /* synthetic */ LHYScanView$$ExternalSyntheticLambda0(ViewGroup viewGroup, int i2) {
        this.$r8$classId = i2;
        this.f$0 = viewGroup;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.$r8$classId;
        ViewGroup viewGroup = this.f$0;
        switch (i2) {
            case 0:
                LHYScanView.hideLabelInViewBanner$lambda$2$0((LHYScanView) viewGroup, valueAnimator);
                break;
            default:
                StandingOverviewWidgetV3.addAtRiskAlertAnimations$lambda$1((StandingOverviewWidgetV3) viewGroup, valueAnimator);
                break;
        }
    }
}
