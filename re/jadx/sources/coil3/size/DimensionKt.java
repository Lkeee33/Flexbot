package coil3.size;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Dimension.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class DimensionKt {
    public static final int Dimension(int i2) {
        return Dimension.Pixels.m10594constructorimpl(i2);
    }

    public static final int pxOrElse(Dimension dimension, Function0<Integer> function0) {
        return dimension instanceof Dimension.Pixels ? ((Dimension.Pixels) dimension).px : function0.invoke().intValue();
    }
}
