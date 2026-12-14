package androidx.constraintlayout.compose;

import androidx.compose.ui.graphics.colorspace.DoubleFunction;
import androidx.compose.ui.graphics.colorspace.Rgb;
import androidx.compose.ui.graphics.colorspace.TransferParameters;
import androidx.compose.ui.unit.Density;
import androidx.constraintlayout.core.state.CorePixelDp;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes13.dex */
public final /* synthetic */ class MotionMeasurer$$ExternalSyntheticLambda0 implements DoubleFunction, CorePixelDp {
    public final /* synthetic */ Object f$0;

    public /* synthetic */ MotionMeasurer$$ExternalSyntheticLambda0(Object obj) {
        this.f$0 = obj;
    }

    @Override // androidx.compose.ui.graphics.colorspace.DoubleFunction
    public double invoke(double d2) {
        return Rgb.Companion.generateEotf$lambda$1((TransferParameters) this.f$0, d2);
    }

    @Override // androidx.constraintlayout.core.state.CorePixelDp
    public float toPixels(float f2) {
        return MotionMeasurer.transition$lambda$1((Density) this.f$0, f2);
    }
}
