package com.amazon.majixplatform.settings;

import android.view.View;
import androidx.camera.core.impl.CameraStateRegistry;
import com.withpersona.sdk2.inquiry.governmentid.reviewCaptureScreen.BasicGovIdReviewCaptureViewController;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class BottomSheet$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BottomSheet$$ExternalSyntheticLambda0(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                BottomSheet.show$lambda$0((BottomSheet) obj);
                break;
            case 1:
                ((CameraStateRegistry.OnConfigureAvailableListener) obj).onConfigureAvailable();
                break;
            case 2:
                BasicGovIdReviewCaptureViewController.layoutActionButtons$lambda$32$lambda$31$lambda$30((BasicGovIdReviewCaptureViewController) obj);
                break;
            default:
                ((View) obj).setVisibility(4);
                break;
        }
    }
}
