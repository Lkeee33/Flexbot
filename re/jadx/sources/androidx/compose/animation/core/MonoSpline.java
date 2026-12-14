package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.geo.mapsv2.internal.ActionJournalCrashListener;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: MonoSpline.kt */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0011J \u0010\u0014\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0011J\u0018\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0003H\u0002J \u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u0011J\u0018\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0011H\u0002R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Landroidx/compose/animation/core/MonoSpline;", "", ActionJournalCrashListener.ACTION_JOURNAL_LOG_TIME, "", "y", "", "periodicBias", "", "<init>", "([F[[FF)V", "timePoints", "values", "[[F", "tangents", "slopeTemp", "makeFloatArray", "a", "", "b", "(II)[[F", "getPos", WeightUnit.TONS, "j", "", "v", "Landroidx/compose/animation/core/AnimationVector;", "index", "getSlope", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MonoSpline {
    public static final int $stable = 8;
    private final float[] slopeTemp;
    private final float[][] tangents;
    private final float[] timePoints;
    private final float[][] values;

    public MonoSpline(float[] fArr, float[][] fArr2, float f2) {
        int i2;
        int length = fArr.length;
        int i3 = 0;
        int length2 = fArr2[0].length;
        this.slopeTemp = new float[length2];
        int i4 = length - 1;
        float[][] fArrMakeFloatArray = makeFloatArray(i4, length2);
        float[][] fArrMakeFloatArray2 = makeFloatArray(length, length2);
        for (int i5 = 0; i5 < length2; i5++) {
            int i6 = 0;
            while (i6 < i4) {
                int i7 = i6 + 1;
                float f3 = fArr[i7] - fArr[i6];
                float[] fArr3 = fArrMakeFloatArray[i6];
                float f4 = (fArr2[i7][i5] - fArr2[i6][i5]) / f3;
                fArr3[i5] = f4;
                if (i6 == 0) {
                    fArrMakeFloatArray2[i6][i5] = f4;
                } else {
                    fArrMakeFloatArray2[i6][i5] = (fArrMakeFloatArray[i6 - 1][i5] + f4) * 0.5f;
                }
                i6 = i7;
            }
            fArrMakeFloatArray2[i4][i5] = fArrMakeFloatArray[length - 2][i5];
        }
        if (!Float.isNaN(f2)) {
            for (int i8 = 0; i8 < length2; i8++) {
                float[] fArr4 = fArrMakeFloatArray[length - 2];
                float f5 = (1 - f2) * fArr4[i8];
                float[] fArr5 = fArrMakeFloatArray[0];
                float f6 = (fArr5[i8] * f2) + f5;
                fArr5[i8] = f6;
                fArr4[i8] = f6;
                fArrMakeFloatArray2[i4][i8] = f6;
                fArrMakeFloatArray2[0][i8] = f6;
            }
        }
        int i9 = 0;
        while (i9 < i4) {
            int i10 = i3;
            while (i10 < length2) {
                float f7 = fArrMakeFloatArray[i9][i10];
                if (f7 == 0.0f) {
                    fArrMakeFloatArray2[i9][i10] = 0.0f;
                    fArrMakeFloatArray2[i9 + 1][i10] = 0.0f;
                    i2 = length2;
                } else {
                    float f8 = fArrMakeFloatArray2[i9][i10] / f7;
                    int i11 = i9 + 1;
                    float f9 = fArrMakeFloatArray2[i11][i10] / f7;
                    i2 = length2;
                    float fHypot = (float) Math.hypot(f8, f9);
                    if (fHypot > 9.0d) {
                        float f10 = 3.0f / fHypot;
                        float[] fArr6 = fArrMakeFloatArray2[i9];
                        float[] fArr7 = fArrMakeFloatArray[i9];
                        fArr6[i10] = f8 * f10 * fArr7[i10];
                        fArrMakeFloatArray2[i11][i10] = f10 * f9 * fArr7[i10];
                    }
                }
                i10++;
                length2 = i2;
            }
            i9++;
            i3 = 0;
        }
        this.timePoints = fArr;
        this.values = fArr2;
        this.tangents = fArrMakeFloatArray2;
    }

    public static /* synthetic */ void getPos$default(MonoSpline monoSpline, float f2, AnimationVector animationVector, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        monoSpline.getPos(f2, animationVector, i2);
    }

    private final float getSlope(float time, int j2) {
        float[] fArr = this.timePoints;
        float[][] fArr2 = this.values;
        float[][] fArr3 = this.tangents;
        int length = fArr.length;
        int i2 = 0;
        float f2 = fArr[0];
        int i3 = length - 1;
        float f3 = fArr[i3];
        if (time < f2) {
            time = f2;
        }
        if (time <= f3) {
            f3 = time;
        }
        while (i2 < i3) {
            int i4 = i2 + 1;
            float f4 = fArr[i4];
            if (f3 <= f4) {
                float f5 = fArr2[i2][j2];
                float f6 = fArr2[i4][j2];
                float f7 = fArr3[i2][j2];
                float f8 = fArr3[i4][j2];
                float f9 = fArr[i2];
                float f10 = f4 - f9;
                return MonoSplineKt.hermiteDifferential(f10, (f3 - f9) / f10, f5, f6, f7, f8) / f10;
            }
            i2 = i4;
        }
        return 0.0f;
    }

    private final void getSlope(float time, float[] v2) {
        int length = this.values[0].length;
        float[] fArr = this.timePoints;
        int length2 = fArr.length;
        float f2 = fArr[0];
        int i2 = length2 - 1;
        float f3 = fArr[i2];
        if (time < f2) {
            time = f2;
        }
        if (time <= f3) {
            f3 = time;
        }
        if (v2.length < length) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            float[] fArr2 = this.timePoints;
            int i4 = i3 + 1;
            float f4 = fArr2[i4];
            if (f3 <= f4) {
                float f5 = fArr2[i3];
                float f6 = f4 - f5;
                float f7 = (f3 - f5) / f6;
                for (int i5 = 0; i5 < length; i5++) {
                    float[][] fArr3 = this.values;
                    float f8 = fArr3[i3][i5];
                    float f9 = fArr3[i4][i5];
                    float[][] fArr4 = this.tangents;
                    v2[i5] = MonoSplineKt.hermiteDifferential(f6, f7, f8, f9, fArr4[i3][i5], fArr4[i4][i5]) / f6;
                }
                return;
            }
            i3 = i4;
        }
    }

    public static /* synthetic */ void getSlope$default(MonoSpline monoSpline, float f2, AnimationVector animationVector, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        monoSpline.getSlope(f2, animationVector, i2);
    }

    private final float[][] makeFloatArray(int a2, int b2) {
        float[][] fArr = new float[a2][];
        for (int i2 = 0; i2 < a2; i2++) {
            fArr[i2] = new float[b2];
        }
        return fArr;
    }

    public final float getPos(float t2, int j2) {
        int i2;
        float[][] fArr = this.values;
        float[][] fArr2 = this.tangents;
        float[] fArr3 = this.timePoints;
        int length = fArr3.length;
        int i3 = 0;
        if (t2 <= fArr3[0]) {
            i2 = 0;
        } else {
            i2 = length - 1;
            if (t2 < fArr3[i2]) {
                i2 = -1;
            }
        }
        if (i2 != -1) {
            float f2 = fArr[i2][j2];
            float f3 = fArr3[i2];
            return ((t2 - f3) * getSlope(f3, j2)) + f2;
        }
        int i4 = length - 1;
        while (i3 < i4) {
            float[] fArr4 = this.timePoints;
            float f4 = fArr4[i3];
            if (t2 == f4) {
                return fArr[i3][j2];
            }
            int i5 = i3 + 1;
            float f5 = fArr4[i5];
            if (t2 < f5) {
                float f6 = f5 - f4;
                return MonoSplineKt.hermiteInterpolate(f6, (t2 - f4) / f6, fArr[i3][j2], fArr[i5][j2], fArr2[i3][j2], fArr2[i5][j2]);
            }
            i3 = i5;
        }
        return 0.0f;
    }

    public final void getPos(float time, AnimationVector v2, int index) {
        int i2;
        float[] fArr = this.timePoints;
        int length = fArr.length;
        int i3 = 0;
        int length2 = this.values[0].length;
        if (time <= fArr[0]) {
            i2 = 0;
        } else {
            i2 = length - 1;
            if (time < fArr[i2]) {
                i2 = -1;
            }
        }
        if (i2 != -1) {
            getSlope(fArr[i2], this.slopeTemp);
            while (i3 < length2) {
                v2.set$animation_core(i3, ((time - this.timePoints[i2]) * this.slopeTemp[i3]) + this.values[i2][i3]);
                i3++;
            }
            return;
        }
        int i4 = length - 1;
        int i5 = index;
        while (i5 < i4) {
            float[] fArr2 = this.timePoints;
            float f2 = fArr2[i5];
            if (time == f2) {
                while (i3 < length2) {
                    v2.set$animation_core(i3, this.values[i5][i3]);
                    i3++;
                }
                return;
            }
            int i6 = i5 + 1;
            float f3 = fArr2[i6];
            if (time < f3) {
                float f4 = f3 - f2;
                float f5 = (time - f2) / f4;
                while (i3 < length2) {
                    float[][] fArr3 = this.values;
                    float f6 = fArr3[i5][i3];
                    float f7 = fArr3[i6][i3];
                    float[][] fArr4 = this.tangents;
                    v2.set$animation_core(i3, MonoSplineKt.hermiteInterpolate(f4, f5, f6, f7, fArr4[i5][i3], fArr4[i6][i3]));
                    i3++;
                }
                return;
            }
            i5 = i6;
        }
    }

    public final void getSlope(float time, AnimationVector v2, int index) {
        int i2;
        float[] fArr = this.timePoints;
        float[][] fArr2 = this.values;
        float[][] fArr3 = this.tangents;
        int length = fArr.length;
        int i3 = 0;
        int length2 = fArr2[0].length;
        if (time <= fArr[0]) {
            i2 = 0;
        } else {
            i2 = length - 1;
            if (time < fArr[i2]) {
                i2 = -1;
            }
        }
        if (i2 != -1) {
            float[] fArr4 = fArr3[i2];
            if (fArr4.length < length2) {
                return;
            }
            while (i3 < length2) {
                v2.set$animation_core(i3, fArr4[i3]);
                i3++;
            }
            return;
        }
        int i4 = length - 1;
        int i5 = index;
        while (i5 < i4) {
            int i6 = i5 + 1;
            float f2 = fArr[i6];
            if (time <= f2) {
                float f3 = fArr[i5];
                float f4 = f2 - f3;
                float f5 = (time - f3) / f4;
                while (i3 < length2) {
                    v2.set$animation_core(i3, MonoSplineKt.hermiteDifferential(f4, f5, fArr2[i5][i3], fArr2[i6][i3], fArr3[i5][i3], fArr3[i6][i3]) / f4);
                    i3++;
                }
                return;
            }
            i5 = i6;
        }
    }
}
