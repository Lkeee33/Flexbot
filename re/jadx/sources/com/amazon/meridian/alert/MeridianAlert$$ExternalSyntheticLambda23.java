package com.amazon.meridian.alert;

import android.view.View;
import com.amazon.rabbit.android.dvic.presentation.vehicleinspection.takephoto.TakePhotoView;
import com.amazon.rabbit.android.onroad.presentation.viewembeddedguide.ViewEmbeddedGuideView;
import com.amazon.rabbit.android.presentation.alert.dialog.CallSupportAgentDialog;
import com.amazon.rabbit.android.presentation.home.dsp.DspHomeScreenFragment;
import com.amazon.rabbit.android.presentation.itinerary.injection.RouteInjectionCardView;
import com.amazon.rabbit.avd.presentation.AgeInputDialog;
import com.amazon.visualnav.internal.ui.RouteOverviewButton;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes26.dex */
public final /* synthetic */ class MeridianAlert$$ExternalSyntheticLambda23 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MeridianAlert$$ExternalSyntheticLambda23(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                MeridianAlert.updateClose$lambda$0((MeridianAlert) obj, view);
                break;
            case 1:
                TakePhotoView._init_$lambda$0((TakePhotoView) obj, view);
                break;
            case 2:
                ViewEmbeddedGuideView.render$lambda$1((ViewEmbeddedGuideView) obj, view);
                break;
            case 3:
                ((CallSupportAgentDialog) obj).lambda$onCreateView$0(view);
                break;
            case 4:
                ((DspHomeScreenFragment) obj).lambda$onCreateView$2(view);
                break;
            case 5:
                RouteInjectionCardView.bindSummary$lambda$2((RouteInjectionCardView) obj, view);
                break;
            case 6:
                AgeInputDialog.setUpButtonLayout$lambda$0$1((AgeInputDialog) obj, view);
                break;
            default:
                ((RouteOverviewButton) obj).onRouteOverviewButtonClicked();
                break;
        }
    }
}
