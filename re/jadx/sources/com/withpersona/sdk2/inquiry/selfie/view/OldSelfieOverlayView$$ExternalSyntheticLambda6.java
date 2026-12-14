package com.withpersona.sdk2.inquiry.selfie.view;

import android.view.KeyEvent;
import android.view.View;
import com.amazon.rabbit.android.presentation.onboarding.OnboardingWebActivity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes19.dex */
public final /* synthetic */ class OldSelfieOverlayView$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ KeyEvent.Callback f$0;

    public /* synthetic */ OldSelfieOverlayView$$ExternalSyntheticLambda6(KeyEvent.Callback callback, int i2) {
        this.$r8$classId = i2;
        this.f$0 = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.$r8$classId;
        KeyEvent.Callback callback = this.f$0;
        switch (i2) {
            case 0:
                ((View) callback).setVisibility(4);
                break;
            default:
                ((OnboardingWebActivity) callback).finishWithSuccess();
                break;
        }
    }
}
