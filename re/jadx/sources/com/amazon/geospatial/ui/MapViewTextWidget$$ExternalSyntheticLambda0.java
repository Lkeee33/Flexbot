package com.amazon.geospatial.ui;

import android.view.View;
import com.amazon.maps.engagement.widget.annotation.MediaAnnotationController;
import com.amazon.meridian.sidemenu.MeridianSideMenu;
import com.amazon.rabbit.activityhub.rewards.details.RewardsDetailsSummaryView;
import com.amazon.rabbit.android.business.businesshours.BusinessHoursPhotoCaptureView;
import com.amazon.rabbit.android.communication.iris.media.confirmmedia.ConfirmPhotoView;
import com.amazon.rabbit.android.keyforbusiness.lockbox.unlocksuccess.LockboxUnlockSuccessView;
import com.amazon.rabbit.android.presentation.login.LoginFragment;
import com.amazon.rabbit.android.presentation.pickup.PickupConfirmationFragment;
import com.scandit.datacapture.core.internal.sdk.ui.cardscarousel.CardsCarouselView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class MapViewTextWidget$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MapViewTextWidget$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MapViewTextWidget.lambda$0$0((MapViewTextWidget) obj, view);
                break;
            case 1:
                MediaAnnotationController.setupMenuButtons$lambda$1((MediaAnnotationController) obj, view);
                break;
            case 2:
                MeridianSideMenu.updateHeaderClose$lambda$0((MeridianSideMenu) obj, view);
                break;
            case 3:
                RewardsDetailsSummaryView.linkRewardMessage$lambda$0((RewardsDetailsSummaryView) obj, view);
                break;
            case 4:
                ((BusinessHoursPhotoCaptureView) obj).toggleFlash();
                break;
            case 5:
                ConfirmPhotoView._init_$lambda$0((ConfirmPhotoView) obj, view);
                break;
            case 6:
                LockboxUnlockSuccessView.initNewUxLayout$lambda$0((LockboxUnlockSuccessView) obj, view);
                break;
            case 7:
                ((LoginFragment) obj).navigateBack();
                break;
            case 8:
                ((PickupConfirmationFragment) obj).lambda$onCreateView$2(view);
                break;
            default:
                CardsCarouselView.d((CardsCarouselView) obj, view);
                break;
        }
    }
}
