package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.appcompat.app.TwilightCalculator$$ExternalSyntheticOutline0;
import androidx.collection.ScatterMapKt;
import com.google.android.material.progressindicator.BaseProgressIndicatorSpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public abstract class DrawingDelegate<S extends BaseProgressIndicatorSpec> {
    static final float WAVE_SMOOTHNESS = 0.48f;
    public final PathMeasure activePathMeasure;
    public final Path cachedActivePath;
    public final Path displayedActivePath;
    public final S spec;
    public final Matrix transform;

    public static class ActiveIndicator {

        @FloatRange(from = 0.0d, to = 1.0d)
        public float amplitudeFraction = 1.0f;

        @ColorInt
        public int color;

        @FloatRange(from = 0.0d, to = 1.0d)
        public float endFraction;

        @Px
        public int gapSize;
        public boolean isDeterminate;

        @FloatRange(from = 0.0d, to = 1.0d)
        public float phaseFraction;
        public float rotationDegree;

        @FloatRange(from = 0.0d, to = 1.0d)
        public float startFraction;
    }

    public class PathPoint {
        public final float[] posVec;
        public final float[] tanVec;
        public final Matrix transform;

        public PathPoint() {
            this.posVec = new float[2];
            this.tanVec = new float[]{1.0f, 0.0f};
            this.transform = new Matrix();
        }

        public PathPoint(float[] fArr, float[] fArr2) {
            float[] fArr3 = new float[2];
            this.posVec = fArr3;
            float[] fArr4 = new float[2];
            this.tanVec = fArr4;
            System.arraycopy(fArr, 0, fArr3, 0, 2);
            System.arraycopy(fArr2, 0, fArr4, 0, 2);
            this.transform = new Matrix();
        }

        public final void moveAcross(float f2) {
            float[] fArr = this.tanVec;
            float fAtan2 = (float) (Math.atan2(fArr[1], fArr[0]) + 1.5707963267948966d);
            float[] fArr2 = this.posVec;
            double d2 = f2;
            double d3 = fAtan2;
            fArr2[0] = (float) ((Math.cos(d3) * d2) + ((double) fArr2[0]));
            fArr2[1] = (float) TwilightCalculator$$ExternalSyntheticOutline0.m(d3, d2, fArr2[1]);
        }

        public final void reset() {
            Arrays.fill(this.posVec, 0.0f);
            float[] fArr = this.tanVec;
            Arrays.fill(fArr, 0.0f);
            fArr[0] = 1.0f;
            this.transform.reset();
        }

        public final void rotate(float f2) {
            Matrix matrix = this.transform;
            matrix.reset();
            matrix.setRotate(f2);
            matrix.mapPoints(this.posVec);
            matrix.mapPoints(this.tanVec);
        }

        public final void scale(float f2) {
            float[] fArr = this.posVec;
            fArr[0] = fArr[0] * 1.0f;
            fArr[1] = fArr[1] * f2;
            float[] fArr2 = this.tanVec;
            fArr2[0] = fArr2[0] * 1.0f;
            fArr2[1] = fArr2[1] * f2;
        }

        public final void translate(float f2) {
            float[] fArr = this.posVec;
            fArr[0] = fArr[0] + f2;
            fArr[1] = fArr[1] + 0.0f;
        }
    }

    public DrawingDelegate(S s2) {
        Path path = new Path();
        this.cachedActivePath = path;
        this.displayedActivePath = new Path();
        this.activePathMeasure = new PathMeasure(path, false);
        this.spec = s2;
        this.transform = new Matrix();
    }

    public static float vectorToCanvasRotation(float[] fArr) {
        return (float) Math.toDegrees(Math.atan2(fArr[1], fArr[0]));
    }

    public abstract void adjustCanvas(@NonNull Canvas canvas, @NonNull Rect rect, @FloatRange(from = -1.0d, to = 1.0d) float f2, boolean z2, boolean z3);

    public abstract void drawStopIndicator(@ColorInt int i2, @IntRange(from = 0, to = ScatterMapKt.Sentinel) int i3, @NonNull Canvas canvas, @NonNull Paint paint);

    public abstract void fillIndicator(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull ActiveIndicator activeIndicator, @IntRange(from = 0, to = ScatterMapKt.Sentinel) int i2);

    public abstract void fillTrack(@NonNull Canvas canvas, @NonNull Paint paint, @FloatRange(from = 0.0d, to = 1.0d) float f2, @FloatRange(from = 0.0d, to = 1.0d) float f3, @ColorInt int i2, @IntRange(from = 0, to = ScatterMapKt.Sentinel) int i3, @Px int i4);

    public abstract int getPreferredHeight();

    public abstract int getPreferredWidth();

    public abstract void invalidateCachedPaths();
}
