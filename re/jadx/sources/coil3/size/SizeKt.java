package coil3.size;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class SizeKt {
    public static final Size Size(int i2, int i3) {
        return new Size(Dimension.Pixels.m10593boximpl(DimensionKt.Dimension(i2)), Dimension.Pixels.m10593boximpl(DimensionKt.Dimension(i3)));
    }

    public static final Size Size(int i2, Dimension dimension) {
        return new Size(Dimension.Pixels.m10593boximpl(DimensionKt.Dimension(i2)), dimension);
    }

    public static final Size Size(Dimension dimension, int i2) {
        return new Size(dimension, Dimension.Pixels.m10593boximpl(DimensionKt.Dimension(i2)));
    }

    public static final boolean isOriginal(Size size) {
        return Intrinsics.areEqual(size, Size.ORIGINAL);
    }
}
