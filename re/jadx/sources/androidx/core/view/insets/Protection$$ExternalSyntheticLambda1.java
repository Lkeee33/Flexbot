package androidx.core.view.insets;

import android.animation.ValueAnimator;
import com.amazon.meridian.input.MeridianInput;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class Protection$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ Protection$$ExternalSyntheticLambda1(Object obj, int i2) {
        this.$r8$classId = i2;
        this.f$0 = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.$r8$classId;
        Object obj = this.f$0;
        switch (i2) {
            case 0:
                ((Protection) obj).lambda$animateAlpha$0(valueAnimator);
                break;
            default:
                MeridianInput.animateLabelDown$lambda$0((MeridianInput) obj, valueAnimator);
                break;
        }
    }
}
