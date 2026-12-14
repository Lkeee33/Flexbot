package com.amazon.meridian.modal;

import android.view.View;
import com.amazon.maps.engagement.widget.annotation.MediaAnnotationController;
import com.amazon.rabbit.activityhub.rewards.details.RewardsDetailsSummaryView;
import com.amazon.rabbit.android.business.businesshours.BusinessHoursPhotoCaptureView;
import com.amazon.rabbit.android.forwardnode.presentation.pickupsummary.PickupSummaryView;
import com.amazon.rabbit.android.presentation.login.LoginFragment;
import com.amazon.rabbit.android.presentation.pickup.PickupConfirmationFragment;
import com.amazon.rabbit.android.presentation.scan.barcode.ManualBarcodeEntryFragment;
import com.amazon.rabbit.routeassignment.dischargescreen.DischargeScreenContentView;
import com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.CardsCarouselView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianModal$$ExternalSyntheticLambda9 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MeridianModal$$ExternalSyntheticLambda9(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((MeridianModal) obj).dismiss();
                break;
            case 1:
                MediaAnnotationController.setupMenuButtons$lambda$0((MediaAnnotationController) obj, view);
                break;
            case 2:
                RewardsDetailsSummaryView.renderFooter$lambda$0((RewardsDetailsSummaryView) obj, view);
                break;
            case 3:
                ((BusinessHoursPhotoCaptureView) obj).takePhoto();
                break;
            case 4:
                PickupSummaryView.render$lambda$0((PickupSummaryView) obj, view);
                break;
            case 5:
                LoginFragment.initializeViewForWorkflowType$lambda$0((LoginFragment) obj, view);
                break;
            case 6:
                ((PickupConfirmationFragment) obj).lambda$onCreateView$1(view);
                break;
            case 7:
                ((ManualBarcodeEntryFragment) obj).onConfirm();
                break;
            case 8:
                DischargeScreenContentView.setupButton$lambda$1((DischargeScreenContentView) obj, view);
                break;
            default:
                CardsCarouselView.c((CardsCarouselView) obj, view);
                break;
        }
    }
}
