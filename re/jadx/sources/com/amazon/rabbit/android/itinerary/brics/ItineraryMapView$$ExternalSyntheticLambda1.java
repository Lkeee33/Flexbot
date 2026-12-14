package com.amazon.rabbit.android.itinerary.brics;

import android.view.View;
import com.amazon.rabbit.android.presentation.alcohol.AgeVerifiedDeliveryFragment;
import com.amazon.rabbit.android.presentation.home.ScheduledDriverHomeScreenFragment;
import com.amazon.rabbit.returns.business.instationconfirmation.InStationConfirmationView;
import com.amazon.rabbit.unifiedpickups.presentation.customerreturn.singlepackagescan.SinglePackageScanView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ItineraryMapView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ItineraryMapView$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ItineraryMapView._init_$lambda$2((ItineraryMapView) obj, view);
                break;
            case 1:
                ((AgeVerifiedDeliveryFragment) obj).lambda$onViewCreated$1(view);
                break;
            case 2:
                ((ScheduledDriverHomeScreenFragment) obj).showIOLearnMoreModal();
                break;
            case 3:
                InStationConfirmationView.callback$lambda$0((InStationConfirmationView) obj, view);
                break;
            default:
                SinglePackageScanView.initView$lambda$1((SinglePackageScanView) obj, view);
                break;
        }
    }
}
