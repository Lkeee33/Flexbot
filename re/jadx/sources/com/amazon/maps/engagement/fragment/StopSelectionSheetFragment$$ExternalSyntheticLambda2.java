package com.amazon.maps.engagement.fragment;

import android.view.View;
import com.amazon.lastmile.dangeralert.presentation.DangerAlertSuccessPresenter;
import com.amazon.rabbit.android.onroad.presentation.gotolocation.GoToLocationView;
import com.amazon.rabbit.android.presentation.itinerary.ItineraryListFragment;
import com.amazon.rabbit.incidentreport.presentation.dangeralert.DangerAlertSuccessRenderer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class StopSelectionSheetFragment$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ StopSelectionSheetFragment$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((StopSelectionSheetFragment) obj).submitFeedback();
                break;
            case 1:
                GoToLocationView._init_$lambda$5((GoToLocationView) obj, view);
                break;
            case 2:
                ((ItineraryListFragment) obj).lambda$onCreateView$2(view);
                break;
            default:
                DangerAlertSuccessRenderer.renderModel$lambda$0$0((DangerAlertSuccessPresenter.Model) obj, view);
                break;
        }
    }
}
