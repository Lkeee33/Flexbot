package com.amazon.majixplatform.settings;

import android.animation.ValueAnimator;
import com.amazon.visualnav.internal.ui.tripsafety.TripSafetyView;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes24.dex */
public final /* synthetic */ class BottomSheet$$ExternalSyntheticLambda3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ BottomSheet$$ExternalSyntheticLambda3(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                BottomSheet.exitAnimation$lambda$1((BottomSheet) obj, valueAnimator);
                break;
            default:
                TripSafetyView.animatePanelTo$lambda$0$0((TripSafetyView) obj, valueAnimator);
                break;
        }
    }
}
