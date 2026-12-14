package qrcode.shape;

import kotlin.Metadata;
import kotlin.math.MathKt__MathJVMKt;

/* JADX INFO: compiled from: CircleShapeFunction.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lqrcode/shape/CircleShapeFunction;", "Lqrcode/shape/RoundSquaresShapeFunction;", "Companion", "qrcode-kotlin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class CircleShapeFunction extends RoundSquaresShapeFunction {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);

    /* JADX INFO: compiled from: CircleShapeFunction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lqrcode/shape/CircleShapeFunction$Companion;", "", "<init>", "()V", "qrcode-kotlin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleShapeFunction() {
        super(25, MathKt__MathJVMKt.roundToInt(((double) 25) * 0.05d));
        INSTANCE.getClass();
    }
}
