package org.maplibre.android.location;

import android.animation.TypeEvaluator;
import com.amazon.geostudiogam.model.AttributeData$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaddingEvaluator.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0013\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lorg/maplibre/android/location/PaddingEvaluator;", "Landroid/animation/TypeEvaluator;", "", "<init>", "()V", "MapLibreAndroid"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PaddingEvaluator implements TypeEvaluator<double[]> {
    public final double[] padding = new double[4];

    @Override // android.animation.TypeEvaluator
    public final double[] evaluate(float f2, double[] dArr, double[] dArr2) {
        double[] startValue = dArr;
        double[] endValue = dArr2;
        Intrinsics.checkNotNullParameter(startValue, "startValue");
        Intrinsics.checkNotNullParameter(endValue, "endValue");
        double d2 = startValue[0];
        double d3 = f2;
        double d4 = ((endValue[0] - d2) * d3) + d2;
        double[] dArr3 = this.padding;
        dArr3[0] = d4;
        double d5 = startValue[1];
        dArr3[1] = AttributeData$$ExternalSyntheticOutline0.m(endValue[1], d5, d3, d5);
        double d6 = startValue[2];
        dArr3[2] = AttributeData$$ExternalSyntheticOutline0.m(endValue[2], d6, d3, d6);
        double d7 = startValue[3];
        dArr3[3] = AttributeData$$ExternalSyntheticOutline0.m(endValue[3], d7, d3, d7);
        return dArr3;
    }
}
