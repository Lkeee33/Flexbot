package com.facebook.react.devsupport;

import android.view.View;
import com.amazon.lastmile.incidentreport.presentation.SelectionQuestionPresenter;
import com.amazon.rabbit.android.presentation.avd.IdScanFragment;
import com.amazon.rabbit.android.presentation.itinerary.ItineraryActivity;
import com.amazon.rabbit.android.presentation.stops.ItineraryStopDetailActivity;
import com.amazon.rabbit.android.presentation.wayfinding.WayfindingSelectionFragment;
import com.amazon.rabbit.incidentreport.presentation.SelectionQuestionRenderer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RedBoxContentView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ RedBoxContentView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                RedBoxContentView.reportButtonOnClickListener$lambda$0((RedBoxContentView) obj, view);
                break;
            case 1:
                ((IdScanFragment) obj).lambda$onViewCreated$0(view);
                break;
            case 2:
                ((ItineraryActivity) obj).lambda$setUpBridgeToWorkButton$30(view);
                break;
            case 3:
                ((ItineraryStopDetailActivity) obj).lambda$setUpBridgeToWorkButton$0(view);
                break;
            case 4:
                WayfindingSelectionFragment.onViewCreated$lambda$5((WayfindingSelectionFragment) obj, view);
                break;
            default:
                SelectionQuestionRenderer.setFooter$lambda$0$0((SelectionQuestionPresenter.Model) obj, view);
                break;
        }
    }
}
