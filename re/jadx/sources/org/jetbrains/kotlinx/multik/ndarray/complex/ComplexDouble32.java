package org.jetbrains.kotlinx.multik.ndarray.complex;

import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplexDouble.jvm.kt */
/* JADX INFO: loaded from: classes21.dex */
@JvmInline
public final class ComplexDouble32 implements ComplexDouble {
    public final long number;

    public /* synthetic */ ComplexDouble32(long j2) {
        this.number = j2;
    }

    /* JADX INFO: renamed from: abs-impl, reason: not valid java name */
    public static double m23073absimpl(long j2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.abs(complexDouble32M23075boximpl);
    }

    /* JADX INFO: renamed from: angle-impl, reason: not valid java name */
    public static double m23074angleimpl(long j2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.angle(complexDouble32M23075boximpl);
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ ComplexDouble32 m23075boximpl(long j2) {
        return new ComplexDouble32(j2);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static double m23076component1impl(long j2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.component1(complexDouble32M23075boximpl);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static double m23077component2impl(long j2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.component2(complexDouble32M23075boximpl);
    }

    /* JADX INFO: renamed from: conjugate-impl, reason: not valid java name */
    public static ComplexDouble m23078conjugateimpl(long j2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.conjugate(complexDouble32M23075boximpl);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m23079constructorimpl(double d2, double d3) {
        float f2 = (float) d3;
        Complex.Companion.getClass();
        return m23080constructorimpl((((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (((long) Float.floatToRawIntBits((float) d2)) << 32));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m23080constructorimpl(long j2) {
        return j2;
    }

    /* JADX INFO: renamed from: div-impl, reason: not valid java name */
    public static ComplexDouble m23081divimpl(long j2, byte b2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.div((ComplexDouble) complexDouble32M23075boximpl, b2);
    }

    /* JADX INFO: renamed from: div-impl, reason: not valid java name */
    public static ComplexDouble m23082divimpl(long j2, double d2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.div(complexDouble32M23075boximpl, d2);
    }

    /* JADX INFO: renamed from: div-impl, reason: not valid java name */
    public static ComplexDouble m23083divimpl(long j2, float f2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.div((ComplexDouble) complexDouble32M23075boximpl, f2);
    }

    /* JADX INFO: renamed from: div-impl, reason: not valid java name */
    public static ComplexDouble m23084divimpl(long j2, int i2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.div((ComplexDouble) complexDouble32M23075boximpl, i2);
    }

    /* JADX INFO: renamed from: div-impl, reason: not valid java name */
    public static ComplexDouble m23085divimpl(long j2, long j3) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.div((ComplexDouble) complexDouble32M23075boximpl, j3);
    }

    /* JADX INFO: renamed from: div-impl, reason: not valid java name */
    public static ComplexDouble m23086divimpl(long j2, ComplexDouble other) {
        Intrinsics.checkNotNullParameter(other, "other");
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.div(complexDouble32M23075boximpl, other);
    }

    /* JADX INFO: renamed from: div-impl, reason: not valid java name */
    public static ComplexDouble m23087divimpl(long j2, short s2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.div((ComplexDouble) complexDouble32M23075boximpl, s2);
    }

    /* JADX INFO: renamed from: div-tRyw6i8, reason: not valid java name */
    public static ComplexDouble m23088divtRyw6i8(long j2, long j3) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.m23069divtRyw6i8(complexDouble32M23075boximpl, j3);
    }

    /* JADX INFO: renamed from: eq-impl, reason: not valid java name */
    public static boolean m23089eqimpl(long j2, Object other) {
        Intrinsics.checkNotNullParameter(other, "other");
        boolean z2 = other instanceof ComplexDouble32;
        if (z2 && j2 == ((ComplexDouble32) other).number) {
            return true;
        }
        if (z2) {
            double dM23093getReimpl = m23093getReimpl(j2);
            long j3 = ((ComplexDouble32) other).number;
            if (dM23093getReimpl == m23093getReimpl(j3) && m23092getImimpl(j2) == m23092getImimpl(j3)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m23090equalsimpl(long j2, Object obj) {
        return (obj instanceof ComplexDouble32) && j2 == ((ComplexDouble32) obj).number;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m23091equalsimpl0(long j2, long j3) {
        return j2 == j3;
    }

    /* JADX INFO: renamed from: getIm-impl, reason: not valid java name */
    public static double m23092getImimpl(long j2) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) j2);
    }

    /* JADX INFO: renamed from: getRe-impl, reason: not valid java name */
    public static double m23093getReimpl(long j2) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j2 >> 32));
    }

    /* JADX INFO: renamed from: hash-impl, reason: not valid java name */
    public static int m23094hashimpl(long j2) {
        return Long.hashCode(j2) * 31;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m23095hashCodeimpl(long j2) {
        return Long.hashCode(j2);
    }

    /* JADX INFO: renamed from: minus-impl, reason: not valid java name */
    public static ComplexDouble m23096minusimpl(long j2, byte b2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.minus((ComplexDouble) complexDouble32M23075boximpl, b2);
    }

    /* JADX INFO: renamed from: minus-impl, reason: not valid java name */
    public static ComplexDouble m23097minusimpl(long j2, double d2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.minus(complexDouble32M23075boximpl, d2);
    }

    /* JADX INFO: renamed from: minus-impl, reason: not valid java name */
    public static ComplexDouble m23098minusimpl(long j2, float f2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.minus((ComplexDouble) complexDouble32M23075boximpl, f2);
    }

    /* JADX INFO: renamed from: minus-impl, reason: not valid java name */
    public static ComplexDouble m23099minusimpl(long j2, int i2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.minus((ComplexDouble) complexDouble32M23075boximpl, i2);
    }

    /* JADX INFO: renamed from: minus-impl, reason: not valid java name */
    public static ComplexDouble m23100minusimpl(long j2, long j3) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.minus((ComplexDouble) complexDouble32M23075boximpl, j3);
    }

    /* JADX INFO: renamed from: minus-impl, reason: not valid java name */
    public static ComplexDouble m23101minusimpl(long j2, ComplexDouble other) {
        Intrinsics.checkNotNullParameter(other, "other");
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.minus(complexDouble32M23075boximpl, other);
    }

    /* JADX INFO: renamed from: minus-impl, reason: not valid java name */
    public static ComplexDouble m23102minusimpl(long j2, short s2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.minus((ComplexDouble) complexDouble32M23075boximpl, s2);
    }

    /* JADX INFO: renamed from: minus-tRyw6i8, reason: not valid java name */
    public static ComplexDouble m23103minustRyw6i8(long j2, long j3) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.m23070minustRyw6i8(complexDouble32M23075boximpl, j3);
    }

    /* JADX INFO: renamed from: plus-impl, reason: not valid java name */
    public static ComplexDouble m23104plusimpl(long j2, byte b2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.plus((ComplexDouble) complexDouble32M23075boximpl, b2);
    }

    /* JADX INFO: renamed from: plus-impl, reason: not valid java name */
    public static ComplexDouble m23105plusimpl(long j2, double d2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.plus(complexDouble32M23075boximpl, d2);
    }

    /* JADX INFO: renamed from: plus-impl, reason: not valid java name */
    public static ComplexDouble m23106plusimpl(long j2, float f2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.plus((ComplexDouble) complexDouble32M23075boximpl, f2);
    }

    /* JADX INFO: renamed from: plus-impl, reason: not valid java name */
    public static ComplexDouble m23107plusimpl(long j2, int i2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.plus((ComplexDouble) complexDouble32M23075boximpl, i2);
    }

    /* JADX INFO: renamed from: plus-impl, reason: not valid java name */
    public static ComplexDouble m23108plusimpl(long j2, long j3) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.plus((ComplexDouble) complexDouble32M23075boximpl, j3);
    }

    /* JADX INFO: renamed from: plus-impl, reason: not valid java name */
    public static ComplexDouble m23109plusimpl(long j2, ComplexDouble other) {
        Intrinsics.checkNotNullParameter(other, "other");
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.plus(complexDouble32M23075boximpl, other);
    }

    /* JADX INFO: renamed from: plus-impl, reason: not valid java name */
    public static ComplexDouble m23110plusimpl(long j2, short s2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.plus((ComplexDouble) complexDouble32M23075boximpl, s2);
    }

    /* JADX INFO: renamed from: plus-tRyw6i8, reason: not valid java name */
    public static ComplexDouble m23111plustRyw6i8(long j2, long j3) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.m23071plustRyw6i8(complexDouble32M23075boximpl, j3);
    }

    /* JADX INFO: renamed from: times-impl, reason: not valid java name */
    public static ComplexDouble m23112timesimpl(long j2, byte b2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.times((ComplexDouble) complexDouble32M23075boximpl, b2);
    }

    /* JADX INFO: renamed from: times-impl, reason: not valid java name */
    public static ComplexDouble m23113timesimpl(long j2, double d2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.times(complexDouble32M23075boximpl, d2);
    }

    /* JADX INFO: renamed from: times-impl, reason: not valid java name */
    public static ComplexDouble m23114timesimpl(long j2, float f2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.times((ComplexDouble) complexDouble32M23075boximpl, f2);
    }

    /* JADX INFO: renamed from: times-impl, reason: not valid java name */
    public static ComplexDouble m23115timesimpl(long j2, int i2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.times((ComplexDouble) complexDouble32M23075boximpl, i2);
    }

    /* JADX INFO: renamed from: times-impl, reason: not valid java name */
    public static ComplexDouble m23116timesimpl(long j2, long j3) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.times((ComplexDouble) complexDouble32M23075boximpl, j3);
    }

    /* JADX INFO: renamed from: times-impl, reason: not valid java name */
    public static ComplexDouble m23117timesimpl(long j2, ComplexDouble other) {
        Intrinsics.checkNotNullParameter(other, "other");
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.times(complexDouble32M23075boximpl, other);
    }

    /* JADX INFO: renamed from: times-impl, reason: not valid java name */
    public static ComplexDouble m23118timesimpl(long j2, short s2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.times((ComplexDouble) complexDouble32M23075boximpl, s2);
    }

    /* JADX INFO: renamed from: times-tRyw6i8, reason: not valid java name */
    public static ComplexDouble m23119timestRyw6i8(long j2, long j3) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.m23072timestRyw6i8(complexDouble32M23075boximpl, j3);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m23120toStringimpl(long j2) {
        return m23093getReimpl(j2) + "+(" + m23092getImimpl(j2) + ")i";
    }

    /* JADX INFO: renamed from: unaryMinus-impl, reason: not valid java name */
    public static ComplexDouble m23121unaryMinusimpl(long j2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.unaryMinus(complexDouble32M23075boximpl);
    }

    /* JADX INFO: renamed from: unaryPlus-impl, reason: not valid java name */
    public static ComplexDouble m23122unaryPlusimpl(long j2) {
        ComplexDouble32 complexDouble32M23075boximpl = m23075boximpl(j2);
        complexDouble32M23075boximpl.getClass();
        return ComplexDouble.DefaultImpls.unaryPlus(complexDouble32M23075boximpl);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final double component1() {
        return ComplexDouble.DefaultImpls.component1(this);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final double component2() {
        return ComplexDouble.DefaultImpls.component2(this);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final ComplexDouble div(ComplexDouble complexDouble) {
        return ComplexDouble.DefaultImpls.div(this, complexDouble);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final boolean eq(ComplexDouble other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return m23089eqimpl(this.number, other);
    }

    public final boolean equals(Object obj) {
        return m23090equalsimpl(this.number, obj);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final double getIm() {
        return m23092getImimpl(this.number);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final double getRe() {
        return m23093getReimpl(this.number);
    }

    public final int hashCode() {
        return m23095hashCodeimpl(this.number);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final ComplexDouble minus(ComplexDouble complexDouble) {
        return ComplexDouble.DefaultImpls.minus(this, complexDouble);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final ComplexDouble plus(ComplexDouble complexDouble) {
        return ComplexDouble.DefaultImpls.plus(this, complexDouble);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final ComplexDouble times(ComplexDouble complexDouble) {
        return ComplexDouble.DefaultImpls.times(this, complexDouble);
    }

    public final String toString() {
        return m23120toStringimpl(this.number);
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.complex.ComplexDouble
    public final ComplexDouble unaryMinus() {
        return ComplexDouble.DefaultImpls.unaryMinus(this);
    }
}
