package com.amazon.rabbit.android.presentation.stops;

import android.view.View;
import com.amazon.lastmile.incidentreport.presentation.PhotoUploadCapturePresenter;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.wasteservices.scanwastecontainer.ScanWasteContainerView;
import com.amazon.rabbit.android.onroad.presentation.displayqrcode.DisplayQRCodeView;
import com.amazon.rabbit.android.presentation.avd.AgeChallengeFragment;
import com.amazon.rabbit.android.presentation.core.RabbitDrawerManager;
import com.amazon.rabbit.android.presentation.navigation.NavigationActivity;
import com.amazon.rabbit.incidentreport.presentation.PhotoUploadCaptureRenderer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class DeliveryActivity$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ DeliveryActivity$$ExternalSyntheticLambda5(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((DeliveryActivity) obj).lambda$onCreate$0(view);
                break;
            case 1:
                ScanWasteContainerView._init_$lambda$0((ScanWasteContainerView) obj, view);
                break;
            case 2:
                DisplayQRCodeView.setup$lambda$1((DisplayQRCodeView) obj, view);
                break;
            case 3:
                ((AgeChallengeFragment) obj).lambda$onViewCreated$1(view);
                break;
            case 4:
                RabbitDrawerManager.lambda$0$4((RabbitDrawerManager) obj, view);
                break;
            case 5:
                ((NavigationActivity) obj).lambda$initializeViewsAndListeners$3(view);
                break;
            default:
                PhotoUploadCaptureRenderer.renderModel$lambda$1((PhotoUploadCapturePresenter.Model) obj, view);
                break;
        }
    }
}
