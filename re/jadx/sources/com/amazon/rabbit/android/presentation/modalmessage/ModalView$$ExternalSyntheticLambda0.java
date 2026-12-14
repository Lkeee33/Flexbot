package com.amazon.rabbit.android.presentation.modalmessage;

import android.view.View;
import com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.revieworder.ReviewOrderView;
import com.amazon.rabbit.android.lasthundredyards.presentation.lhyscan.LHYScanView;
import com.amazon.rabbit.android.presentation.virtualid.PhotoUploadCaptureActivity;
import com.amazon.rabbit.platform.authentication.ui.brics.signinpassword.SignInPasswordView;
import com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner;
import com.withpersona.sdk2.inquiry.ui.SignatureBottomSheetController;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class ModalView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ModalView$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((ModalView) obj).onCloseButtonClicked();
                break;
            case 1:
                ReviewOrderView._init_$lambda$1((ReviewOrderView) obj, view);
                break;
            case 2:
                ((LHYScanView) obj).hideLabelInViewBanner(true);
                break;
            case 3:
                ((PhotoUploadCaptureActivity) obj).onClickUsePhoto();
                break;
            case 4:
                ((Function0) obj).invoke();
                break;
            case 5:
                ((SignInPasswordView) obj).handleForgotPasswordEvent();
                break;
            case 6:
                CameraScreenRunner.showRendering$lambda$4((CameraScreenRunner) obj, view);
                break;
            default:
                SignatureBottomSheetController.setupIfNeeded$lambda$13((SignatureBottomSheetController) obj, view);
                break;
        }
    }
}
