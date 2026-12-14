package androidx.graphics.shapes;

import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Cubic.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u000f"}, d2 = {"Landroidx/graphics/shapes/MutableCubic;", "Landroidx/graphics/shapes/Cubic;", "()V", "interpolate", "", "c1", "c2", "progress", "", ViewProps.TRANSFORM, "f", "Landroidx/graphics/shapes/PointTransformer;", "transformOnePoint", "ix", "", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableCubic extends Cubic {
    public MutableCubic() {
        super(null, 1, null);
    }

    private final void transformOnePoint(PointTransformer f2, int ix) {
        int i2 = ix + 1;
        long jMo10062transformXgqJiTY = f2.mo10062transformXgqJiTY(getPoints()[ix], getPoints()[i2]);
        getPoints()[ix] = Float.intBitsToFloat((int) (jMo10062transformXgqJiTY >> 32));
        getPoints()[i2] = Float.intBitsToFloat((int) (4294967295L & jMo10062transformXgqJiTY));
    }

    public final void interpolate(Cubic c1, Cubic c2, float progress) {
        Intrinsics.checkNotNullParameter(c1, "c1");
        Intrinsics.checkNotNullParameter(c2, "c2");
        for (int i2 = 0; i2 < 8; i2++) {
            getPoints()[i2] = Utils.interpolate(c1.getPoints()[i2], c2.getPoints()[i2], progress);
        }
    }

    public final void transform(PointTransformer f2) {
        Intrinsics.checkNotNullParameter(f2, "f");
        transformOnePoint(f2, 0);
        transformOnePoint(f2, 2);
        transformOnePoint(f2, 4);
        transformOnePoint(f2, 6);
    }
}
