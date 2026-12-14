package org.jetbrains.kotlinx.multik.ndarray.complex;

import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import com.amazon.geostudiogam.model.AttributeSummary$$ExternalSyntheticOutline0;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplexFloat.kt */
/* JADX INFO: loaded from: classes21.dex */
@JvmInline
public final class ComplexFloat implements Complex {
    public static final Companion Companion = new Companion(0);
    public final long number;

    /* JADX INFO: compiled from: ComplexFloat.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lorg/jetbrains/kotlinx/multik/ndarray/complex/ComplexFloat$Companion;", "", "<init>", "()V", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public /* synthetic */ ComplexFloat(long j2) {
        this.number = j2;
    }

    /* JADX INFO: renamed from: abs-impl, reason: not valid java name */
    public static final float m23123absimpl(long j2) {
        return (float) Math.hypot(m23145getReimpl(j2), m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: angle-impl, reason: not valid java name */
    public static final float m23124angleimpl(long j2) {
        return (float) Math.atan2(m23144getImimpl(j2), m23145getReimpl(j2));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ComplexFloat m23125boximpl(long j2) {
        return new ComplexFloat(j2);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m23126component1impl(long j2) {
        return m23145getReimpl(j2);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m23127component2impl(long j2) {
        return m23144getImimpl(j2);
    }

    /* JADX INFO: renamed from: conjugate-okjynrY, reason: not valid java name */
    public static final long m23128conjugateokjynrY(long j2) {
        return m23129constructorimpl(m23145getReimpl(j2), -m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m23129constructorimpl(float f2, float f3) {
        Complex.Companion.getClass();
        return m23130constructorimpl((((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static long m23130constructorimpl(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m23131constructorimpl(Number re) {
        Intrinsics.checkNotNullParameter(re, "re");
        return m23129constructorimpl(re.floatValue(), 0.0f);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m23132constructorimpl(Number re, Number im) {
        Intrinsics.checkNotNullParameter(re, "re");
        Intrinsics.checkNotNullParameter(im, "im");
        return m23129constructorimpl(re.floatValue(), im.floatValue());
    }

    /* JADX INFO: renamed from: div-2W_mZXY, reason: not valid java name */
    public static final long m23133div2W_mZXY(long j2, byte b2) {
        float f2 = b2;
        return m23129constructorimpl(m23145getReimpl(j2) / f2, m23144getImimpl(j2) / f2);
    }

    /* JADX INFO: renamed from: div-2W_mZXY, reason: not valid java name */
    public static final long m23134div2W_mZXY(long j2, float f2) {
        return m23129constructorimpl(m23145getReimpl(j2) / f2, m23144getImimpl(j2) / f2);
    }

    /* JADX INFO: renamed from: div-2W_mZXY, reason: not valid java name */
    public static final long m23135div2W_mZXY(long j2, int i2) {
        float f2 = i2;
        return m23129constructorimpl(m23145getReimpl(j2) / f2, m23144getImimpl(j2) / f2);
    }

    /* JADX INFO: renamed from: div-2W_mZXY, reason: not valid java name */
    public static final long m23136div2W_mZXY(long j2, long j3) {
        float f2 = j3;
        return m23129constructorimpl(m23145getReimpl(j2) / f2, m23144getImimpl(j2) / f2);
    }

    /* JADX INFO: renamed from: div-2W_mZXY, reason: not valid java name */
    public static final long m23137div2W_mZXY(long j2, short s2) {
        float f2 = s2;
        return m23129constructorimpl(m23145getReimpl(j2) / f2, m23144getImimpl(j2) / f2);
    }

    /* JADX INFO: renamed from: div-fnP64b4, reason: not valid java name */
    public static final long m23138divfnP64b4(long j2, long j3) {
        if (Math.abs(m23145getReimpl(j3)) > Math.abs(m23144getImimpl(j3))) {
            float fM23144getImimpl = m23144getImimpl(j3) / m23145getReimpl(j3);
            float fM23144getImimpl2 = (m23144getImimpl(j3) * fM23144getImimpl) + m23145getReimpl(j3);
            if (Float.isNaN(fM23144getImimpl2) || fM23144getImimpl2 == 0.0f) {
                throw new ArithmeticException("Division by zero or infinity");
            }
            return m23129constructorimpl(((m23144getImimpl(j2) * fM23144getImimpl) + m23145getReimpl(j2)) / fM23144getImimpl2, (m23144getImimpl(j2) - (m23145getReimpl(j2) * fM23144getImimpl)) / fM23144getImimpl2);
        }
        if (m23144getImimpl(j3) == 0.0f) {
            throw new ArithmeticException("Division by zero");
        }
        float fM23145getReimpl = m23145getReimpl(j3) / m23144getImimpl(j3);
        float fM23145getReimpl2 = (m23145getReimpl(j3) * fM23145getReimpl) + m23144getImimpl(j3);
        if (Float.isNaN(fM23145getReimpl2) || fM23145getReimpl2 == 0.0f) {
            throw new ArithmeticException("Division by zero or infinity");
        }
        return m23129constructorimpl((m23144getImimpl(j2) + (m23145getReimpl(j2) * fM23145getReimpl)) / fM23145getReimpl2, ((m23144getImimpl(j2) * fM23145getReimpl) - m23145getReimpl(j2)) / fM23145getReimpl2);
    }

    /* JADX INFO: renamed from: div-impl, reason: not valid java name */
    public static final ComplexDouble m23139divimpl(long j2, double d2) {
        return ComplexDouble_jvmKt.ComplexDouble(((double) m23145getReimpl(j2)) / d2, ((double) m23144getImimpl(j2)) / d2);
    }

    /* JADX INFO: renamed from: div-impl, reason: not valid java name */
    public static final ComplexDouble m23140divimpl(long j2, ComplexDouble other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (Math.abs(other.getRe()) <= Math.abs(other.getIm())) {
            if (other.getIm() == 0.0d) {
                throw new ArithmeticException("Division by zero");
            }
            double re = other.getRe() / other.getIm();
            double re2 = (other.getRe() * re) + other.getIm();
            if (Double.isNaN(re2) || re2 == 0.0d) {
                throw new ArithmeticException("Division by zero or infinity");
            }
            return ComplexDouble_jvmKt.ComplexDouble(((((double) m23145getReimpl(j2)) * re) + ((double) m23144getImimpl(j2))) / re2, ((((double) m23144getImimpl(j2)) * re) - ((double) m23145getReimpl(j2))) / re2);
        }
        double im = other.getIm() / other.getRe();
        double im2 = (other.getIm() * im) + other.getRe();
        if (Double.isNaN(im2) || im2 == 0.0d) {
            throw new ArithmeticException("Division by zero or infinity");
        }
        return ComplexDouble_jvmKt.ComplexDouble(AttributeSummary$$ExternalSyntheticOutline0.m(m23144getImimpl(j2), im, m23145getReimpl(j2), im2), CanvasKt$$ExternalSyntheticOutline0.m(m23145getReimpl(j2), im, m23144getImimpl(j2), im2));
    }

    /* JADX INFO: renamed from: eq-tRyw6i8$multik_core, reason: not valid java name */
    public static final boolean m23141eqtRyw6i8$multik_core(long j2, long j3) {
        if (j2 == j3) {
            return true;
        }
        return m23145getReimpl(j2) == m23145getReimpl(j3) && m23144getImimpl(j2) == m23144getImimpl(j3);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m23142equalsimpl(long j2, Object obj) {
        return (obj instanceof ComplexFloat) && j2 == ((ComplexFloat) obj).number;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m23143equalsimpl0(long j2, long j3) {
        return j2 == j3;
    }

    /* JADX INFO: renamed from: getIm-impl, reason: not valid java name */
    public static final float m23144getImimpl(long j2) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) j2);
    }

    /* JADX INFO: renamed from: getRe-impl, reason: not valid java name */
    public static final float m23145getReimpl(long j2) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j2 >> 32));
    }

    /* JADX INFO: renamed from: hash-impl$multik_core, reason: not valid java name */
    public static final int m23146hashimpl$multik_core(long j2) {
        return Long.hashCode(j2) * 31;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m23147hashCodeimpl(long j2) {
        return Long.hashCode(j2);
    }

    /* JADX INFO: renamed from: minus-2W_mZXY, reason: not valid java name */
    public static final long m23148minus2W_mZXY(long j2, byte b2) {
        return m23129constructorimpl(m23145getReimpl(j2) - b2, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: minus-2W_mZXY, reason: not valid java name */
    public static final long m23149minus2W_mZXY(long j2, float f2) {
        return m23129constructorimpl(m23145getReimpl(j2) - f2, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: minus-2W_mZXY, reason: not valid java name */
    public static final long m23150minus2W_mZXY(long j2, int i2) {
        return m23129constructorimpl(m23145getReimpl(j2) - i2, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: minus-2W_mZXY, reason: not valid java name */
    public static final long m23151minus2W_mZXY(long j2, long j3) {
        return m23129constructorimpl(m23145getReimpl(j2) - j3, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: minus-2W_mZXY, reason: not valid java name */
    public static final long m23152minus2W_mZXY(long j2, short s2) {
        return m23129constructorimpl(m23145getReimpl(j2) - s2, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: minus-fnP64b4, reason: not valid java name */
    public static final long m23153minusfnP64b4(long j2, long j3) {
        return m23129constructorimpl(m23145getReimpl(j2) - m23145getReimpl(j3), m23144getImimpl(j2) - m23144getImimpl(j3));
    }

    /* JADX INFO: renamed from: minus-impl, reason: not valid java name */
    public static final ComplexDouble m23154minusimpl(long j2, double d2) {
        return ComplexDouble_jvmKt.ComplexDouble(((double) m23145getReimpl(j2)) - d2, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: minus-impl, reason: not valid java name */
    public static final ComplexDouble m23155minusimpl(long j2, ComplexDouble other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return ComplexDouble_jvmKt.ComplexDouble(((double) m23145getReimpl(j2)) - other.getRe(), ((double) m23144getImimpl(j2)) - other.getIm());
    }

    /* JADX INFO: renamed from: plus-2W_mZXY, reason: not valid java name */
    public static final long m23156plus2W_mZXY(long j2, byte b2) {
        return m23129constructorimpl(m23145getReimpl(j2) + b2, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: plus-2W_mZXY, reason: not valid java name */
    public static final long m23157plus2W_mZXY(long j2, float f2) {
        return m23129constructorimpl(m23145getReimpl(j2) + f2, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: plus-2W_mZXY, reason: not valid java name */
    public static final long m23158plus2W_mZXY(long j2, int i2) {
        return m23129constructorimpl(m23145getReimpl(j2) + i2, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: plus-2W_mZXY, reason: not valid java name */
    public static final long m23159plus2W_mZXY(long j2, long j3) {
        return m23129constructorimpl(m23145getReimpl(j2) + j3, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: plus-2W_mZXY, reason: not valid java name */
    public static final long m23160plus2W_mZXY(long j2, short s2) {
        return m23129constructorimpl(m23145getReimpl(j2) + s2, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: plus-fnP64b4, reason: not valid java name */
    public static final long m23161plusfnP64b4(long j2, long j3) {
        return m23129constructorimpl(m23145getReimpl(j3) + m23145getReimpl(j2), m23144getImimpl(j3) + m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: plus-impl, reason: not valid java name */
    public static final ComplexDouble m23162plusimpl(long j2, double d2) {
        return ComplexDouble_jvmKt.ComplexDouble(((double) m23145getReimpl(j2)) + d2, m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: plus-impl, reason: not valid java name */
    public static final ComplexDouble m23163plusimpl(long j2, ComplexDouble other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return ComplexDouble_jvmKt.ComplexDouble(other.getRe() + ((double) m23145getReimpl(j2)), other.getIm() + ((double) m23144getImimpl(j2)));
    }

    /* JADX INFO: renamed from: times-2W_mZXY, reason: not valid java name */
    public static final long m23164times2W_mZXY(long j2, byte b2) {
        float f2 = b2;
        return m23129constructorimpl(m23145getReimpl(j2) * f2, m23144getImimpl(j2) * f2);
    }

    /* JADX INFO: renamed from: times-2W_mZXY, reason: not valid java name */
    public static final long m23165times2W_mZXY(long j2, float f2) {
        return m23129constructorimpl(m23145getReimpl(j2) * f2, m23144getImimpl(j2) * f2);
    }

    /* JADX INFO: renamed from: times-2W_mZXY, reason: not valid java name */
    public static final long m23166times2W_mZXY(long j2, int i2) {
        float f2 = i2;
        return m23129constructorimpl(m23145getReimpl(j2) * f2, m23144getImimpl(j2) * f2);
    }

    /* JADX INFO: renamed from: times-2W_mZXY, reason: not valid java name */
    public static final long m23167times2W_mZXY(long j2, long j3) {
        float f2 = j3;
        return m23129constructorimpl(m23145getReimpl(j2) * f2, m23144getImimpl(j2) * f2);
    }

    /* JADX INFO: renamed from: times-2W_mZXY, reason: not valid java name */
    public static final long m23168times2W_mZXY(long j2, short s2) {
        float f2 = s2;
        return m23129constructorimpl(m23145getReimpl(j2) * f2, m23144getImimpl(j2) * f2);
    }

    /* JADX INFO: renamed from: times-fnP64b4, reason: not valid java name */
    public static final long m23169timesfnP64b4(long j2, long j3) {
        return m23129constructorimpl((m23145getReimpl(j3) * m23145getReimpl(j2)) - (m23144getImimpl(j3) * m23144getImimpl(j2)), (m23144getImimpl(j2) * m23145getReimpl(j3)) + (m23144getImimpl(j3) * m23145getReimpl(j2)));
    }

    /* JADX INFO: renamed from: times-impl, reason: not valid java name */
    public static final ComplexDouble m23170timesimpl(long j2, double d2) {
        return ComplexDouble_jvmKt.ComplexDouble(((double) m23145getReimpl(j2)) * d2, ((double) m23144getImimpl(j2)) * d2);
    }

    /* JADX INFO: renamed from: times-impl, reason: not valid java name */
    public static final ComplexDouble m23171timesimpl(long j2, ComplexDouble other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return ComplexDouble_jvmKt.ComplexDouble((other.getRe() * ((double) m23145getReimpl(j2))) - (other.getIm() * ((double) m23144getImimpl(j2))), (other.getRe() * ((double) m23144getImimpl(j2))) + (other.getIm() * ((double) m23145getReimpl(j2))));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m23172toStringimpl(long j2) {
        return m23145getReimpl(j2) + "+(" + m23144getImimpl(j2) + ")i";
    }

    /* JADX INFO: renamed from: unaryMinus-okjynrY, reason: not valid java name */
    public static final long m23173unaryMinusokjynrY(long j2) {
        return m23129constructorimpl(-m23145getReimpl(j2), -m23144getImimpl(j2));
    }

    /* JADX INFO: renamed from: unaryPlus-okjynrY, reason: not valid java name */
    public static final long m23174unaryPlusokjynrY(long j2) {
        return j2;
    }

    public final boolean equals(Object obj) {
        return m23142equalsimpl(this.number, obj);
    }

    public final int hashCode() {
        return m23147hashCodeimpl(this.number);
    }

    public final String toString() {
        return m23172toStringimpl(this.number);
    }
}
