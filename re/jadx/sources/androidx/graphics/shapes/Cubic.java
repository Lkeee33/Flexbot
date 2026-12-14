package androidx.graphics.shapes;

import androidx.collection.FloatFloatPair;
import com.amazon.rabbit.android.amxl.onroad.util.weight.WeightUnit;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Cubic.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 ?2\u00020\u0001:\u0001?B7\b\u0010\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004\u0012\n\u0010\u0006\u001a\u00060\u0003j\u0002`\u0004\u0012\n\u0010\u0007\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0002\u0010\bB\u0011\b\u0000\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ!\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020$H\u0000¢\u0006\u0002\b%J\u0011\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\rH\u0086\u0002J\u0011\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(H\u0086\u0002J\u0013\u0010)\u001a\u00020$2\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010+\u001a\u00020(H\u0016J\u0011\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u0000H\u0086\u0002J!\u0010.\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010/\u001a\u00020\rH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b0\u00101J\u0006\u00102\u001a\u00020\u0000J\u001a\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000042\u0006\u0010/\u001a\u00020\rJ\u0011\u00105\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\rH\u0086\u0002J\u0011\u00105\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(H\u0086\u0002J\b\u00106\u001a\u000207H\u0016J\u000e\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u00020:J\u0010\u0010;\u001a\u00020$2\u0006\u0010<\u001a\u00020\rH\u0002J\r\u0010=\u001a\u00020$H\u0000¢\u0006\u0002\b>R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0016\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0018\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000fR\u0011\u0010\u001c\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000fR\u0014\u0010\t\u001a\u00020\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006@"}, d2 = {"Landroidx/graphics/shapes/Cubic;", "", "anchor0", "Landroidx/collection/FloatFloatPair;", "Landroidx/graphics/shapes/Point;", "control0", "control1", "anchor1", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "points", "", "([F)V", "anchor0X", "", "getAnchor0X", "()F", "anchor0Y", "getAnchor0Y", "anchor1X", "getAnchor1X", "anchor1Y", "getAnchor1Y", "control0X", "getControl0X", "control0Y", "getControl0Y", "control1X", "getControl1X", "control1Y", "getControl1Y", "getPoints$graphics_shapes_release", "()[F", "calculateBounds", "", "bounds", "approximate", "", "calculateBounds$graphics_shapes_release", "div", "x", "", "equals", "other", "hashCode", "plus", "o", "pointOnCurve", WeightUnit.TONS, "pointOnCurve-OOQOV4g$graphics_shapes_release", "(F)J", "reverse", "split", "Lkotlin/Pair;", "times", "toString", "", "transformed", "f", "Landroidx/graphics/shapes/PointTransformer;", "zeroIsh", "value", "zeroLength", "zeroLength$graphics_shapes_release", "Companion", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class Cubic {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final float[] points;

    /* JADX INFO: compiled from: Cubic.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0007J(\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0007¨\u0006\r"}, d2 = {"Landroidx/graphics/shapes/Cubic$Companion;", "", "()V", "circularArc", "Landroidx/graphics/shapes/Cubic;", "centerX", "", "centerY", "x0", "y0", "x1", "y1", "straightLine", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Cubic circularArc(float centerX, float centerY, float x0, float y0, float x1, float y1) {
            float f2 = x0 - centerX;
            float f3 = y0 - centerY;
            long jDirectionVector = Utils.directionVector(f2, f3);
            float f4 = x1 - centerX;
            float f5 = y1 - centerY;
            long jDirectionVector2 = Utils.directionVector(f4, f5);
            long jM10074rotate90DnnuFBc = Utils.m10074rotate90DnnuFBc(jDirectionVector);
            long jM10074rotate90DnnuFBc2 = Utils.m10074rotate90DnnuFBc(jDirectionVector2);
            boolean z2 = PointKt.m10048dotProduct5P9i7ZU(jM10074rotate90DnnuFBc, f4, f5) >= 0.0f;
            float fM10049dotProductybeJwSQ = PointKt.m10049dotProductybeJwSQ(jDirectionVector, jDirectionVector2);
            if (fM10049dotProductybeJwSQ > 0.999f) {
                return straightLine(x0, y0, x1, y1);
            }
            float f6 = 1;
            float f7 = f6 - fM10049dotProductybeJwSQ;
            float fSqrt = (((((float) Math.sqrt(2 * f7)) - ((float) Math.sqrt(f6 - (fM10049dotProductybeJwSQ * fM10049dotProductybeJwSQ)))) * ((Utils.distance(f2, f3) * 4.0f) / 3.0f)) / f7) * (z2 ? 1.0f : -1.0f);
            return CubicKt.Cubic(x0, y0, (PointKt.m10053getXDnnuFBc(jM10074rotate90DnnuFBc) * fSqrt) + x0, (PointKt.m10054getYDnnuFBc(jM10074rotate90DnnuFBc) * fSqrt) + y0, x1 - (PointKt.m10053getXDnnuFBc(jM10074rotate90DnnuFBc2) * fSqrt), y1 - (PointKt.m10054getYDnnuFBc(jM10074rotate90DnnuFBc2) * fSqrt), x1, y1);
        }

        @JvmStatic
        public final Cubic straightLine(float x0, float y0, float x1, float y1) {
            return CubicKt.Cubic(x0, y0, Utils.interpolate(x0, x1, 0.33333334f), Utils.interpolate(y0, y1, 0.33333334f), Utils.interpolate(x0, x1, 0.6666667f), Utils.interpolate(y0, y1, 0.6666667f), x1, y1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Cubic() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private Cubic(long j2, long j3, long j4, long j5) {
        this(new float[]{PointKt.m10053getXDnnuFBc(j2), PointKt.m10054getYDnnuFBc(j2), PointKt.m10053getXDnnuFBc(j3), PointKt.m10054getYDnnuFBc(j3), PointKt.m10053getXDnnuFBc(j4), PointKt.m10054getYDnnuFBc(j4), PointKt.m10053getXDnnuFBc(j5), PointKt.m10054getYDnnuFBc(j5)});
    }

    public /* synthetic */ Cubic(long j2, long j3, long j4, long j5, DefaultConstructorMarker defaultConstructorMarker) {
        this(j2, j3, j4, j5);
    }

    public Cubic(float[] points) {
        Intrinsics.checkNotNullParameter(points, "points");
        this.points = points;
        if (points.length != 8) {
            throw new IllegalArgumentException("Points array size should be 8");
        }
    }

    public /* synthetic */ Cubic(float[] fArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new float[8] : fArr);
    }

    public static /* synthetic */ void calculateBounds$graphics_shapes_release$default(Cubic cubic, float[] fArr, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: calculateBounds");
        }
        if ((i2 & 1) != 0) {
            fArr = new float[4];
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        cubic.calculateBounds$graphics_shapes_release(fArr, z2);
    }

    @JvmStatic
    public static final Cubic circularArc(float f2, float f3, float f4, float f5, float f6, float f7) {
        return INSTANCE.circularArc(f2, f3, f4, f5, f6, f7);
    }

    @JvmStatic
    public static final Cubic straightLine(float f2, float f3, float f4, float f5) {
        return INSTANCE.straightLine(f2, f3, f4, f5);
    }

    private final boolean zeroIsh(float value) {
        return Math.abs(value) < 1.0E-4f;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x01cb A[PHI: r0 r7
      0x01cb: PHI (r0v2 float) = (r0v1 float), (r0v3 float) binds: [B:85:0x021a, B:62:0x01c9] A[DONT_GENERATE, DONT_INLINE]
      0x01cb: PHI (r7v14 float) = (r7v10 float), (r7v16 float) binds: [B:85:0x021a, B:62:0x01c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:64:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x021d A[PHI: r9 r13
      0x021d: PHI (r9v5 float) = (r9v2 float), (r9v3 float), (r9v3 float), (r9v2 float), (r9v2 float), (r9v2 float) binds: [B:65:0x01d4, B:77:0x0203, B:79:0x0207, B:51:0x01a8, B:54:0x01b2, B:56:0x01b6] A[DONT_GENERATE, DONT_INLINE]
      0x021d: PHI (r13v13 float) = (r13v9 float), (r13v10 float), (r13v10 float), (r13v9 float), (r13v9 float), (r13v9 float) binds: [B:65:0x01d4, B:77:0x0203, B:79:0x0207, B:51:0x01a8, B:54:0x01b2, B:56:0x01b6] A[DONT_GENERATE, DONT_INLINE]] */
    public final void calculateBounds$graphics_shapes_release(float[] bounds, boolean approximate) {
        char c2;
        char c3;
        char c4;
        float f2;
        float anchor1Y;
        float control1Y;
        float control0Y;
        float f3;
        float fSqrt;
        float fSqrt2;
        float fM10054getYDnnuFBc;
        float f4;
        float fM10054getYDnnuFBc2;
        float f5;
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        if (zeroLength$graphics_shapes_release()) {
            bounds[0] = getAnchor0X();
            bounds[1] = getAnchor0Y();
            bounds[2] = getAnchor0X();
            bounds[3] = getAnchor0Y();
            return;
        }
        float fMin = Math.min(getAnchor0X(), getAnchor1X());
        float fMin2 = Math.min(getAnchor0Y(), getAnchor1Y());
        float fMax = Math.max(getAnchor0X(), getAnchor1X());
        float fMax2 = Math.max(getAnchor0Y(), getAnchor1Y());
        if (approximate) {
            bounds[0] = Math.min(fMin, Math.min(getControl0X(), getControl1X()));
            bounds[1] = Math.min(fMin2, Math.min(getControl0Y(), getControl1Y()));
            bounds[2] = Math.max(fMax, Math.max(getControl0X(), getControl1X()));
            bounds[3] = Math.max(fMax2, Math.max(getControl0Y(), getControl1Y()));
            return;
        }
        float f6 = 3;
        float anchor1X = getAnchor1X() + (((getControl0X() * f6) + (-getAnchor0X())) - (getControl1X() * f6));
        float f7 = 2;
        float f8 = 4;
        float control1X = (getControl1X() * f7) + ((getAnchor0X() * f7) - (getControl0X() * f8));
        float control0X = getControl0X() + (-getAnchor0X());
        if (!zeroIsh(anchor1X)) {
            float f9 = (control1X * control1X) - ((f8 * anchor1X) * control0X);
            if (f9 >= 0.0f) {
                float f10 = -control1X;
                c2 = 0;
                c3 = 3;
                double d2 = f9;
                c4 = 2;
                f2 = fMin2;
                float f11 = anchor1X * f7;
                float fSqrt3 = (((float) Math.sqrt(d2)) + f10) / f11;
                if (0.0f <= fSqrt3 && fSqrt3 <= 1.0f) {
                    float fM10053getXDnnuFBc = PointKt.m10053getXDnnuFBc(m10041pointOnCurveOOQOV4g$graphics_shapes_release(fSqrt3));
                    if (fM10053getXDnnuFBc < fMin) {
                        fMin = fM10053getXDnnuFBc;
                    }
                    if (fM10053getXDnnuFBc > fMax) {
                        fMax = fM10053getXDnnuFBc;
                    }
                }
                float fSqrt4 = (f10 - ((float) Math.sqrt(d2))) / f11;
                if (0.0f <= fSqrt4 && fSqrt4 <= 1.0f) {
                    float fM10053getXDnnuFBc2 = PointKt.m10053getXDnnuFBc(m10041pointOnCurveOOQOV4g$graphics_shapes_release(fSqrt4));
                    if (fM10053getXDnnuFBc2 < fMin) {
                        fMin = fM10053getXDnnuFBc2;
                    }
                    if (fM10053getXDnnuFBc2 > fMax) {
                        fMax = fM10053getXDnnuFBc2;
                    }
                }
            }
            anchor1Y = getAnchor1Y() + (((getControl0Y() * f6) + (-getAnchor0Y())) - (getControl1Y() * f6));
            control1Y = (getControl1Y() * f7) + ((getAnchor0Y() * f7) - (getControl0Y() * f8));
            control0Y = getControl0Y() + (-getAnchor0Y());
            if (zeroIsh(anchor1Y)) {
                f3 = (control1Y * control1Y) - ((f8 * anchor1Y) * control0Y);
                if (f3 >= 0.0f) {
                    float f12 = -control1Y;
                    double d3 = f3;
                    float f13 = f7 * anchor1Y;
                    fSqrt = (((float) Math.sqrt(d3)) + f12) / f13;
                    if (0.0f <= fSqrt && fSqrt <= 1.0f) {
                        fM10054getYDnnuFBc2 = PointKt.m10054getYDnnuFBc(m10041pointOnCurveOOQOV4g$graphics_shapes_release(fSqrt));
                        if (fM10054getYDnnuFBc2 < f2) {
                            f2 = fM10054getYDnnuFBc2;
                        }
                        if (fM10054getYDnnuFBc2 > fMax2) {
                            fMax2 = fM10054getYDnnuFBc2;
                        }
                    }
                    fSqrt2 = (f12 - ((float) Math.sqrt(d3))) / f13;
                    if (0.0f <= fSqrt2 || fSqrt2 > 1.0f) {
                        f4 = f2;
                    } else {
                        fM10054getYDnnuFBc = PointKt.m10054getYDnnuFBc(m10041pointOnCurveOOQOV4g$graphics_shapes_release(fSqrt2));
                        f4 = fM10054getYDnnuFBc < f2 ? fM10054getYDnnuFBc : f2;
                        if (fM10054getYDnnuFBc > fMax2) {
                            fMax2 = fM10054getYDnnuFBc;
                        }
                    }
                } else {
                    f4 = f2;
                }
            } else if (control1Y == 0.0f) {
                f4 = f2;
            } else {
                f5 = (f7 * control0Y) / ((-2) * control1Y);
                if (0.0f <= f5 || f5 > 1.0f) {
                    f4 = f2;
                } else {
                    fM10054getYDnnuFBc = PointKt.m10054getYDnnuFBc(m10041pointOnCurveOOQOV4g$graphics_shapes_release(f5));
                    f4 = fM10054getYDnnuFBc < f2 ? fM10054getYDnnuFBc : f2;
                    if (fM10054getYDnnuFBc > fMax2) {
                        fMax2 = fM10054getYDnnuFBc;
                    }
                }
            }
            bounds[c2] = fMin;
            bounds[1] = f4;
            bounds[c4] = fMax;
            bounds[c3] = fMax2;
        }
        if (control1X != 0.0f) {
            float f14 = (control0X * f7) / ((-2) * control1X);
            if (0.0f <= f14 && f14 <= 1.0f) {
                float fM10053getXDnnuFBc3 = PointKt.m10053getXDnnuFBc(m10041pointOnCurveOOQOV4g$graphics_shapes_release(f14));
                if (fM10053getXDnnuFBc3 < fMin) {
                    fMin = fM10053getXDnnuFBc3;
                }
                if (fM10053getXDnnuFBc3 > fMax) {
                    fMax = fM10053getXDnnuFBc3;
                }
            }
        }
        c2 = 0;
        c3 = 3;
        c4 = 2;
        f2 = fMin2;
        anchor1Y = getAnchor1Y() + (((getControl0Y() * f6) + (-getAnchor0Y())) - (getControl1Y() * f6));
        control1Y = (getControl1Y() * f7) + ((getAnchor0Y() * f7) - (getControl0Y() * f8));
        control0Y = getControl0Y() + (-getAnchor0Y());
        if (zeroIsh(anchor1Y)) {
            f3 = (control1Y * control1Y) - ((f8 * anchor1Y) * control0Y);
            if (f3 >= 0.0f) {
                float f15 = -control1Y;
                double d4 = f3;
                float f16 = f7 * anchor1Y;
                fSqrt = (((float) Math.sqrt(d4)) + f15) / f16;
                if (0.0f <= fSqrt) {
                    fM10054getYDnnuFBc2 = PointKt.m10054getYDnnuFBc(m10041pointOnCurveOOQOV4g$graphics_shapes_release(fSqrt));
                    if (fM10054getYDnnuFBc2 < f2) {
                        f2 = fM10054getYDnnuFBc2;
                    }
                    if (fM10054getYDnnuFBc2 > fMax2) {
                        fMax2 = fM10054getYDnnuFBc2;
                    }
                }
                fSqrt2 = (f15 - ((float) Math.sqrt(d4))) / f16;
                if (0.0f <= fSqrt2) {
                    f4 = f2;
                } else {
                    f4 = f2;
                }
            } else {
                f4 = f2;
            }
        } else if (control1Y == 0.0f) {
            f4 = f2;
        } else {
            f5 = (f7 * control0Y) / ((-2) * control1Y);
            if (0.0f <= f5) {
                f4 = f2;
            } else {
                f4 = f2;
            }
        }
        bounds[c2] = fMin;
        bounds[1] = f4;
        bounds[c4] = fMax;
        bounds[c3] = fMax2;
    }

    public final Cubic div(float x2) {
        return times(1.0f / x2);
    }

    public final Cubic div(int x2) {
        return div(x2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof Cubic) {
            return Arrays.equals(this.points, ((Cubic) other).points);
        }
        return false;
    }

    public final float getAnchor0X() {
        return this.points[0];
    }

    public final float getAnchor0Y() {
        return this.points[1];
    }

    public final float getAnchor1X() {
        return this.points[6];
    }

    public final float getAnchor1Y() {
        return this.points[7];
    }

    public final float getControl0X() {
        return this.points[2];
    }

    public final float getControl0Y() {
        return this.points[3];
    }

    public final float getControl1X() {
        return this.points[4];
    }

    public final float getControl1Y() {
        return this.points[5];
    }

    /* JADX INFO: renamed from: getPoints$graphics_shapes_release, reason: from getter */
    public final float[] getPoints() {
        return this.points;
    }

    public int hashCode() {
        return Arrays.hashCode(this.points);
    }

    public final Cubic plus(Cubic o2) {
        Intrinsics.checkNotNullParameter(o2, "o");
        float[] fArr = new float[8];
        for (int i2 = 0; i2 < 8; i2++) {
            fArr[i2] = this.points[i2] + o2.points[i2];
        }
        return new Cubic(fArr);
    }

    /* JADX INFO: renamed from: pointOnCurve-OOQOV4g$graphics_shapes_release, reason: not valid java name */
    public final long m10041pointOnCurveOOQOV4g$graphics_shapes_release(float t2) {
        float f2 = 1 - t2;
        float f3 = f2 * f2 * f2;
        float f4 = 3 * t2;
        float f5 = f4 * f2 * f2;
        float f6 = f4 * t2 * f2;
        float f7 = t2 * t2 * t2;
        return FloatFloatPair.m190constructorimpl((getAnchor1X() * f7) + (getControl1X() * f6) + (getControl0X() * f5) + (getAnchor0X() * f3), (getAnchor1Y() * f7) + (getControl1Y() * f6) + (getControl0Y() * f5) + (getAnchor0Y() * f3));
    }

    public final Cubic reverse() {
        return CubicKt.Cubic(getAnchor1X(), getAnchor1Y(), getControl1X(), getControl1Y(), getControl0X(), getControl0Y(), getAnchor0X(), getAnchor0Y());
    }

    public final Pair<Cubic, Cubic> split(float t2) {
        float f2 = 1 - t2;
        long jM10041pointOnCurveOOQOV4g$graphics_shapes_release = m10041pointOnCurveOOQOV4g$graphics_shapes_release(t2);
        float f3 = f2 * f2;
        float f4 = 2 * f2 * t2;
        float f5 = t2 * t2;
        return TuplesKt.to(CubicKt.Cubic(getAnchor0X(), getAnchor0Y(), (getAnchor0X() * f2) + (getControl0X() * t2), (getAnchor0Y() * f2) + (getControl0Y() * t2), (getControl1X() * f5) + (getControl0X() * f4) + (getAnchor0X() * f3), (getControl1Y() * f5) + (getControl0Y() * f4) + (getAnchor0Y() * f3), PointKt.m10053getXDnnuFBc(jM10041pointOnCurveOOQOV4g$graphics_shapes_release), PointKt.m10054getYDnnuFBc(jM10041pointOnCurveOOQOV4g$graphics_shapes_release)), CubicKt.Cubic(PointKt.m10053getXDnnuFBc(jM10041pointOnCurveOOQOV4g$graphics_shapes_release), PointKt.m10054getYDnnuFBc(jM10041pointOnCurveOOQOV4g$graphics_shapes_release), (getAnchor1X() * f5) + (getControl1X() * f4) + (getControl0X() * f3), (getAnchor1Y() * f5) + (getControl1Y() * f4) + (getControl0Y() * f3), (getAnchor1X() * t2) + (getControl1X() * f2), (getAnchor1Y() * t2) + (getControl1Y() * f2), getAnchor1X(), getAnchor1Y()));
    }

    public final Cubic times(float x2) {
        float[] fArr = new float[8];
        for (int i2 = 0; i2 < 8; i2++) {
            fArr[i2] = this.points[i2] * x2;
        }
        return new Cubic(fArr);
    }

    public final Cubic times(int x2) {
        return times(x2);
    }

    public String toString() {
        return "anchor0: (" + getAnchor0X() + ", " + getAnchor0Y() + ") control0: (" + getControl0X() + ", " + getControl0Y() + "), control1: (" + getControl1X() + ", " + getControl1Y() + "), anchor1: (" + getAnchor1X() + ", " + getAnchor1Y() + ')';
    }

    public final Cubic transformed(PointTransformer f2) {
        Intrinsics.checkNotNullParameter(f2, "f");
        MutableCubic mutableCubic = new MutableCubic();
        ArraysKt___ArraysJvmKt.copyInto$default(this.points, mutableCubic.getPoints(), 0, 0, 0, 14, (Object) null);
        mutableCubic.transform(f2);
        return mutableCubic;
    }

    public final boolean zeroLength$graphics_shapes_release() {
        return Math.abs(getAnchor0X() - getAnchor1X()) < 1.0E-4f && Math.abs(getAnchor0Y() - getAnchor1Y()) < 1.0E-4f;
    }
}
