package com.withpersona.sdk2.inquiry.ui;

import android.view.View;
import com.amazon.rabbit.android.itinerary.databinding.FragmentItineraryListBinding;
import com.amazon.rabbit.android.presentation.itinerary.ItineraryListFragment;
import com.amazon.rabbit.android.presentation.wayfinding.overview.WayfindingOverviewRouter;
import com.amazon.rds.modal.RDSModal;
import com.withpersona.sdk2.inquiry.steps.ui.components.UiComponent;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class UiScreenRunner$$ExternalSyntheticLambda42 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ Object f$1;

    public /* synthetic */ UiScreenRunner$$ExternalSyntheticLambda42(int i2, Object obj, Object obj2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
        this.f$1 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                UiScreenRunner.updateRendering$lambda$46((UiScreenRunner) this.f$0, (UiComponent) this.f$1, view);
                break;
            case 1:
                ((ItineraryListFragment) this.f$0).lambda$onCreateView$1((FragmentItineraryListBinding) this.f$1, view);
                break;
            default:
                WayfindingOverviewRouter.showContinueToNextStopDialog$lambda$1$0$0((RDSModal) this.f$0, (WayfindingOverviewRouter) this.f$1, view);
                break;
        }
    }
}
