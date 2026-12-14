package com.amazon.rabbit.android.auth.loginv2;

import android.app.AlertDialog;
import android.view.View;
import com.amazon.rabbit.android.presentation.alert.notification.PickupExceptionDialog;
import com.amazon.rabbit.android.presentation.surveys.SurveyWelcomePageFragment;
import com.amazon.rabbit.android.questionverification.presentation.photoverification.reviewallphotos.ReviewAllPhotosView;
import com.amazon.rabbit.blockextension.taskhandlers.extensionoffermodal.ExtensionOfferModalView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes27.dex */
public final /* synthetic */ class LoginView$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ LoginView$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                LoginView.setupDebugButtons$lambda$0((LoginView) obj, view);
                break;
            case 1:
                ((AlertDialog) obj).dismiss();
                break;
            case 2:
                PickupExceptionDialog.onCreateView$lambda$3$0((PickupExceptionDialog) obj, view);
                break;
            case 3:
                ((SurveyWelcomePageFragment) obj).onSkipButtonClicked();
                break;
            case 4:
                ReviewAllPhotosView._init_$lambda$0((ReviewAllPhotosView) obj, view);
                break;
            default:
                ExtensionOfferModalView.primaryButtonClick$lambda$0((ExtensionOfferModalView) obj, view);
                break;
        }
    }
}
