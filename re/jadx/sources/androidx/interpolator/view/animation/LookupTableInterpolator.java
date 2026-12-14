package androidx.interpolator.view.animation;

import a.V$$ExternalSyntheticOutline0;
import android.view.animation.Interpolator;
import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes22.dex */
abstract class LookupTableInterpolator implements Interpolator {
    private final float mStepSize;
    private final float[] mValues;

    public LookupTableInterpolator(float[] fArr) {
        this.mValues = fArr;
        this.mStepSize = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f2) {
        if (f2 >= 1.0f) {
            return 1.0f;
        }
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.mValues;
        int iMin = Math.min((int) ((fArr.length - 1) * f2), fArr.length - 2);
        float f3 = this.mStepSize;
        float fM = Exif$$ExternalSyntheticOutline0.m(iMin, f3, f2, f3);
        float[] fArr2 = this.mValues;
        float f4 = fArr2[iMin];
        return V$$ExternalSyntheticOutline0.m(fArr2[iMin + 1], f4, fM, f4);
    }
}
