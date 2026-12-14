package org.jetbrains.kotlinx.multik.ndarray.complex;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComplexDouble.kt */
/* JADX INFO: loaded from: classes21.dex */
public interface ComplexDouble extends Complex {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: ComplexDouble.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lorg/jetbrains/kotlinx/multik/ndarray/complex/ComplexDouble$Companion;", "", "<init>", "()V", "multik-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ComplexDouble.kt */
    public static final class DefaultImpls {
        public static double abs(ComplexDouble complexDouble) {
            return Math.sqrt((complexDouble.getIm() * complexDouble.getIm()) + (complexDouble.getRe() * complexDouble.getRe()));
        }

        public static double angle(ComplexDouble complexDouble) {
            return Math.atan2(complexDouble.getIm(), complexDouble.getRe());
        }

        public static double component1(ComplexDouble complexDouble) {
            return complexDouble.getRe();
        }

        public static double component2(ComplexDouble complexDouble) {
            return complexDouble.getIm();
        }

        public static ComplexDouble conjugate(ComplexDouble complexDouble) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe(), -complexDouble.getIm());
        }

        public static ComplexDouble div(ComplexDouble complexDouble, byte b2) {
            double d2 = b2;
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() / d2, complexDouble.getIm() / d2);
        }

        public static ComplexDouble div(ComplexDouble complexDouble, double d2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() / d2, complexDouble.getIm() / d2);
        }

        public static ComplexDouble div(ComplexDouble complexDouble, float f2) {
            double d2 = f2;
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() / d2, complexDouble.getIm() / d2);
        }

        public static ComplexDouble div(ComplexDouble complexDouble, int i2) {
            double d2 = i2;
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() / d2, complexDouble.getIm() / d2);
        }

        public static ComplexDouble div(ComplexDouble complexDouble, long j2) {
            double d2 = j2;
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() / d2, complexDouble.getIm() / d2);
        }

        public static ComplexDouble div(ComplexDouble complexDouble, ComplexDouble other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (Math.abs(other.getRe()) > Math.abs(other.getIm())) {
                double im = other.getIm() / other.getRe();
                double im2 = (other.getIm() * im) + other.getRe();
                if (Double.isNaN(im2) || im2 == 0.0d) {
                    throw new ArithmeticException("Division by zero or infinity");
                }
                return ComplexDouble_jvmKt.ComplexDouble(((complexDouble.getIm() * im) + complexDouble.getRe()) / im2, (complexDouble.getIm() - (complexDouble.getRe() * im)) / im2);
            }
            if (other.getIm() == 0.0d) {
                throw new ArithmeticException("Division by zero");
            }
            double re = other.getRe() / other.getIm();
            double re2 = (other.getRe() * re) + other.getIm();
            if (Double.isNaN(re2) || re2 == 0.0d) {
                throw new ArithmeticException("Division by zero or infinity");
            }
            return ComplexDouble_jvmKt.ComplexDouble((complexDouble.getIm() + (complexDouble.getRe() * re)) / re2, ((complexDouble.getIm() * re) - complexDouble.getRe()) / re2);
        }

        public static ComplexDouble div(ComplexDouble complexDouble, short s2) {
            double d2 = s2;
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() / d2, complexDouble.getIm() / d2);
        }

        /* JADX INFO: renamed from: div-tRyw6i8, reason: not valid java name */
        public static ComplexDouble m23069divtRyw6i8(ComplexDouble complexDouble, long j2) {
            if (Math.abs(ComplexFloat.m23145getReimpl(j2)) > Math.abs(ComplexFloat.m23144getImimpl(j2))) {
                float fM23144getImimpl = ComplexFloat.m23144getImimpl(j2) / ComplexFloat.m23145getReimpl(j2);
                float fM23144getImimpl2 = (ComplexFloat.m23144getImimpl(j2) * fM23144getImimpl) + ComplexFloat.m23145getReimpl(j2);
                if (Float.isNaN(fM23144getImimpl2) || fM23144getImimpl2 == 0.0f) {
                    throw new ArithmeticException("Division by zero or infinity");
                }
                double d2 = fM23144getImimpl;
                double d3 = fM23144getImimpl2;
                return ComplexDouble_jvmKt.ComplexDouble(((complexDouble.getIm() * d2) + complexDouble.getRe()) / d3, (complexDouble.getIm() - (complexDouble.getRe() * d2)) / d3);
            }
            if (ComplexFloat.m23144getImimpl(j2) == 0.0f) {
                throw new ArithmeticException("Division by zero");
            }
            float fM23145getReimpl = ComplexFloat.m23145getReimpl(j2) / ComplexFloat.m23144getImimpl(j2);
            float fM23145getReimpl2 = (ComplexFloat.m23145getReimpl(j2) * fM23145getReimpl) + ComplexFloat.m23144getImimpl(j2);
            if (Float.isNaN(fM23145getReimpl2) || fM23145getReimpl2 == 0.0f) {
                throw new ArithmeticException("Division by zero or infinity");
            }
            double d4 = fM23145getReimpl;
            double d5 = fM23145getReimpl2;
            return ComplexDouble_jvmKt.ComplexDouble((complexDouble.getIm() + (complexDouble.getRe() * d4)) / d5, ((complexDouble.getIm() * d4) - complexDouble.getRe()) / d5);
        }

        public static ComplexDouble minus(ComplexDouble complexDouble, byte b2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() - ((double) b2), complexDouble.getIm());
        }

        public static ComplexDouble minus(ComplexDouble complexDouble, double d2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() - d2, complexDouble.getIm());
        }

        public static ComplexDouble minus(ComplexDouble complexDouble, float f2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() - ((double) f2), complexDouble.getIm());
        }

        public static ComplexDouble minus(ComplexDouble complexDouble, int i2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() - ((double) i2), complexDouble.getIm());
        }

        public static ComplexDouble minus(ComplexDouble complexDouble, long j2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() - j2, complexDouble.getIm());
        }

        public static ComplexDouble minus(ComplexDouble complexDouble, ComplexDouble other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() - other.getRe(), complexDouble.getIm() - other.getIm());
        }

        public static ComplexDouble minus(ComplexDouble complexDouble, short s2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() - ((double) s2), complexDouble.getIm());
        }

        /* JADX INFO: renamed from: minus-tRyw6i8, reason: not valid java name */
        public static ComplexDouble m23070minustRyw6i8(ComplexDouble complexDouble, long j2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() - ((double) ComplexFloat.m23145getReimpl(j2)), complexDouble.getIm() - ((double) ComplexFloat.m23144getImimpl(j2)));
        }

        public static ComplexDouble plus(ComplexDouble complexDouble, byte b2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() + ((double) b2), complexDouble.getIm());
        }

        public static ComplexDouble plus(ComplexDouble complexDouble, double d2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() + d2, complexDouble.getIm());
        }

        public static ComplexDouble plus(ComplexDouble complexDouble, float f2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() + ((double) f2), complexDouble.getIm());
        }

        public static ComplexDouble plus(ComplexDouble complexDouble, int i2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() + ((double) i2), complexDouble.getIm());
        }

        public static ComplexDouble plus(ComplexDouble complexDouble, long j2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() + j2, complexDouble.getIm());
        }

        public static ComplexDouble plus(ComplexDouble complexDouble, ComplexDouble other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return ComplexDouble_jvmKt.ComplexDouble(other.getRe() + complexDouble.getRe(), other.getIm() + complexDouble.getIm());
        }

        public static ComplexDouble plus(ComplexDouble complexDouble, short s2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() + ((double) s2), complexDouble.getIm());
        }

        /* JADX INFO: renamed from: plus-tRyw6i8, reason: not valid java name */
        public static ComplexDouble m23071plustRyw6i8(ComplexDouble complexDouble, long j2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() + ((double) ComplexFloat.m23145getReimpl(j2)), complexDouble.getIm() + ((double) ComplexFloat.m23144getImimpl(j2)));
        }

        public static ComplexDouble times(ComplexDouble complexDouble, byte b2) {
            double d2 = b2;
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() * d2, complexDouble.getIm() * d2);
        }

        public static ComplexDouble times(ComplexDouble complexDouble, double d2) {
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() * d2, complexDouble.getIm() * d2);
        }

        public static ComplexDouble times(ComplexDouble complexDouble, float f2) {
            double d2 = f2;
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() * d2, complexDouble.getIm() * d2);
        }

        public static ComplexDouble times(ComplexDouble complexDouble, int i2) {
            double d2 = i2;
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() * d2, complexDouble.getIm() * d2);
        }

        public static ComplexDouble times(ComplexDouble complexDouble, long j2) {
            double d2 = j2;
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() * d2, complexDouble.getIm() * d2);
        }

        public static ComplexDouble times(ComplexDouble complexDouble, ComplexDouble other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return ComplexDouble_jvmKt.ComplexDouble((other.getRe() * complexDouble.getRe()) - (other.getIm() * complexDouble.getIm()), (complexDouble.getIm() * other.getRe()) + (other.getIm() * complexDouble.getRe()));
        }

        public static ComplexDouble times(ComplexDouble complexDouble, short s2) {
            double d2 = s2;
            return ComplexDouble_jvmKt.ComplexDouble(complexDouble.getRe() * d2, complexDouble.getIm() * d2);
        }

        /* JADX INFO: renamed from: times-tRyw6i8, reason: not valid java name */
        public static ComplexDouble m23072timestRyw6i8(ComplexDouble complexDouble, long j2) {
            return ComplexDouble_jvmKt.ComplexDouble((complexDouble.getRe() * ((double) ComplexFloat.m23145getReimpl(j2))) - (complexDouble.getIm() * ((double) ComplexFloat.m23144getImimpl(j2))), (complexDouble.getIm() * ((double) ComplexFloat.m23145getReimpl(j2))) + (complexDouble.getRe() * ((double) ComplexFloat.m23144getImimpl(j2))));
        }

        public static ComplexDouble unaryMinus(ComplexDouble complexDouble) {
            return ComplexDouble_jvmKt.ComplexDouble(-complexDouble.getRe(), -complexDouble.getIm());
        }

        public static ComplexDouble unaryPlus(ComplexDouble complexDouble) {
            return complexDouble;
        }
    }

    double component1();

    double component2();

    ComplexDouble div(ComplexDouble complexDouble);

    boolean eq(ComplexDouble complexDouble);

    double getIm();

    double getRe();

    ComplexDouble minus(ComplexDouble complexDouble);

    ComplexDouble plus(ComplexDouble complexDouble);

    ComplexDouble times(ComplexDouble complexDouble);

    ComplexDouble unaryMinus();
}
