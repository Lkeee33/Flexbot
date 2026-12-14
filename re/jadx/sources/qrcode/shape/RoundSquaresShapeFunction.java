package qrcode.shape;

import android.graphics.Paint;
import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import qrcode.render.QRCodeGraphics;
import qrcode.render.graphics.BitmapGraphics;

/* JADX INFO: compiled from: RoundSquaresShapeFunction.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lqrcode/shape/RoundSquaresShapeFunction;", "Lqrcode/shape/DefaultShapeFunction;", "Companion", "qrcode-kotlin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class RoundSquaresShapeFunction extends DefaultShapeFunction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final int radius;

    /* JADX INFO: compiled from: RoundSquaresShapeFunction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqrcode/shape/RoundSquaresShapeFunction$Companion;", "", "<init>", "()V", "qrcode-kotlin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RoundSquaresShapeFunction() {
        INSTANCE.getClass();
        double d2 = 25;
        this(MathKt__MathJVMKt.roundToInt(d2 / 1.75d), MathKt__MathJVMKt.roundToInt(d2 * 0.05d));
    }

    public RoundSquaresShapeFunction(int i2, int i3) {
        super(i3);
        this.radius = i2;
    }

    @Override // qrcode.shape.DefaultShapeFunction
    public final void drawRect(int i2, int i3, int i4, int i5, int i6, double d2, QRCodeGraphics canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        BitmapGraphics bitmapGraphics = (BitmapGraphics) canvas.useCanvas();
        bitmapGraphics.getClass();
        float f2 = this.radius;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(d2 / 2.0d);
        int i7 = i2 + iRoundToInt;
        int i8 = i3 + iRoundToInt;
        int i9 = iRoundToInt * 2;
        bitmapGraphics.canvas.drawRoundRect(new RectF(i7, i8, i7 + (i4 - i9), i8 + (i5 - i9)), f2, f2, bitmapGraphics.paintFromCache(i6, Paint.Style.STROKE, d2));
    }

    @Override // qrcode.shape.DefaultShapeFunction
    public final void fillRect(int i2, int i3, int i4, int i5, int i6, QRCodeGraphics canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        BitmapGraphics bitmapGraphics = (BitmapGraphics) canvas.useCanvas();
        bitmapGraphics.getClass();
        float f2 = this.radius;
        bitmapGraphics.canvas.drawRoundRect(new RectF(i2, i3, i2 + i4, i3 + i5), f2, f2, BitmapGraphics.paintFromCache$default(bitmapGraphics, i6, null, 0.0d, 6, null));
    }
}
