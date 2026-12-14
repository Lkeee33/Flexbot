package com.amazon.flex.scheduling.instantoffers.ui;

import android.view.View;
import com.amazon.flex.scheduling.reservations.workschedule.assignmentdetails.AssignmentDetailsView;
import com.amazon.rabbit.android.presentation.account.DspAccountHomeFragment;
import com.amazon.rabbit.android.presentation.itinerary.ItinerarySummaryDetailActivity;
import com.amazon.rabbit.android.presentation.promptfornetworkconnectivity.PromptForNetworkConnectivityView;
import com.scandit.datacapture.barcode.internal.module.spark.ui.minipreview.N;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes23.dex */
public final /* synthetic */ class InstantOfferMapFragment$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ InstantOfferMapFragment$$ExternalSyntheticLambda6(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                InstantOfferMapFragment.onViewCreated$lambda$0((InstantOfferMapFragment) obj, view);
                break;
            case 1:
                AssignmentDetailsView.substituteModal_delegate$lambda$0$0((AssignmentDetailsView) obj, view);
                break;
            case 2:
                DspAccountHomeFragment.setPhoneNumberRowClickListener$lambda$0((DspAccountHomeFragment) obj, view);
                break;
            case 3:
                ((ItinerarySummaryDetailActivity) obj).lambda$setUpBridgeToWorkButton$0(view);
                break;
            case 4:
                PromptForNetworkConnectivityView.render$lambda$0((PromptForNetworkConnectivityView) obj, view);
                break;
            default:
                N.f((N) obj, view);
                break;
        }
    }
}
