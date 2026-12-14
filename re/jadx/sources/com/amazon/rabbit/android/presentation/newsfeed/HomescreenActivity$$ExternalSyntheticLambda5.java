package com.amazon.rabbit.android.presentation.newsfeed;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.step.StepView;
import com.amazon.rabbit.android.presentation.acknowledgement.AcknowledgeItemsView;
import com.amazon.rabbit.android.presentation.debug.EditTreatmentOverridesFragment;
import com.amazon.rabbit.returns.business.endofroutesummary.EndOfRouteSummaryView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class HomescreenActivity$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ HomescreenActivity$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((HomescreenActivity) obj).showHelpOptions();
                break;
            case 1:
                StepView._init_$lambda$0((StepView) obj, view);
                break;
            case 2:
                AcknowledgeItemsView.lambda$0$1((AcknowledgeItemsView) obj, view);
                break;
            case 3:
                EditTreatmentOverridesFragment.onCreateView$lambda$0$0((EditTreatmentOverridesFragment) obj, view);
                break;
            default:
                EndOfRouteSummaryView.secondaryButtonCallback$lambda$0((EndOfRouteSummaryView) obj, view);
                break;
        }
    }
}
