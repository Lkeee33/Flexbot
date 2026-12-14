package androidx.compose.ui.graphics;

import androidx.core.text.util.LocalePreferences;
import com.amazon.mobile.attestation.AttestationMetricValue;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ColorMatrix.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\f\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0086\n¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\tH\u0086\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u000eH\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0017J2\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\t2\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\u0019H\u0082\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010 \u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u001f\u0010\u0017J\u0015\u0010$\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\t¢\u0006\u0004\b\"\u0010#J-\u0010+\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020\t¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b,\u0010#J\u0015\u0010/\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b.\u0010#J\u0015\u00101\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b0\u0010#J\r\u00103\u001a\u00020\u000e¢\u0006\u0004\b2\u0010\u0013J\r\u00105\u001a\u00020\u000e¢\u0006\u0004\b4\u0010\u0013J\u0010\u00107\u001a\u000206HÖ\u0001¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b9\u0010:J\u001a\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b=\u0010>R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010A\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006B"}, d2 = {"Landroidx/compose/ui/graphics/ColorMatrix;", "", "", "values", "constructor-impl", "([F)[F", "", "row", "column", "", "get-impl", "([FII)F", "get", "v", "", "set-impl", "([FIIF)V", "set", "reset-impl", "([F)V", AttestationMetricValue.FLOW_RESET, "src", "set-jHG-Opc", "([F[F)V", "degrees", "Lkotlin/Function2;", "block", "rotateInternal-impl", "([FFLkotlin/jvm/functions/Function2;)V", "rotateInternal", "colorMatrix", "timesAssign-jHG-Opc", "timesAssign", LocalePreferences.FirstDayOfWeek.SATURDAY, "setToSaturation-impl", "([FF)V", "setToSaturation", "redScale", "greenScale", "blueScale", "alphaScale", "setToScale-impl", "([FFFFF)V", "setToScale", "setToRotateRed-impl", "setToRotateRed", "setToRotateGreen-impl", "setToRotateGreen", "setToRotateBlue-impl", "setToRotateBlue", "convertRgbToYuv-impl", "convertRgbToYuv", "convertYuvToRgb-impl", "convertYuvToRgb", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "[F", "getValues", "()[F", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class ColorMatrix {
    private final float[] values;

    private /* synthetic */ ColorMatrix(float[] fArr) {
        this.values = fArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ColorMatrix m6659boximpl(float[] fArr) {
        return new ColorMatrix(fArr);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static float[] m6660constructorimpl(float[] fArr) {
        return fArr;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ float[] m6661constructorimpl$default(float[] fArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            fArr = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        }
        return m6660constructorimpl(fArr);
    }

    /* JADX INFO: renamed from: convertRgbToYuv-impl, reason: not valid java name */
    public static final void m6662convertRgbToYuvimpl(float[] fArr) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        fArr[0] = 0.299f;
        fArr[1] = 0.587f;
        fArr[2] = 0.114f;
        fArr[5] = -0.16874f;
        fArr[6] = -0.33126f;
        fArr[7] = 0.5f;
        fArr[10] = 0.5f;
        fArr[11] = -0.41869f;
        fArr[12] = -0.08131f;
    }

    /* JADX INFO: renamed from: convertYuvToRgb-impl, reason: not valid java name */
    public static final void m6663convertYuvToRgbimpl(float[] fArr) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        fArr[2] = 1.402f;
        fArr[5] = 1.0f;
        fArr[6] = -0.34414f;
        fArr[7] = -0.71414f;
        fArr[10] = 1.0f;
        fArr[11] = 1.772f;
        fArr[12] = 0.0f;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6664equalsimpl(float[] fArr, Object obj) {
        return (obj instanceof ColorMatrix) && Intrinsics.areEqual(fArr, ((ColorMatrix) obj).m6679unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6665equalsimpl0(float[] fArr, float[] fArr2) {
        return Intrinsics.areEqual(fArr, fArr2);
    }

    /* JADX INFO: renamed from: get-impl, reason: not valid java name */
    public static final float m6666getimpl(float[] fArr, int i2, int i3) {
        return fArr[(i2 * 5) + i3];
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6667hashCodeimpl(float[] fArr) {
        return Arrays.hashCode(fArr);
    }

    /* JADX INFO: renamed from: reset-impl, reason: not valid java name */
    public static final void m6668resetimpl(float[] fArr) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
    }

    /* JADX INFO: renamed from: rotateInternal-impl, reason: not valid java name */
    private static final void m6669rotateInternalimpl(float[] fArr, float f2, Function2<? super Float, ? super Float, Unit> function2) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        float f3 = f2 * 0.0027777778f;
        float f4 = 0.25f + f3;
        float fFloor = f4 - ((float) Math.floor(f4 + 0.5f));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f5 = 1.0f - fAbs;
        float fFloor2 = f3 - ((float) Math.floor(0.5f + f3));
        float fAbs2 = Math.abs(fFloor2) * 2.0f;
        float f6 = 1.0f - fAbs2;
        function2.invoke(Float.valueOf(((fFloor * 8.0f) * f5) / (1.25f - (fAbs * f5))), Float.valueOf(((fFloor2 * 8.0f) * f6) / (1.25f - (fAbs2 * f6))));
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m6670setimpl(float[] fArr, int i2, int i3, float f2) {
        fArr[(i2 * 5) + i3] = f2;
    }

    /* JADX INFO: renamed from: set-jHG-Opc, reason: not valid java name */
    public static final void m6671setjHGOpc(float[] fArr, float[] fArr2) {
        if (fArr.length >= 20 && fArr2.length >= 20) {
            fArr[0] = fArr2[0];
            fArr[1] = fArr2[1];
            fArr[2] = fArr2[2];
            fArr[3] = fArr2[3];
            fArr[4] = fArr2[4];
            fArr[5] = fArr2[5];
            fArr[6] = fArr2[6];
            fArr[7] = fArr2[7];
            fArr[8] = fArr2[8];
            fArr[9] = fArr2[9];
            fArr[10] = fArr2[10];
            fArr[11] = fArr2[11];
            fArr[12] = fArr2[12];
            fArr[13] = fArr2[13];
            fArr[14] = fArr2[14];
            fArr[15] = fArr2[15];
            fArr[16] = fArr2[16];
            fArr[17] = fArr2[17];
            fArr[18] = fArr2[18];
            fArr[19] = fArr2[19];
        }
    }

    /* JADX INFO: renamed from: setToRotateBlue-impl, reason: not valid java name */
    public static final void m6672setToRotateBlueimpl(float[] fArr, float f2) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        float f3 = f2 * 0.0027777778f;
        float f4 = 0.25f + f3;
        float fFloor = f4 - ((float) Math.floor(f4 + 0.5f));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f5 = 1.0f - fAbs;
        float f6 = ((fFloor * 8.0f) * f5) / (1.25f - (fAbs * f5));
        float fFloor2 = f3 - ((float) Math.floor(0.5f + f3));
        float fAbs2 = Math.abs(fFloor2) * 2.0f;
        float f7 = 1.0f - fAbs2;
        float f8 = ((fFloor2 * 8.0f) * f7) / (1.25f - (fAbs2 * f7));
        fArr[0] = f6;
        fArr[1] = f8;
        fArr[5] = -f8;
        fArr[6] = f6;
    }

    /* JADX INFO: renamed from: setToRotateGreen-impl, reason: not valid java name */
    public static final void m6673setToRotateGreenimpl(float[] fArr, float f2) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        float f3 = f2 * 0.0027777778f;
        float f4 = 0.25f + f3;
        float fFloor = f4 - ((float) Math.floor(f4 + 0.5f));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f5 = 1.0f - fAbs;
        float f6 = ((fFloor * 8.0f) * f5) / (1.25f - (fAbs * f5));
        float fFloor2 = f3 - ((float) Math.floor(0.5f + f3));
        float fAbs2 = Math.abs(fFloor2) * 2.0f;
        float f7 = 1.0f - fAbs2;
        float f8 = ((fFloor2 * 8.0f) * f7) / (1.25f - (fAbs2 * f7));
        fArr[0] = f6;
        fArr[2] = -f8;
        fArr[10] = f8;
        fArr[12] = f6;
    }

    /* JADX INFO: renamed from: setToRotateRed-impl, reason: not valid java name */
    public static final void m6674setToRotateRedimpl(float[] fArr, float f2) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        float f3 = f2 * 0.0027777778f;
        float f4 = 0.25f + f3;
        float fFloor = f4 - ((float) Math.floor(f4 + 0.5f));
        float fAbs = Math.abs(fFloor) * 2.0f;
        float f5 = 1.0f - fAbs;
        float f6 = ((fFloor * 8.0f) * f5) / (1.25f - (fAbs * f5));
        float fFloor2 = f3 - ((float) Math.floor(0.5f + f3));
        float fAbs2 = Math.abs(fFloor2) * 2.0f;
        float f7 = 1.0f - fAbs2;
        float f8 = ((fFloor2 * 8.0f) * f7) / (1.25f - (fAbs2 * f7));
        fArr[6] = f6;
        fArr[7] = f8;
        fArr[11] = -f8;
        fArr[12] = f6;
    }

    /* JADX INFO: renamed from: setToSaturation-impl, reason: not valid java name */
    public static final void m6675setToSaturationimpl(float[] fArr, float f2) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        float f3 = 1 - f2;
        float f4 = 0.213f * f3;
        float f5 = 0.715f * f3;
        float f6 = f3 * 0.072f;
        fArr[0] = f4 + f2;
        fArr[1] = f5;
        fArr[2] = f6;
        fArr[5] = f4;
        fArr[6] = f5 + f2;
        fArr[7] = f6;
        fArr[10] = f4;
        fArr[11] = f5;
        fArr[12] = f6 + f2;
    }

    /* JADX INFO: renamed from: setToScale-impl, reason: not valid java name */
    public static final void m6676setToScaleimpl(float[] fArr, float f2, float f3, float f4, float f5) {
        if (fArr.length < 20) {
            return;
        }
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        fArr[0] = f2;
        fArr[6] = f3;
        fArr[12] = f4;
        fArr[18] = f5;
    }

    /* JADX INFO: renamed from: timesAssign-jHG-Opc, reason: not valid java name */
    public static final void m6677timesAssignjHGOpc(float[] fArr, float[] fArr2) {
        if (fArr.length < 20) {
            return;
        }
        float f2 = fArr[0];
        float f3 = fArr2[0];
        float f4 = fArr[1];
        float f5 = fArr2[5];
        float f6 = fArr[2];
        float f7 = fArr2[10];
        float f8 = f6 * f7;
        float f9 = fArr[3];
        float f10 = fArr2[15];
        float f11 = f9 * f10;
        float f12 = f11 + f8 + (f4 * f5) + (f2 * f3);
        float f13 = fArr2[1];
        float f14 = fArr2[6];
        float f15 = fArr2[11];
        float f16 = f6 * f15;
        float f17 = fArr2[16];
        float f18 = f9 * f17;
        float f19 = f18 + f16 + (f4 * f14) + (f2 * f13);
        float f20 = fArr2[2];
        float f21 = fArr2[7];
        float f22 = fArr2[12];
        float f23 = f6 * f22;
        float f24 = fArr2[17];
        float f25 = f9 * f24;
        float f26 = f25 + f23 + (f4 * f21) + (f2 * f20);
        float f27 = fArr2[3];
        float f28 = fArr2[8];
        float f29 = fArr2[13];
        float f30 = f6 * f29;
        float f31 = fArr2[18];
        float f32 = f9 * f31;
        float f33 = f32 + f30 + (f4 * f28) + (f2 * f27);
        float f34 = fArr2[4];
        float f35 = fArr2[9];
        float f36 = fArr2[14];
        float f37 = f6 * f36;
        float f38 = fArr2[19];
        float f39 = f9 * f38;
        float f40 = f39 + f37 + (f4 * f35) + (f2 * f34) + fArr[4];
        float f41 = fArr[5];
        float f42 = fArr[6];
        float f43 = fArr[7];
        float f44 = (f43 * f7) + (f42 * f5) + (f41 * f3);
        float f45 = fArr[8];
        float f46 = (f45 * f10) + f44;
        float f47 = (f45 * f17) + (f43 * f15) + (f42 * f14) + (f41 * f13);
        float f48 = (f45 * f24) + (f43 * f22) + (f42 * f21) + (f41 * f20);
        float f49 = (f45 * f31) + (f43 * f29) + (f42 * f28) + (f41 * f27);
        float f50 = f43 * f36;
        float f51 = f45 * f38;
        float f52 = f51 + f50 + (f42 * f35) + (f41 * f34) + fArr[9];
        float f53 = fArr[10];
        float f54 = fArr[11];
        float f55 = fArr[12];
        float f56 = (f55 * f7) + (f54 * f5) + (f53 * f3);
        float f57 = fArr[13];
        float f58 = (f57 * f10) + f56;
        float f59 = (f57 * f17) + (f55 * f15) + (f54 * f14) + (f53 * f13);
        float f60 = (f57 * f24) + (f55 * f22) + (f54 * f21) + (f53 * f20);
        float f61 = (f57 * f31) + (f55 * f29) + (f54 * f28) + (f53 * f27);
        float f62 = f55 * f36;
        float f63 = f57 * f38;
        float f64 = f63 + f62 + (f54 * f35) + (f53 * f34) + fArr[14];
        float f65 = fArr[15];
        float f66 = fArr[16];
        float f67 = (f5 * f66) + (f3 * f65);
        float f68 = fArr[17];
        float f69 = (f7 * f68) + f67;
        float f70 = fArr[18];
        float f71 = (f10 * f70) + f69;
        float f72 = f15 * f68;
        float f73 = f17 * f70;
        float f74 = f73 + f72 + (f14 * f66) + (f13 * f65);
        float f75 = f22 * f68;
        float f76 = f24 * f70;
        float f77 = f76 + f75 + (f21 * f66) + (f20 * f65);
        float f78 = f29 * f68;
        float f79 = f31 * f70;
        float f80 = f79 + f78 + (f28 * f66) + (f27 * f65);
        float f81 = f68 * f36;
        float f82 = f70 * f38;
        float f83 = f82 + f81 + (f66 * f35) + (f65 * f34) + fArr[19];
        fArr[0] = f12;
        fArr[1] = f19;
        fArr[2] = f26;
        fArr[3] = f33;
        fArr[4] = f40;
        fArr[5] = f46;
        fArr[6] = f47;
        fArr[7] = f48;
        fArr[8] = f49;
        fArr[9] = f52;
        fArr[10] = f58;
        fArr[11] = f59;
        fArr[12] = f60;
        fArr[13] = f61;
        fArr[14] = f64;
        fArr[15] = f71;
        fArr[16] = f74;
        fArr[17] = f77;
        fArr[18] = f80;
        fArr[19] = f83;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6678toStringimpl(float[] fArr) {
        return "ColorMatrix(values=" + Arrays.toString(fArr) + ')';
    }

    public boolean equals(Object other) {
        return m6664equalsimpl(this.values, other);
    }

    public final float[] getValues() {
        return this.values;
    }

    public int hashCode() {
        return m6667hashCodeimpl(this.values);
    }

    public String toString() {
        return m6678toStringimpl(this.values);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ float[] m6679unboximpl() {
        return this.values;
    }
}
