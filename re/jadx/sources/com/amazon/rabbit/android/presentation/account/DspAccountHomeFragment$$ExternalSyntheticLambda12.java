package com.amazon.rabbit.android.presentation.account;

import android.view.View;
import com.amazon.rabbit.android.presentation.presentinstructions.PresentInstructionsView;
import com.amazon.rabbit.lmp.earnings.presentation.common.viewholder.widgetfeed.ReportProblemWidgetViewHolder;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class DspAccountHomeFragment$$ExternalSyntheticLambda12 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DspAccountHomeFragment$$ExternalSyntheticLambda12(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                DspAccountHomeFragment.setupBindings$lambda$1((DspAccountHomeFragment) obj, view);
                break;
            case 1:
                PresentInstructionsView.render$lambda$1$0((PresentInstructionsView) obj, view);
                break;
            default:
                ReportProblemWidgetViewHolder.bindContactSupportButton$lambda$0((ReportProblemWidgetViewHolder) obj, view);
                break;
        }
    }
}
