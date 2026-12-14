package com.google.android.material.animation;

import a.V$$ExternalSyntheticOutline0;
import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes12.dex */
public class MatrixEvaluator implements TypeEvaluator<Matrix> {
    public final float[] tempStartValues = new float[9];
    public final float[] tempEndValues = new float[9];
    public final Matrix tempMatrix = new Matrix();

    @Override // android.animation.TypeEvaluator
    @NonNull
    public Matrix evaluate(float f2, @NonNull Matrix matrix, @NonNull Matrix matrix2) {
        float[] fArr = this.tempStartValues;
        matrix.getValues(fArr);
        float[] fArr2 = this.tempEndValues;
        matrix2.getValues(fArr2);
        for (int i2 = 0; i2 < 9; i2++) {
            float f3 = fArr2[i2];
            float f4 = fArr[i2];
            fArr2[i2] = V$$ExternalSyntheticOutline0.m(f3, f4, f2, f4);
        }
        Matrix matrix3 = this.tempMatrix;
        matrix3.setValues(fArr2);
        return matrix3;
    }
}
