package com.amazon.geo.mapsv2.internal.mapbox;

import android.view.View;
import androidx.compose.material.DrawerKt$$ExternalSyntheticLambda15;
import com.amazon.maps.engagement.widget.annotation.MediaAnnotationController;
import com.amazon.rabbit.activityhub.rewards.details.RewardsDetailsSummaryView;
import com.amazon.rabbit.android.business.businesshours.photoreview.BusinessHoursPhotoReviewView;
import com.amazon.rabbit.android.presentation.instant.offers.IOHomeScreenFragment;
import com.amazon.rabbit.android.presentation.scan.packagescanner.PackageScannerView;
import com.amazon.rabbit.routeassignment.presentation.dsplite.DSPLiteWaitForRouteAssignView;
import com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.CardsCarouselView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class LocationFinderButton$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LocationFinderButton$$ExternalSyntheticLambda2(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((LocationFinderButton) obj).toggleState();
                break;
            case 1:
                ((MediaAnnotationController) obj).redoLastEdit();
                break;
            case 2:
                RewardsDetailsSummaryView.renderHeaderReward$lambda$0((RewardsDetailsSummaryView) obj, view);
                break;
            case 3:
                BusinessHoursPhotoReviewView._init_$lambda$0((BusinessHoursPhotoReviewView) obj, view);
                break;
            case 4:
                ((IOHomeScreenFragment) obj).lambda$onViewCreated$0(view);
                break;
            case 5:
                PackageScannerView._init_$lambda$1((PackageScannerView) obj, view);
                break;
            case 6:
                DSPLiteWaitForRouteAssignView.manualPickupClickListener$lambda$0((DSPLiteWaitForRouteAssignView) obj, view);
                break;
            case 7:
                CardsCarouselView.a((CardsCarouselView) obj, view);
                break;
            default:
                ((DrawerKt$$ExternalSyntheticLambda15) obj).invoke();
                break;
        }
    }
}
