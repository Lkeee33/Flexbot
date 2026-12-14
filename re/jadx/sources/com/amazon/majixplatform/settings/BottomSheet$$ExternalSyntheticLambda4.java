package com.amazon.majixplatform.settings;

import android.animation.ValueAnimator;
import com.amazon.rabbit.android.scanner.id.IdScannerView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class BottomSheet$$ExternalSyntheticLambda4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BottomSheet$$ExternalSyntheticLambda4(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                BottomSheet.enterAnimation$lambda$0$0((BottomSheet) obj, valueAnimator);
                break;
            default:
                IdScannerView.createOverlayColorAnimation$lambda$0$0((IdScannerView) obj, valueAnimator);
                break;
        }
    }
}
