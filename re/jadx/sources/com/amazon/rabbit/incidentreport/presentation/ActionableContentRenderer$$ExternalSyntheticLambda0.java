package com.amazon.rabbit.incidentreport.presentation;

import android.view.View;
import com.amazon.flex.scheduling.options.preferredscheduling.viewlayer.PreferredSchedulingActivity;
import com.amazon.lastmile.incidentreport.presentation.ActionableContentPresenter;
import com.amazon.rabbit.android.presentation.displayactionabletext.DisplayActionableTextView;
import com.amazon.rabbit.android.presentation.stopdetail.LegacyDetailDrawerFragment;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes15.dex */
public final /* synthetic */ class ActionableContentRenderer$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ActionableContentRenderer$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ActionableContentRenderer.renderModel$lambda$1$0((ActionableContentPresenter.Model) obj, view);
                break;
            case 1:
                PreferredSchedulingActivity.onCreate$lambda$0$0((PreferredSchedulingActivity) obj, view);
                break;
            case 2:
                DisplayActionableTextView.setButton$lambda$0$0$1((DisplayActionableTextView) obj, view);
                break;
            default:
                ((LegacyDetailDrawerFragment) obj).lambda$onViewCreated$0(view);
                break;
        }
    }
}
