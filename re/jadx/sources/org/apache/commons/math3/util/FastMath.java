package org.apache.commons.math3.util;

import androidx.collection.SieveCacheKt;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsSpec;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import androidx.core.graphics.CanvasKt$$ExternalSyntheticOutline0;
import java.io.PrintStream;
import org.apache.commons.math3.exception.MathArithmeticException;
import org.apache.commons.math3.exception.util.LocalizedFormats;

/* JADX INFO: loaded from: classes20.dex */
public class FastMath {
    public static final double E = 2.718281828459045d;
    static final int EXP_FRAC_TABLE_LEN = 1025;
    static final int EXP_INT_TABLE_LEN = 1500;
    static final int EXP_INT_TABLE_MAX_INDEX = 750;
    private static final double F_11_12 = 0.9166666666666666d;
    private static final double F_13_14 = 0.9285714285714286d;
    private static final double F_15_16 = 0.9375d;
    private static final double F_1_11 = 0.09090909090909091d;
    private static final double F_1_13 = 0.07692307692307693d;
    private static final double F_1_15 = 0.06666666666666667d;
    private static final double F_1_17 = 0.058823529411764705d;
    private static final double F_1_2 = 0.5d;
    private static final double F_1_3 = 0.3333333333333333d;
    private static final double F_1_5 = 0.2d;
    private static final double F_1_7 = 0.14285714285714285d;
    private static final double F_1_9 = 0.1111111111111111d;
    private static final double F_5_6 = 0.8333333333333334d;
    private static final double F_9_10 = 0.9d;
    private static final long HEX_40000000 = 1073741824;
    private static final double LN_2_A = 0.6931470632553101d;
    private static final double LN_2_B = 1.1730463525082348E-7d;
    static final int LN_MANT_LEN = 1024;
    private static final long MASK_30BITS = -1073741824;
    private static final int MASK_NON_SIGN_INT = Integer.MAX_VALUE;
    private static final long MASK_NON_SIGN_LONG = Long.MAX_VALUE;
    public static final double PI = 3.141592653589793d;
    private static final boolean RECOMPUTE_TABLES_AT_RUNTIME = false;
    private static final int SINE_TABLE_LEN = 14;
    private static final double TWO_POWER_52 = 4.503599627370496E15d;
    private static final double TWO_POWER_53 = 9.007199254740992E15d;
    private static final double LOG_MAX_VALUE = StrictMath.log(Double.MAX_VALUE);
    private static final double[][] LN_QUICK_COEF = {new double[]{1.0d, 5.669184079525E-24d}, new double[]{-0.25d, -0.25d}, new double[]{0.3333333134651184d, 1.986821492305628E-8d}, new double[]{-0.25d, -6.663542893624021E-14d}, new double[]{0.19999998807907104d, 1.1921056801463227E-8d}, new double[]{-0.1666666567325592d, -7.800414592973399E-9d}, new double[]{0.1428571343421936d, 5.650007086920087E-9d}, new double[]{-0.12502530217170715d, -7.44321345601866E-11d}, new double[]{0.11113807559013367d, 9.219544613762692E-9d}};
    private static final double[][] LN_HI_PREC_COEF = {new double[]{1.0d, -6.032174644509064E-23d}, new double[]{-0.25d, -0.25d}, new double[]{0.3333333134651184d, 1.9868161777724352E-8d}, new double[]{-0.2499999701976776d, -2.957007209750105E-8d}, new double[]{0.19999954104423523d, 1.5830993332061267E-10d}, new double[]{-0.16624879837036133d, -2.6033824355191673E-8d}};
    private static final double[] SINE_TABLE_A = {0.0d, 0.1246747374534607d, 0.24740394949913025d, 0.366272509098053d, 0.4794255495071411d, 0.5850973129272461d, 0.6816387176513672d, 0.7675435543060303d, 0.8414709568023682d, 0.902267575263977d, 0.9489846229553223d, 0.9808930158615112d, 0.9974949359893799d, 0.9985313415527344d};
    private static final double[] SINE_TABLE_B = {0.0d, -4.068233003401932E-9d, 9.755392680573412E-9d, 1.9987994582857286E-8d, -1.0902938113007961E-8d, -3.9986783938944604E-8d, 4.23719669792332E-8d, -5.207000323380292E-8d, 2.800552834259E-8d, 1.883511811213715E-8d, -3.5997360512765566E-9d, 4.116164446561962E-8d, 5.0614674548127384E-8d, -1.0129027912496858E-9d};
    private static final double[] COSINE_TABLE_A = {1.0d, 0.9921976327896118d, 0.9689123630523682d, 0.9305076599121094d, 0.8775825500488281d, 0.8109631538391113d, 0.7316888570785522d, 0.6409968137741089d, 0.5403022766113281d, 0.4311765432357788d, 0.3153223395347595d, 0.19454771280288696d, 0.07073719799518585d, -0.05417713522911072d};
    private static final double[] COSINE_TABLE_B = {0.0d, 3.4439717236742845E-8d, 5.865827662008209E-8d, -3.7999795083850525E-8d, 1.184154459111628E-8d, -3.43338934259355E-8d, 1.1795268640216787E-8d, 4.438921624363781E-8d, 2.925681159240093E-8d, -2.6437112632041807E-8d, 2.2860509143963117E-8d, -4.813899778443457E-9d, 3.6725170580355583E-9d, 2.0217439756338078E-10d};
    private static final double[] TANGENT_TABLE_A = {0.0d, 0.1256551444530487d, 0.25534194707870483d, 0.3936265707015991d, 0.5463024377822876d, 0.7214844226837158d, 0.9315965175628662d, 1.1974215507507324d, 1.5574076175689697d, 2.092571258544922d, 3.0095696449279785d, 5.041914939880371d, 14.101419448852539d, -18.430862426757812d};
    private static final double[] TANGENT_TABLE_B = {0.0d, -7.877917738262007E-9d, -2.5857668567479893E-8d, 5.2240336371356666E-9d, 5.206150291559893E-8d, 1.8307188599677033E-8d, -5.7618793749770706E-8d, 7.848361555046424E-8d, 1.0708593250394448E-7d, 1.7827257129423813E-8d, 2.893485277253286E-8d, 3.1660099222737955E-7d, 4.983191803254889E-7d, -3.356118100840571E-7d};
    private static final long[] RECIP_2PI = {2935890503282001226L, 9154082963658192752L, 3952090531849364496L, 9193070505571053912L, 7910884519577875640L, 113236205062349959L, 4577762542105553359L, -5034868814120038111L, 4208363204685324176L, 5648769086999809661L, 2819561105158720014L, -4035746434778044925L, -302932621132653753L, -2644281811660520851L, -3183605296591799669L, 6722166367014452318L, -3512299194304650054L, -7278142539171889152L};
    private static final long[] PI_O_4_BITS = {-3958705157555305932L, -4267615245585081135L};
    private static final double F_1_4 = 0.25d;
    private static final double F_3_4 = 0.75d;
    private static final double F_7_8 = 0.875d;
    private static final double[] EIGHTHS = {0.0d, 0.125d, F_1_4, 0.375d, 0.5d, 0.625d, F_3_4, F_7_8, 1.0d, 1.125d, 1.25d, 1.375d, 1.5d, 1.625d};
    private static final double[] CBRTTWO = {0.6299605249474366d, 0.7937005259840998d, 1.0d, 1.2599210498948732d, 1.5874010519681994d};

    public static class CodyWaite {
        public final int finalK;
        public final double finalRemA;
        public final double finalRemB;

        public CodyWaite(double d2) {
            int i2 = (int) (0.6366197723675814d * d2);
            while (true) {
                double d3 = -i2;
                double d4 = 1.570796251296997d * d3;
                double d5 = d2 + d4;
                double d6 = 7.549789948768648E-8d * d3;
                double d7 = d6 + d5;
                double d8 = (-((d5 - d2) - d4)) + (-((d7 - d5) - d6));
                double d9 = d3 * 6.123233995736766E-17d;
                double d10 = d9 + d7;
                double d11 = d8 + (-((d10 - d7) - d9));
                if (d10 > 0.0d) {
                    this.finalK = i2;
                    this.finalRemA = d10;
                    this.finalRemB = d11;
                    return;
                }
                i2--;
            }
        }
    }

    public static class ExpFracTable {
        private static final double[] EXP_FRAC_TABLE_A = FastMathLiteralArrays.loadExpFracA();
        private static final double[] EXP_FRAC_TABLE_B = FastMathLiteralArrays.loadExpFracB();

        private ExpFracTable() {
        }
    }

    public static class ExpIntTable {
        private static final double[] EXP_INT_TABLE_A = FastMathLiteralArrays.loadExpIntA();
        private static final double[] EXP_INT_TABLE_B = FastMathLiteralArrays.loadExpIntB();

        private ExpIntTable() {
        }
    }

    public static class lnMant {
        private static final double[][] LN_MANT = FastMathLiteralArrays.loadLnMant();

        private lnMant() {
        }
    }

    private FastMath() {
    }

    public static double IEEEremainder(double d2, double d3) {
        return StrictMath.IEEEremainder(d2, d3);
    }

    public static double abs(double d2) {
        return Double.longBitsToDouble(Double.doubleToRawLongBits(d2) & Long.MAX_VALUE);
    }

    public static float abs(float f2) {
        return Float.intBitsToFloat(Float.floatToRawIntBits(f2) & Integer.MAX_VALUE);
    }

    public static int abs(int i2) {
        int i3 = i2 >>> 31;
        return (i2 ^ ((~i3) + 1)) + i3;
    }

    public static long abs(long j2) {
        long j3 = j2 >>> 63;
        return (j2 ^ ((~j3) + 1)) + j3;
    }

    public static double acos(double d2) {
        if (d2 != d2 || d2 > 1.0d || d2 < -1.0d) {
            return Double.NaN;
        }
        if (d2 == -1.0d) {
            return 3.141592653589793d;
        }
        if (d2 == 1.0d) {
            return 0.0d;
        }
        if (d2 == 0.0d) {
            return 1.5707963267948966d;
        }
        double d3 = d2 * 1.073741824E9d;
        double d4 = (d2 + d3) - d3;
        double d5 = d2 - d4;
        double d6 = -(d4 * d4);
        double d7 = -((d5 * d5) + (d4 * d5 * 2.0d));
        double d8 = d6 + 1.0d;
        double d9 = -((d8 - 1.0d) - d6);
        double d10 = d8 + d7;
        double d11 = d9 + (-((d10 - d8) - d7));
        double dSqrt = sqrt(d10);
        double d12 = 1.073741824E9d * dSqrt;
        double d13 = (dSqrt + d12) - d12;
        double d14 = dSqrt - d13;
        double d15 = dSqrt * 2.0d;
        double d16 = (d11 / d15) + ((((d10 - (d13 * d13)) - ((d13 * 2.0d) * d14)) - (d14 * d14)) / d15) + d14;
        double d17 = d13 + d16;
        double d18 = -((d17 - d13) - d16);
        double d19 = d17 / d2;
        if (Double.isInfinite(d19)) {
            return 1.5707963267948966d;
        }
        double dDoubleHighPart = doubleHighPart(d19);
        double d20 = d19 - dDoubleHighPart;
        double d21 = (d18 / d2) + (((((d17 - (dDoubleHighPart * d4)) - (dDoubleHighPart * d5)) - (d4 * d20)) - (d5 * d20)) / d2) + d20;
        double d22 = dDoubleHighPart + d21;
        return atan(d22, -((d22 - dDoubleHighPart) - d21), d2 < 0.0d);
    }

    public static double acosh(double d2) {
        return log(sqrt((d2 * d2) - 1.0d) + d2);
    }

    public static int addExact(int i2, int i3) throws MathArithmeticException {
        int i4 = i2 + i3;
        if ((i2 ^ i3) < 0 || (i4 ^ i3) >= 0) {
            return i4;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static long addExact(long j2, long j3) throws MathArithmeticException {
        long j4 = j2 + j3;
        if ((j2 ^ j3) < 0 || (j4 ^ j3) >= 0) {
            return j4;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, Long.valueOf(j2), Long.valueOf(j3));
    }

    public static double asin(double d2) {
        if (d2 != d2 || d2 > 1.0d || d2 < -1.0d) {
            return Double.NaN;
        }
        if (d2 == 1.0d) {
            return 1.5707963267948966d;
        }
        if (d2 == -1.0d) {
            return -1.5707963267948966d;
        }
        if (d2 == 0.0d) {
            return d2;
        }
        double d3 = d2 * 1.073741824E9d;
        double d4 = (d2 + d3) - d3;
        double d5 = d2 - d4;
        double d6 = d4 * d4;
        double d7 = (d5 * d5) + (d4 * d5 * 2.0d);
        double d8 = -d6;
        double d9 = -d7;
        double d10 = d8 + 1.0d;
        double d11 = -((d10 - 1.0d) - d8);
        double d12 = d10 + d9;
        double d13 = d11 + (-((d12 - d10) - d9));
        double dSqrt = sqrt(d12);
        double d14 = dSqrt * 1.073741824E9d;
        double d15 = (dSqrt + d14) - d14;
        double d16 = dSqrt - d15;
        double d17 = 2.0d * dSqrt;
        double d18 = ((((d12 - (d15 * d15)) - ((d15 * 2.0d) * d16)) - (d16 * d16)) / d17) + d16;
        double d19 = d13 / d17;
        double d20 = d2 / dSqrt;
        double d21 = 1.073741824E9d * d20;
        double d22 = (d20 + d21) - d21;
        double d23 = d20 - d22;
        double d24 = ((((-d2) * d19) / dSqrt) / dSqrt) + (((((d2 - (d22 * d15)) - (d22 * d18)) - (d15 * d23)) - (d18 * d23)) / dSqrt) + d23;
        double d25 = d22 + d24;
        return atan(d25, -((d25 - d22) - d24), false);
    }

    public static double asinh(double d2) {
        boolean z2;
        double d3;
        double d4;
        double d5;
        double dLog;
        double d6 = d2;
        if (d6 < 0.0d) {
            d6 = -d6;
            z2 = true;
        } else {
            z2 = false;
        }
        if (d6 > 0.167d) {
            dLog = log(sqrt((d6 * d6) + 1.0d) + d6);
        } else {
            double d7 = d6 * d6;
            if (d6 > 0.097d) {
                d5 = (F_1_13 - (((F_1_15 - ((F_1_17 * d7) * F_15_16)) * d7) * F_13_14)) * d7;
            } else {
                if (d6 > 0.036d) {
                    d5 = F_1_13 * d7;
                } else if (d6 > 0.0036d) {
                    d4 = F_1_9 * d7;
                    d3 = (F_1_5 - (((F_1_7 - (d4 * F_7_8)) * d7) * F_5_6)) * d7;
                } else {
                    d3 = F_1_5 * d7;
                }
                dLog = d6 * (1.0d - (((F_1_3 - (d3 * F_3_4)) * d7) * 0.5d));
            }
            d4 = (F_1_9 - (((F_1_11 - (d5 * F_11_12)) * d7) * F_9_10)) * d7;
            d3 = (F_1_5 - (((F_1_7 - (d4 * F_7_8)) * d7) * F_5_6)) * d7;
            dLog = d6 * (1.0d - (((F_1_3 - (d3 * F_3_4)) * d7) * 0.5d));
        }
        return z2 ? -dLog : dLog;
    }

    public static double atan(double d2) {
        return atan(d2, 0.0d, false);
    }

    private static double atan(double d2, double d3, boolean z2) {
        double d4;
        boolean z3;
        int i2;
        double dM;
        double d5;
        double d6 = d2;
        if (d6 == 0.0d) {
            return z2 ? copySign(3.141592653589793d, d6) : d6;
        }
        if (d6 < 0.0d) {
            d6 = -d6;
            d4 = -d3;
            z3 = true;
        } else {
            d4 = d3;
            z3 = false;
        }
        if (d6 > 1.633123935319537E16d) {
            return z3 ^ z2 ? -1.5707963267948966d : 1.5707963267948966d;
        }
        if (d6 < 1.0d) {
            i2 = (int) (((((-1.7168146928204135d) * d6 * d6) + 8.0d) * d6) + 0.5d);
        } else {
            double d7 = 1.0d / d6;
            i2 = (int) ((-((((-1.7168146928204135d) * d7 * d7) + 8.0d) * d7)) + 13.07d);
        }
        double d8 = TANGENT_TABLE_A[i2];
        double d9 = TANGENT_TABLE_B[i2];
        double d10 = d6 - d8;
        double d11 = (d4 - d9) + (-((d10 - d6) + d8));
        double d12 = d10 + d11;
        double d13 = -((d12 - d10) - d11);
        double d14 = d6 * 1.073741824E9d;
        double d15 = (d6 + d14) - d14;
        double d16 = ((d6 + d4) - d15) + d4;
        if (i2 == 0) {
            double d17 = 1.0d / (((d8 + d9) * (d15 + d16)) + 1.0d);
            d5 = d12 * d17;
            dM = d13 * d17;
        } else {
            double d18 = d15 * d8;
            double d19 = d18 + 1.0d;
            double d20 = (d15 * d9) + (d8 * d16);
            double d21 = d19 + d20;
            double d22 = (d16 * d9) + (-((d19 - 1.0d) - d18)) + (-((d21 - d19) - d20));
            double d23 = d12 / d21;
            double d24 = d23 * 1.073741824E9d;
            double d25 = (d23 + d24) - d24;
            double d26 = d23 - d25;
            double d27 = 1.073741824E9d * d21;
            double d28 = (d21 + d27) - d27;
            double d29 = d21 - d28;
            dM = (d13 / d21) + ((((-d12) * d22) / d21) / d21) + CanvasKt$$ExternalSyntheticOutline0.m(d26, d29, ((d12 - (d25 * d28)) - (d25 * d29)) - (d28 * d26), d21);
            d5 = d23;
        }
        double d30 = d5 * d5;
        double d31 = ((((((((((0.07490822288864472d * d30) - 0.09088450866185192d) * d30) + 0.11111095942313305d) * d30) - 0.1428571423679182d) * d30) + 0.19999999999923582d) * d30) - 0.33333333333333287d) * d30 * d5;
        double d32 = d5 + d31;
        double d33 = (dM / (d30 + 1.0d)) + (-((d32 - d5) - d31));
        double d34 = EIGHTHS[i2];
        double d35 = d34 + d32;
        double d36 = d35 + d33;
        double d37 = (-((d35 - d34) - d32)) + (-((d36 - d35) - d33));
        double d38 = d36 + d37;
        if (z2) {
            double d39 = -((d38 - d36) - d37);
            double d40 = 3.141592653589793d - d38;
            d38 = (1.2246467991473532E-16d - d39) + (-((d40 - 3.141592653589793d) + d38)) + d40;
        }
        return z3 ^ z2 ? -d38 : d38;
    }

    public static double atan2(double d2, double d3) {
        if (d3 != d3 || d2 != d2) {
            return Double.NaN;
        }
        if (d2 == 0.0d) {
            double d4 = d3 * d2;
            double d5 = 1.0d / d3;
            double d6 = 1.0d / d2;
            if (d5 == 0.0d) {
                return d3 > 0.0d ? d2 : copySign(3.141592653589793d, d2);
            }
            if (d3 < 0.0d || d5 < 0.0d) {
                return (d2 < 0.0d || d6 < 0.0d) ? -3.141592653589793d : 3.141592653589793d;
            }
            return d4;
        }
        if (d2 == Double.POSITIVE_INFINITY) {
            if (d3 == Double.POSITIVE_INFINITY) {
                return 0.7853981633974483d;
            }
            return d3 == Double.NEGATIVE_INFINITY ? 2.356194490192345d : 1.5707963267948966d;
        }
        if (d2 == Double.NEGATIVE_INFINITY) {
            if (d3 == Double.POSITIVE_INFINITY) {
                return -0.7853981633974483d;
            }
            return d3 == Double.NEGATIVE_INFINITY ? -2.356194490192345d : -1.5707963267948966d;
        }
        if (d3 == Double.POSITIVE_INFINITY) {
            if (d2 <= 0.0d) {
                double d7 = 1.0d / d2;
                if (d7 <= 0.0d) {
                    if (d2 < 0.0d || d7 < 0.0d) {
                        return -0.0d;
                    }
                }
            }
            return 0.0d;
        }
        if (d3 == Double.NEGATIVE_INFINITY) {
            if (d2 <= 0.0d) {
                double d8 = 1.0d / d2;
                if (d8 <= 0.0d) {
                    if (d2 < 0.0d || d8 < 0.0d) {
                        return -3.141592653589793d;
                    }
                }
            }
            return 3.141592653589793d;
        }
        if (d3 == 0.0d) {
            if (d2 <= 0.0d) {
                double d9 = 1.0d / d2;
                if (d9 <= 0.0d) {
                    if (d2 < 0.0d || d9 < 0.0d) {
                        return -1.5707963267948966d;
                    }
                }
            }
            return 1.5707963267948966d;
        }
        double d10 = d2 / d3;
        if (Double.isInfinite(d10)) {
            return atan(d10, 0.0d, d3 < 0.0d);
        }
        double dDoubleHighPart = doubleHighPart(d10);
        double d11 = d10 - dDoubleHighPart;
        double dDoubleHighPart2 = doubleHighPart(d3);
        double d12 = d3 - dDoubleHighPart2;
        double d13 = (((((d2 - (dDoubleHighPart * dDoubleHighPart2)) - (dDoubleHighPart * d12)) - (dDoubleHighPart2 * d11)) - (d12 * d11)) / d3) + d11;
        double dCopySign = dDoubleHighPart + d13;
        double d14 = -((dCopySign - dDoubleHighPart) - d13);
        if (dCopySign == 0.0d) {
            dCopySign = copySign(0.0d, d2);
        }
        return atan(dCopySign, d14, d3 < 0.0d);
    }

    public static double atanh(double d2) {
        boolean z2;
        double dLog;
        double d3 = d2;
        if (d3 < 0.0d) {
            d3 = -d3;
            z2 = true;
        } else {
            z2 = false;
        }
        if (d3 > 0.15d) {
            dLog = log((d3 + 1.0d) / (1.0d - d3)) * 0.5d;
        } else {
            double d4 = d3 * d3;
            if (d3 > 0.087d) {
                dLog = d3 * ((((((((((((((((F_1_17 * d4) + F_1_15) * d4) + F_1_13) * d4) + F_1_11) * d4) + F_1_9) * d4) + F_1_7) * d4) + F_1_5) * d4) + F_1_3) * d4) + 1.0d);
            } else if (d3 > 0.031d) {
                dLog = d3 * ((((((((((((F_1_13 * d4) + F_1_11) * d4) + F_1_9) * d4) + F_1_7) * d4) + F_1_5) * d4) + F_1_3) * d4) + 1.0d);
            } else {
                dLog = d3 > 0.003d ? d3 * ((((((((F_1_9 * d4) + F_1_7) * d4) + F_1_5) * d4) + F_1_3) * d4) + 1.0d) : d3 * ((((F_1_5 * d4) + F_1_3) * d4) + 1.0d);
            }
        }
        return z2 ? -dLog : dLog;
    }

    public static double cbrt(double d2) {
        boolean z2;
        int i2;
        long jDoubleToRawLongBits;
        double d3;
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(d2);
        int i3 = ((int) ((jDoubleToRawLongBits2 >> 52) & 2047)) - 1023;
        if (i3 != -1023) {
            z2 = false;
            i2 = i3;
            jDoubleToRawLongBits = jDoubleToRawLongBits2;
            d3 = d2;
        } else {
            if (d2 == 0.0d) {
                return d2;
            }
            d3 = 1.8014398509481984E16d * d2;
            jDoubleToRawLongBits = Double.doubleToRawLongBits(d3);
            i2 = ((int) (2047 & (jDoubleToRawLongBits >> 52))) - 1023;
            z2 = true;
        }
        if (i2 == 1024) {
            return d3;
        }
        double dLongBitsToDouble = Double.longBitsToDouble((Long.MIN_VALUE & jDoubleToRawLongBits) | (((long) (((i2 / 3) + 1023) & 2047)) << 52));
        double dLongBitsToDouble2 = Double.longBitsToDouble((jDoubleToRawLongBits & 4503599627370495L) | 4607182418800017408L);
        double d4 = (((((((((-0.010714690733195933d) * dLongBitsToDouble2) + 0.0875862700108075d) * dLongBitsToDouble2) - 0.3058015757857271d) * dLongBitsToDouble2) + 0.7249995199969751d) * dLongBitsToDouble2) + 0.5039018405998233d) * CBRTTWO[(i2 % 3) + 2];
        double d5 = d3 / ((dLongBitsToDouble * dLongBitsToDouble) * dLongBitsToDouble);
        double d6 = ((d5 - ((d4 * d4) * d4)) / ((d4 * 3.0d) * d4)) + d4;
        double d7 = ((d5 - ((d6 * d6) * d6)) / ((d6 * 3.0d) * d6)) + d6;
        double d8 = d7 * 1.073741824E9d;
        double d9 = (d7 + d8) - d8;
        double d10 = d7 - d9;
        double d11 = d9 * d9;
        double d12 = 1.073741824E9d * d11;
        double d13 = (d11 + d12) - d12;
        double d14 = (d11 - d13) + (d10 * d10) + (d9 * d10 * 2.0d);
        double d15 = (d14 * d10) + (d9 * d14) + (d13 * d10);
        double d16 = d13 * d9;
        double d17 = d5 - d16;
        double d18 = (((((-((d17 - d5) + d16)) - d15) + d17) / ((3.0d * d7) * d7)) + d7) * dLongBitsToDouble;
        return z2 ? d18 * 3.814697265625E-6d : d18;
    }

    public static double ceil(double d2) {
        if (d2 != d2) {
            return d2;
        }
        double dFloor = floor(d2);
        if (dFloor == d2) {
            return dFloor;
        }
        double d3 = dFloor + 1.0d;
        return d3 == 0.0d ? d2 * d3 : d3;
    }

    public static double copySign(double d2, double d3) {
        return (Double.doubleToRawLongBits(d3) ^ Double.doubleToRawLongBits(d2)) >= 0 ? d2 : -d2;
    }

    public static float copySign(float f2, float f3) {
        return (Float.floatToRawIntBits(f3) ^ Float.floatToRawIntBits(f2)) >= 0 ? f2 : -f2;
    }

    public static double cos(double d2) {
        double dSinQ;
        double d3 = 0.0d;
        if (d2 < 0.0d) {
            d2 = -d2;
        }
        if (d2 != d2 || d2 == Double.POSITIVE_INFINITY) {
            return Double.NaN;
        }
        int i2 = 0;
        if (d2 > 3294198.0d) {
            double[] dArr = new double[3];
            reducePayneHanek(d2, dArr);
            i2 = ((int) dArr[0]) & 3;
            d2 = dArr[1];
            d3 = dArr[2];
        } else if (d2 > 1.5707963267948966d) {
            CodyWaite codyWaite = new CodyWaite(d2);
            i2 = codyWaite.finalK & 3;
            d2 = codyWaite.finalRemA;
            d3 = codyWaite.finalRemB;
        }
        if (i2 == 0) {
            return cosQ(d2, d3);
        }
        if (i2 == 1) {
            dSinQ = sinQ(d2, d3);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    return Double.NaN;
                }
                return sinQ(d2, d3);
            }
            dSinQ = cosQ(d2, d3);
        }
        return -dSinQ;
    }

    private static double cosQ(double d2, double d3) {
        double d4 = 1.5707963267948966d - d2;
        return sinQ(d4, (6.123233995736766E-17d - d3) + (-((d4 - 1.5707963267948966d) + d2)));
    }

    public static double cosh(double d2) {
        double dExp;
        double dExp2;
        double d3 = d2;
        if (d3 != d3) {
            return d3;
        }
        if (d3 > 20.0d) {
            if (d3 >= LOG_MAX_VALUE) {
                dExp2 = exp(d3 * 0.5d);
                return 0.5d * dExp2 * dExp2;
            }
            dExp = exp(d3);
            return dExp * 0.5d;
        }
        if (d3 >= -20.0d) {
            double[] dArr = new double[2];
            if (d3 < 0.0d) {
                d3 = -d3;
            }
            exp(d3, 0.0d, dArr);
            double d4 = dArr[0];
            double d5 = dArr[1];
            double d6 = d4 + d5;
            double d7 = -((d6 - d4) - d5);
            double d8 = d6 * 1.073741824E9d;
            double d9 = (d6 + d8) - d8;
            double d10 = d6 - d9;
            double d11 = 1.0d / d6;
            double d12 = 1.073741824E9d * d11;
            double d13 = (d11 + d12) - d12;
            double d14 = d11 - d13;
            double dM = LinearGradient$$ExternalSyntheticOutline0.m(-d7, d11, d11, (((((1.0d - (d9 * d13)) - (d9 * d14)) - (d10 * d13)) - (d10 * d14)) * d11) + d14);
            double d15 = d6 + d13;
            double d16 = d7 + (-((d15 - d6) - d13));
            double d17 = d15 + dM;
            dExp = d16 + (-((d17 - d15) - dM)) + d17;
        } else {
            if (d3 <= (-LOG_MAX_VALUE)) {
                dExp2 = exp(d3 * (-0.5d));
                return 0.5d * dExp2 * dExp2;
            }
            dExp = exp(-d3);
        }
        return dExp * 0.5d;
    }

    public static int decrementExact(int i2) throws MathArithmeticException {
        if (i2 != Integer.MIN_VALUE) {
            return i2 - 1;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, Integer.valueOf(i2), 1);
    }

    public static long decrementExact(long j2) throws MathArithmeticException {
        if (j2 != Long.MIN_VALUE) {
            return j2 - 1;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, Long.valueOf(j2), 1);
    }

    private static double doubleHighPart(double d2) {
        double d3 = Precision.SAFE_MIN;
        return (d2 <= (-d3) || d2 >= d3) ? Double.longBitsToDouble(Double.doubleToRawLongBits(d2) & MASK_30BITS) : d2;
    }

    public static double exp(double d2) {
        return exp(d2, 0.0d, null);
    }

    private static double exp(double d2, double d3, double[] dArr) {
        double d4;
        int i2 = (int) d2;
        if (d2 < 0.0d) {
            if (d2 < -746.0d) {
                if (dArr != null) {
                    dArr[0] = 0.0d;
                    dArr[1] = 0.0d;
                }
                return 0.0d;
            }
            if (i2 < -709) {
                double dExp = exp(d2 + 40.19140625d, d3, dArr) / 2.8504009514401178E17d;
                if (dArr != null) {
                    dArr[0] = dArr[0] / 2.8504009514401178E17d;
                    dArr[1] = dArr[1] / 2.8504009514401178E17d;
                }
                return dExp;
            }
            if (i2 == -709) {
                double dExp2 = exp(d2 + 1.494140625d, d3, dArr) / 4.455505956692757d;
                if (dArr != null) {
                    dArr[0] = dArr[0] / 4.455505956692757d;
                    dArr[1] = dArr[1] / 4.455505956692757d;
                }
                return dExp2;
            }
            i2--;
        } else if (i2 > 709) {
            if (dArr != null) {
                dArr[0] = Double.POSITIVE_INFINITY;
                dArr[1] = 0.0d;
            }
            return Double.POSITIVE_INFINITY;
        }
        double[] dArr2 = ExpIntTable.EXP_INT_TABLE_A;
        int i3 = i2 + EXP_INT_TABLE_MAX_INDEX;
        double d5 = dArr2[i3];
        double d6 = ExpIntTable.EXP_INT_TABLE_B[i3];
        double d7 = i2;
        int i4 = (int) ((d2 - d7) * 1024.0d);
        double d8 = ExpFracTable.EXP_FRAC_TABLE_A[i4];
        double d9 = ExpFracTable.EXP_FRAC_TABLE_B[i4];
        double d10 = d2 - ((((double) i4) / 1024.0d) + d7);
        double d11 = (((((((0.04168701738764507d * d10) + 0.1666666505023083d) * d10) + 0.5000000000042687d) * d10) + 1.0d) * d10) - 3.940510424527919E-20d;
        double d12 = d5 * d8;
        double d13 = (d6 * d9) + (d8 * d6) + (d5 * d9);
        double d14 = d13 + d12;
        if (d3 != 0.0d) {
            double d15 = d14 * d3;
            d4 = (d14 * d11) + (d15 * d11) + d15;
        } else {
            d4 = d14 * d11;
        }
        double d16 = d4 + d13 + d12;
        if (dArr != null) {
            dArr[0] = d12;
            double d17 = d14 * d3;
            dArr[1] = (d14 * d11) + (d17 * d11) + d17 + d13;
        }
        return d16;
    }

    public static double expm1(double d2) {
        return expm1(d2, null);
    }

    private static double expm1(double d2, double[] dArr) {
        boolean z2;
        double d3 = d2;
        if (d3 != d3 || d3 == 0.0d) {
            return d3;
        }
        if (d3 <= -1.0d || d3 >= 1.0d) {
            double[] dArr2 = new double[2];
            exp(d3, 0.0d, dArr2);
            if (d3 > 0.0d) {
                return (dArr2[0] - 1.0d) + dArr2[1];
            }
            double d4 = dArr2[0];
            double d5 = (-1.0d) + d4;
            return (-((1.0d + d5) - d4)) + dArr2[1] + d5;
        }
        if (d3 < 0.0d) {
            d3 = -d3;
            z2 = true;
        } else {
            z2 = false;
        }
        int i2 = (int) (d3 * 1024.0d);
        double d6 = ExpFracTable.EXP_FRAC_TABLE_A[i2] - 1.0d;
        double d7 = ExpFracTable.EXP_FRAC_TABLE_B[i2];
        double d8 = d6 + d7;
        double d9 = d8 * 1.073741824E9d;
        double d10 = (d8 + d9) - d9;
        double d11 = (d8 - d10) + (-((d8 - d6) - d7));
        double d12 = d3 - (((double) i2) / 1024.0d);
        double d13 = ((((((0.008336750013465571d * d12) + 0.041666663879186654d) * d12) + 0.16666666666745392d) * d12) + 0.49999999999999994d) * d12 * d12;
        double d14 = d12 + d13;
        double d15 = -((d14 - d12) - d13);
        double d16 = d14 * 1.073741824E9d;
        double d17 = (d14 + d16) - d16;
        double d18 = (d14 - d17) + d15;
        double d19 = d17 * d10;
        double d20 = d17 * d11;
        double d21 = d19 + d20;
        double d22 = -((d21 - d19) - d20);
        double d23 = d18 * d10;
        double d24 = d21 + d23;
        double d25 = d22 + (-((d24 - d21) - d23));
        double d26 = d18 * d11;
        double d27 = d24 + d26;
        double d28 = d25 + (-((d27 - d24) - d26));
        double d29 = d27 + d10;
        double d30 = d29 + d17;
        double d31 = d28 + (-((d29 - d10) - d27)) + (-((d30 - d29) - d17));
        double d32 = d30 + d11;
        double d33 = d31 + (-((d32 - d30) - d11));
        double d34 = d32 + d18;
        double d35 = d33 + (-((d34 - d32) - d18));
        if (z2) {
            double d36 = d34 + 1.0d;
            double d37 = 1.0d / d36;
            double d38 = (-((d36 - 1.0d) - d34)) + d35;
            double d39 = d34 * d37;
            double d40 = d39 * 1.073741824E9d;
            double d41 = (d39 + d40) - d40;
            double d42 = d39 - d41;
            double d43 = d36 * 1.073741824E9d;
            double d44 = (d36 + d43) - d43;
            double d45 = d36 - d44;
            double d46 = ((-d34) * d38 * d37 * d37) + (d35 * d37) + (((((d34 - (d44 * d41)) - (d44 * d42)) - (d45 * d41)) - (d45 * d42)) * d37) + d42;
            d34 = -d41;
            d35 = -d46;
        }
        if (dArr != null) {
            dArr[0] = d34;
            dArr[1] = d35;
        }
        return d34 + d35;
    }

    public static double floor(double d2) {
        if (d2 != d2 || d2 >= TWO_POWER_52 || d2 <= -4.503599627370496E15d) {
            return d2;
        }
        long j2 = (long) d2;
        if (d2 < 0.0d && j2 != d2) {
            j2--;
        }
        return j2 == 0 ? d2 * j2 : j2;
    }

    public static int floorDiv(int i2, int i3) throws MathArithmeticException {
        if (i3 != 0) {
            return ((i2 ^ i3) >= 0 || i2 % i3 == 0) ? i2 / i3 : (i2 / i3) - 1;
        }
        throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
    }

    public static long floorDiv(long j2, long j3) throws MathArithmeticException {
        if (j3 != 0) {
            return ((j2 ^ j3) >= 0 || j2 % j3 == 0) ? j2 / j3 : (j2 / j3) - 1;
        }
        throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
    }

    public static int floorMod(int i2, int i3) throws MathArithmeticException {
        if (i3 == 0) {
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
        }
        int i4 = i2 % i3;
        return ((i2 ^ i3) >= 0 || i4 == 0) ? i4 : i3 + i4;
    }

    public static long floorMod(long j2, long j3) {
        if (j3 == 0) {
            throw new MathArithmeticException(LocalizedFormats.ZERO_DENOMINATOR, new Object[0]);
        }
        long j4 = j2 % j3;
        return ((j2 ^ j3) >= 0 || j4 == 0) ? j4 : j3 + j4;
    }

    public static int getExponent(double d2) {
        return ((int) ((Double.doubleToRawLongBits(d2) >>> 52) & 2047)) - 1023;
    }

    public static int getExponent(float f2) {
        return ((Float.floatToRawIntBits(f2) >>> 23) & 255) + ComposerKt.defaultsKey;
    }

    public static double hypot(double d2, double d3) {
        if (Double.isInfinite(d2) || Double.isInfinite(d3)) {
            return Double.POSITIVE_INFINITY;
        }
        if (Double.isNaN(d2) || Double.isNaN(d3)) {
            return Double.NaN;
        }
        int exponent = getExponent(d2);
        int exponent2 = getExponent(d3);
        if (exponent > exponent2 + 27) {
            return abs(d2);
        }
        if (exponent2 > exponent + 27) {
            return abs(d3);
        }
        int i2 = (exponent + exponent2) / 2;
        int i3 = -i2;
        double dScalb = scalb(d2, i3);
        double dScalb2 = scalb(d3, i3);
        return scalb(sqrt((dScalb2 * dScalb2) + (dScalb * dScalb)), i2);
    }

    public static int incrementExact(int i2) throws MathArithmeticException {
        if (i2 != Integer.MAX_VALUE) {
            return i2 + 1;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, Integer.valueOf(i2), 1);
    }

    public static long incrementExact(long j2) throws MathArithmeticException {
        if (j2 != Long.MAX_VALUE) {
            return j2 + 1;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_ADDITION, Long.valueOf(j2), 1);
    }

    public static double log(double d2) {
        return log(d2, (double[]) null);
    }

    public static double log(double d2, double d3) {
        return log(d3) / log(d2);
    }

    private static double log(double d2, double[] dArr) {
        double d3;
        double d4;
        if (d2 == 0.0d) {
            return Double.NEGATIVE_INFINITY;
        }
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2);
        if (((Long.MIN_VALUE & jDoubleToRawLongBits) != 0 || d2 != d2) && d2 != 0.0d) {
            if (dArr != null) {
                dArr[0] = Double.NaN;
            }
            return Double.NaN;
        }
        if (d2 == Double.POSITIVE_INFINITY) {
            if (dArr != null) {
                dArr[0] = Double.POSITIVE_INFINITY;
            }
            return Double.POSITIVE_INFINITY;
        }
        int i2 = ((int) (jDoubleToRawLongBits >> 52)) - 1023;
        if ((9218868437227405312L & jDoubleToRawLongBits) == 0) {
            if (d2 == 0.0d) {
                if (dArr != null) {
                    dArr[0] = Double.NEGATIVE_INFINITY;
                }
                return Double.NEGATIVE_INFINITY;
            }
            jDoubleToRawLongBits <<= 1;
            while ((4503599627370496L & jDoubleToRawLongBits) == 0) {
                i2--;
                jDoubleToRawLongBits <<= 1;
            }
        }
        if ((i2 == -1 || i2 == 0) && d2 < 1.01d && d2 > 0.99d && dArr == null) {
            double d5 = d2 - 1.0d;
            double d6 = d5 * 1.073741824E9d;
            double d7 = (d5 + d6) - d6;
            double d8 = d5 - d7;
            double[][] dArr2 = LN_QUICK_COEF;
            double[] dArr3 = dArr2[dArr2.length - 1];
            double d9 = dArr3[0];
            double d10 = dArr3[1];
            for (int length = dArr2.length - 2; length >= 0; length--) {
                double d11 = d9 * d7;
                double d12 = (d10 * d8) + (d10 * d7) + (d9 * d8);
                double d13 = d11 * 1.073741824E9d;
                double d14 = (d11 + d13) - d13;
                double d15 = (d11 - d14) + d12;
                double[] dArr4 = LN_QUICK_COEF[length];
                double d16 = d14 + dArr4[0];
                double d17 = d16 * 1.073741824E9d;
                d9 = (d16 + d17) - d17;
                d10 = (d16 - d9) + d15 + dArr4[1];
            }
            double d18 = d9 * d7;
            double d19 = (d10 * d8) + (d7 * d10) + (d9 * d8);
            double d20 = 1.073741824E9d * d18;
            double d21 = (d18 + d20) - d20;
            return (d18 - d21) + d19 + d21;
        }
        long j2 = 4499201580859392L & jDoubleToRawLongBits;
        double[] dArr5 = lnMant.LN_MANT[(int) (j2 >> 42)];
        double d22 = jDoubleToRawLongBits & 4398046511103L;
        double d23 = j2 + TWO_POWER_52;
        double d24 = d22 / d23;
        if (dArr != null) {
            double d25 = d24 * 1.073741824E9d;
            double d26 = (d24 + d25) - d25;
            double d27 = d24 - d26;
            double d28 = (((d22 - (d26 * d23)) - (d27 * d23)) / d23) + d27;
            double[][] dArr6 = LN_HI_PREC_COEF;
            double[] dArr7 = dArr6[dArr6.length - 1];
            double d29 = dArr7[0];
            double d30 = dArr7[1];
            for (int length2 = dArr6.length - 2; length2 >= 0; length2--) {
                double d31 = d29 * d26;
                double d32 = (d30 * d28) + (d30 * d26) + (d29 * d28);
                double d33 = d31 * 1.073741824E9d;
                double d34 = (d31 + d33) - d33;
                double d35 = (d31 - d34) + d32;
                double[] dArr8 = LN_HI_PREC_COEF[length2];
                double d36 = d34 + dArr8[0];
                double d37 = d35 + dArr8[1];
                double d38 = d36 * 1.073741824E9d;
                d29 = (d36 + d38) - d38;
                d30 = (d36 - d29) + d37;
            }
            double d39 = d29 * d26;
            double d40 = (d30 * d28) + (d26 * d30) + (d29 * d28);
            d3 = d39 + d40;
            d4 = -((d3 - d39) - d40);
        } else {
            d3 = (((((((((((-0.16624882440418567d) * d24) + 0.19999954120254515d) * d24) - 0.2499999997677497d) * d24) + 0.3333333333332802d) * d24) - 0.5d) * d24) + 1.0d) * d24;
            d4 = 0.0d;
        }
        double d41 = i2;
        double d42 = LN_2_A * d41;
        double d43 = dArr5[0];
        double d44 = d42 + d43;
        double d45 = (-((d44 - d42) - d43)) + 0.0d;
        double d46 = d44 + d3;
        double d47 = d41 * LN_2_B;
        double d48 = d46 + d47;
        double d49 = d45 + (-((d46 - d44) - d3)) + (-((d48 - d46) - d47));
        double d50 = dArr5[1];
        double d51 = d48 + d50;
        double d52 = d49 + (-((d51 - d48) - d50));
        double d53 = d51 + d4;
        double d54 = d52 + (-((d53 - d51) - d4));
        if (dArr != null) {
            dArr[0] = d53;
            dArr[1] = d54;
        }
        return d53 + d54;
    }

    public static double log10(double d2) {
        double[] dArr = new double[2];
        double dLog = log(d2, dArr);
        if (Double.isInfinite(dLog)) {
            return dLog;
        }
        double d3 = dArr[0];
        double d4 = 1.073741824E9d * d3;
        double d5 = (d3 + d4) - d4;
        double d6 = (d3 - d5) + dArr[1];
        double d7 = (1.9699272335463627E-8d * d5) + (d6 * 1.9699272335463627E-8d);
        return (d5 * 0.4342944622039795d) + (d6 * 0.4342944622039795d) + d7;
    }

    public static double log1p(double d2) {
        if (d2 == -1.0d) {
            return Double.NEGATIVE_INFINITY;
        }
        if (d2 == Double.POSITIVE_INFINITY) {
            return Double.POSITIVE_INFINITY;
        }
        if (d2 <= 1.0E-6d && d2 >= -1.0E-6d) {
            return ((((F_1_3 * d2) - 0.5d) * d2) + 1.0d) * d2;
        }
        double d3 = d2 + 1.0d;
        double d4 = -((d3 - 1.0d) - d2);
        double[] dArr = new double[2];
        double dLog = log(d3, dArr);
        if (Double.isInfinite(dLog)) {
            return dLog;
        }
        double d5 = d4 / d3;
        return (((0.5d * d5) + 1.0d) * d5) + dArr[1] + dArr[0];
    }

    public static void main(String[] strArr) {
        PrintStream printStream = System.out;
        FastMathCalc.printarray(printStream, "EXP_INT_TABLE_A", 1500, ExpIntTable.EXP_INT_TABLE_A);
        FastMathCalc.printarray(printStream, "EXP_INT_TABLE_B", 1500, ExpIntTable.EXP_INT_TABLE_B);
        FastMathCalc.printarray(printStream, "EXP_FRAC_TABLE_A", 1025, ExpFracTable.EXP_FRAC_TABLE_A);
        FastMathCalc.printarray(printStream, "EXP_FRAC_TABLE_B", 1025, ExpFracTable.EXP_FRAC_TABLE_B);
        FastMathCalc.printarray(printStream, "LN_MANT", 1024, lnMant.LN_MANT);
        FastMathCalc.printarray(printStream, "SINE_TABLE_A", 14, SINE_TABLE_A);
        FastMathCalc.printarray(printStream, "SINE_TABLE_B", 14, SINE_TABLE_B);
        FastMathCalc.printarray(printStream, "COSINE_TABLE_A", 14, COSINE_TABLE_A);
        FastMathCalc.printarray(printStream, "COSINE_TABLE_B", 14, COSINE_TABLE_B);
        FastMathCalc.printarray(printStream, "TANGENT_TABLE_A", 14, TANGENT_TABLE_A);
        FastMathCalc.printarray(printStream, "TANGENT_TABLE_B", 14, TANGENT_TABLE_B);
    }

    public static double max(double d2, double d3) {
        if (d2 <= d3) {
            if (d2 >= d3) {
                if (d2 != d3) {
                    return Double.NaN;
                }
                if (Double.doubleToRawLongBits(d2) == Long.MIN_VALUE) {
                }
            }
            return d3;
        }
        return d2;
    }

    public static float max(float f2, float f3) {
        if (f2 <= f3) {
            if (f2 >= f3) {
                if (f2 != f3) {
                    return Float.NaN;
                }
                if (Float.floatToRawIntBits(f2) == Integer.MIN_VALUE) {
                }
            }
            return f3;
        }
        return f2;
    }

    public static int max(int i2, int i3) {
        return i2 <= i3 ? i3 : i2;
    }

    public static long max(long j2, long j3) {
        return j2 <= j3 ? j3 : j2;
    }

    public static double min(double d2, double d3) {
        if (d2 <= d3) {
            if (d2 >= d3) {
                if (d2 != d3) {
                    return Double.NaN;
                }
                if (Double.doubleToRawLongBits(d2) == Long.MIN_VALUE) {
                }
            }
            return d2;
        }
        return d3;
    }

    public static float min(float f2, float f3) {
        if (f2 <= f3) {
            if (f2 >= f3) {
                if (f2 != f3) {
                    return Float.NaN;
                }
                if (Float.floatToRawIntBits(f2) == Integer.MIN_VALUE) {
                }
            }
            return f2;
        }
        return f3;
    }

    public static int min(int i2, int i3) {
        return i2 <= i3 ? i2 : i3;
    }

    public static long min(long j2, long j3) {
        return j2 <= j3 ? j2 : j3;
    }

    public static int multiplyExact(int i2, int i3) {
        if ((i3 <= 0 || (i2 <= Integer.MAX_VALUE / i3 && i2 >= Integer.MIN_VALUE / i3)) && ((i3 >= -1 || (i2 <= Integer.MIN_VALUE / i3 && i2 >= Integer.MAX_VALUE / i3)) && !(i3 == -1 && i2 == Integer.MIN_VALUE))) {
            return i2 * i3;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_MULTIPLICATION, Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static long multiplyExact(long j2, long j3) {
        if ((j3 <= 0 || (j2 <= Long.MAX_VALUE / j3 && j2 >= Long.MIN_VALUE / j3)) && ((j3 >= -1 || (j2 <= Long.MIN_VALUE / j3 && j2 >= Long.MAX_VALUE / j3)) && !(j3 == -1 && j2 == Long.MIN_VALUE))) {
            return j2 * j3;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_MULTIPLICATION, Long.valueOf(j2), Long.valueOf(j3));
    }

    public static double nextAfter(double d2, double d3) {
        if (Double.isNaN(d2) || Double.isNaN(d3)) {
            return Double.NaN;
        }
        if (d2 == d3) {
            return d3;
        }
        if (Double.isInfinite(d2)) {
            return d2 < 0.0d ? -1.7976931348623157E308d : Double.MAX_VALUE;
        }
        if (d2 == 0.0d) {
            return d3 < 0.0d ? -4.9E-324d : Double.MIN_VALUE;
        }
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2);
        long j2 = Long.MIN_VALUE & jDoubleToRawLongBits;
        return ((d3 > d2 ? 1 : (d3 == d2 ? 0 : -1)) < 0) ^ (j2 == 0) ? Double.longBitsToDouble(j2 | ((jDoubleToRawLongBits & Long.MAX_VALUE) + 1)) : Double.longBitsToDouble(j2 | ((jDoubleToRawLongBits & Long.MAX_VALUE) - 1));
    }

    public static float nextAfter(float f2, double d2) {
        double d3 = f2;
        if (Double.isNaN(d3) || Double.isNaN(d2)) {
            return Float.NaN;
        }
        if (d3 == d2) {
            return (float) d2;
        }
        if (Float.isInfinite(f2)) {
            return f2 < 0.0f ? -3.4028235E38f : Float.MAX_VALUE;
        }
        if (f2 == 0.0f) {
            return d2 < 0.0d ? -1.4E-45f : Float.MIN_VALUE;
        }
        int iFloatToIntBits = Float.floatToIntBits(f2);
        int i2 = Integer.MIN_VALUE & iFloatToIntBits;
        return ((d2 > d3 ? 1 : (d2 == d3 ? 0 : -1)) < 0) ^ (i2 == 0) ? Float.intBitsToFloat(((iFloatToIntBits & Integer.MAX_VALUE) + 1) | i2) : Float.intBitsToFloat(((iFloatToIntBits & Integer.MAX_VALUE) - 1) | i2);
    }

    public static double nextDown(double d2) {
        return nextAfter(d2, Double.NEGATIVE_INFINITY);
    }

    public static float nextDown(float f2) {
        return nextAfter(f2, Double.NEGATIVE_INFINITY);
    }

    public static double nextUp(double d2) {
        return nextAfter(d2, Double.POSITIVE_INFINITY);
    }

    public static float nextUp(float f2) {
        return nextAfter(f2, Double.POSITIVE_INFINITY);
    }

    private static double polyCosine(double d2) {
        double d3 = d2 * d2;
        return ((((((2.479773539153719E-5d * d3) - 0.0013888888689039883d) * d3) + 0.041666666666621166d) * d3) - 0.49999999999999994d) * d3;
    }

    private static double polySine(double d2) {
        double d3 = d2 * d2;
        return ((((((2.7553817452272217E-6d * d3) - 1.9841269659586505E-4d) * d3) + 0.008333333333329196d) * d3) - 0.16666666666666666d) * d3 * d2;
    }

    public static double pow(double d2, double d3) {
        double d4;
        double[] dArr = new double[2];
        if (d3 == 0.0d) {
            return 1.0d;
        }
        if (d2 != d2) {
            return d2;
        }
        if (d2 == 0.0d) {
            if ((Double.doubleToRawLongBits(d2) & Long.MIN_VALUE) != 0) {
                long j2 = (long) d3;
                if (d3 < 0.0d && d3 == j2 && (j2 & 1) == 1) {
                    return Double.NEGATIVE_INFINITY;
                }
                if (d3 > 0.0d && d3 == j2 && (j2 & 1) == 1) {
                    return -0.0d;
                }
            }
            if (d3 < 0.0d) {
                return Double.POSITIVE_INFINITY;
            }
            return d3 > 0.0d ? 0.0d : Double.NaN;
        }
        if (d2 != Double.POSITIVE_INFINITY) {
            if (d3 == Double.POSITIVE_INFINITY) {
                double d5 = d2 * d2;
                if (d5 == 1.0d) {
                    return Double.NaN;
                }
                return d5 > 1.0d ? Double.POSITIVE_INFINITY : 0.0d;
            }
            if (d2 == Double.NEGATIVE_INFINITY) {
                if (d3 == d3) {
                    if (d3 < 0.0d) {
                        long j3 = (long) d3;
                        return (d3 == ((double) j3) && (j3 & 1) == 1) ? -0.0d : 0.0d;
                    }
                    if (d3 > 0.0d) {
                        long j4 = (long) d3;
                        return (d3 == ((double) j4) && (j4 & 1) == 1) ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
                    }
                }
            }
            if (d3 == Double.NEGATIVE_INFINITY) {
                double d6 = d2 * d2;
                if (d6 == 1.0d) {
                    return Double.NaN;
                }
                return d6 < 1.0d ? Double.POSITIVE_INFINITY : 0.0d;
            }
            if (d2 < 0.0d) {
                if (d3 >= 9.007199254740992E15d || d3 <= -9.007199254740992E15d) {
                    return pow(-d2, d3);
                }
                long j5 = (long) d3;
                if (d3 != j5) {
                    return Double.NaN;
                }
                long j6 = j5 & 1;
                double dPow = pow(-d2, d3);
                return j6 == 0 ? dPow : -dPow;
            }
            if (d3 >= 8.0E298d || d3 <= -8.0E298d) {
                double d7 = d3 * 9.313225746154785E-10d;
                d4 = (((9.313225746154785E-10d * d7) + d7) - d7) * 1.073741824E9d * 1.073741824E9d;
            } else {
                double d8 = d3 * 1.073741824E9d;
                d4 = (d3 + d8) - d8;
            }
            double d9 = d3 - d4;
            double dLog = log(d2, dArr);
            if (Double.isInfinite(dLog)) {
                return dLog;
            }
            double d10 = dArr[0];
            double d11 = 1.073741824E9d * d10;
            double d12 = (d10 + d11) - d11;
            double d13 = (d10 - d12) + dArr[1];
            double d14 = d12 * d4;
            double d15 = (d13 * d9) + (d4 * d13) + (d12 * d9);
            double d16 = d14 + d15;
            double d17 = -((d16 - d14) - d15);
            return exp(d16, ((((((((0.008333333333333333d * d17) + 0.041666666666666664d) * d17) + 0.16666666666666666d) * d17) + 0.5d) * d17) + 1.0d) * d17, null);
        }
        if (d3 == d3) {
            return d3 < 0.0d ? 0.0d : Double.POSITIVE_INFINITY;
        }
        return d3;
    }

    public static double pow(double d2, int i2) {
        double d3;
        int i3 = i2;
        double d4 = 1.0d;
        if (i3 == 0) {
            return 1.0d;
        }
        if (i3 < 0) {
            i3 = -i3;
            d3 = 1.0d / d2;
        } else {
            d3 = d2;
        }
        double d5 = d3 * 1.34217729E8d;
        double d6 = d5 - (d5 - d3);
        double d7 = d3 - d6;
        double d8 = 0.0d;
        while (i3 != 0) {
            if ((i3 & 1) != 0) {
                double d9 = d4 * d3;
                double d10 = d4 * 1.34217729E8d;
                double d11 = d10 - (d10 - d4);
                double d12 = d4 - d11;
                d8 = (d8 * d3) + ((d12 * d7) - (((d9 - (d11 * d6)) - (d12 * d6)) - (d11 * d7)));
                d4 = d9;
            }
            double d13 = d6 * d3;
            double d14 = d6 * 1.34217729E8d;
            double d15 = d14 - (d14 - d6);
            double d16 = d6 - d15;
            double d17 = (d16 * d7) - (((d13 - (d15 * d6)) - (d16 * d6)) - (d15 * d7));
            double d18 = d13 * 1.34217729E8d;
            d6 = d18 - (d18 - d13);
            d7 = (d7 * d3) + d17 + (d13 - d6);
            d3 = d6 + d7;
            i3 >>= 1;
        }
        return d4 + d8;
    }

    public static double random() {
        return Math.random();
    }

    private static void reducePayneHanek(double d2, double[] dArr) {
        long j2;
        long j3;
        long j4;
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2);
        int i2 = ((int) ((jDoubleToRawLongBits >> 52) & 2047)) - 1022;
        long j5 = ((jDoubleToRawLongBits & 4503599627370495L) | 4503599627370496L) << 11;
        int i3 = i2 >> 6;
        int i4 = i2 - (i3 << 6);
        if (i4 != 0) {
            long j6 = i3 == 0 ? 0L : RECIP_2PI[i3 - 1] << i4;
            long[] jArr = RECIP_2PI;
            long j7 = jArr[i3];
            int i5 = 64 - i4;
            j2 = j6 | (j7 >>> i5);
            long j8 = jArr[i3 + 1];
            j3 = (j7 << i4) | (j8 >>> i5);
            j4 = (jArr[i3 + 2] >>> i5) | (j8 << i4);
        } else {
            j2 = i3 == 0 ? 0L : RECIP_2PI[i3 - 1];
            long[] jArr2 = RECIP_2PI;
            j3 = jArr2[i3];
            j4 = jArr2[i3 + 1];
        }
        long j9 = j5 >>> 32;
        long j10 = j5 & 4294967295L;
        long j11 = j3 >>> 32;
        long j12 = j3 & 4294967295L;
        long j13 = j9 * j11;
        long j14 = j10 * j12;
        long j15 = j11 * j10;
        long j16 = j12 * j9;
        long j17 = j14 + (j16 << 32);
        long j18 = j13 + (j16 >>> 32);
        boolean z2 = (j14 & Long.MIN_VALUE) != 0;
        boolean z3 = (j16 & 2147483648L) != 0;
        long j19 = j17 & Long.MIN_VALUE;
        boolean z4 = j19 != 0;
        if ((z2 && z3) || ((z2 || z3) && !z4)) {
            j18++;
        }
        boolean z5 = j19 != 0;
        boolean z6 = (j15 & 2147483648L) != 0;
        long j20 = j17 + (j15 << 32);
        long j21 = j18 + (j15 >>> 32);
        long j22 = j20 & Long.MIN_VALUE;
        boolean z7 = j22 != 0;
        if ((z5 && z6) || ((z5 || z6) && !z7)) {
            j21++;
        }
        long j23 = j4 >>> 32;
        long j24 = (j9 * j23) + ((((j4 & 4294967295L) * j9) + (j23 * j10)) >>> 32);
        boolean z8 = j22 != 0;
        boolean z9 = (j24 & Long.MIN_VALUE) != 0;
        long j25 = j20 + j24;
        boolean z10 = (j25 & Long.MIN_VALUE) != 0;
        if ((z8 && z9) || ((z8 || z9) && !z10)) {
            j21++;
        }
        long j26 = j2 >>> 32;
        long j27 = j2 & 4294967295L;
        long j28 = (j10 * j27) + (((j9 * j27) + (j10 * j26)) << 32) + j21;
        int i6 = (int) (j28 >>> 62);
        long j29 = (j28 << 2) | (j25 >>> 62);
        long j30 = j25 << 2;
        long j31 = j29 >>> 32;
        long j32 = j29 & 4294967295L;
        long[] jArr3 = PI_O_4_BITS;
        long j33 = jArr3[0];
        long j34 = j33 >>> 32;
        long j35 = j33 & 4294967295L;
        long j36 = j31 * j34;
        long j37 = j32 * j35;
        long j38 = j34 * j32;
        long j39 = j35 * j31;
        long j40 = j37 + (j39 << 32);
        long j41 = j36 + (j39 >>> 32);
        boolean z11 = (j37 & Long.MIN_VALUE) != 0;
        boolean z12 = (j39 & 2147483648L) != 0;
        long j42 = j40 & Long.MIN_VALUE;
        boolean z13 = j42 != 0;
        if ((z11 && z12) || ((z11 || z12) && !z13)) {
            j41++;
        }
        boolean z14 = j42 != 0;
        boolean z15 = (j38 & 2147483648L) != 0;
        long j43 = j40 + (j38 << 32);
        long j44 = j41 + (j38 >>> 32);
        long j45 = j43 & Long.MIN_VALUE;
        boolean z16 = j45 != 0;
        if ((z14 && z15) || ((z14 || z15) && !z16)) {
            j44++;
        }
        long j46 = jArr3[1];
        long j47 = j46 >>> 32;
        long j48 = (j31 * j47) + (((j31 * (j46 & 4294967295L)) + (j32 * j47)) >>> 32);
        boolean z17 = j45 != 0;
        boolean z18 = (j48 & Long.MIN_VALUE) != 0;
        long j49 = j43 + j48;
        long j50 = j49 & Long.MIN_VALUE;
        boolean z19 = j50 != 0;
        if ((z17 && z18) || ((z17 || z18) && !z19)) {
            j44++;
        }
        long j51 = j30 >>> 32;
        long j52 = j33 >>> 32;
        long j53 = (j51 * j52) + (((j51 * (j33 & 4294967295L)) + ((j30 & 4294967295L) * j52)) >>> 32);
        boolean z20 = j50 != 0;
        boolean z21 = (j53 & Long.MIN_VALUE) != 0;
        long j54 = j49 + j53;
        boolean z22 = (j54 & Long.MIN_VALUE) != 0;
        if ((z20 && z21) || ((z20 || z21) && !z22)) {
            j44++;
        }
        double d3 = (j44 >>> 12) / TWO_POWER_52;
        double d4 = ((((j44 & 4095) << 40) + (j54 >>> 24)) / TWO_POWER_52) / TWO_POWER_52;
        double d5 = d3 + d4;
        dArr[0] = i6;
        dArr[1] = d5 * 2.0d;
        dArr[2] = (-((d5 - d3) - d4)) * 2.0d;
    }

    public static double rint(double d2) {
        double dFloor = floor(d2);
        double d3 = d2 - dFloor;
        if (d3 <= 0.5d) {
            return (d3 >= 0.5d && (((long) dFloor) & 1) != 0) ? dFloor + 1.0d : dFloor;
        }
        if (dFloor == -1.0d) {
            return -0.0d;
        }
        return dFloor + 1.0d;
    }

    public static int round(float f2) {
        return (int) floor(f2 + 0.5f);
    }

    public static long round(double d2) {
        return (long) floor(d2 + 0.5d);
    }

    public static double scalb(double d2, int i2) {
        if (i2 > -1023 && i2 < 1024) {
            return Double.longBitsToDouble(((long) (i2 + 1023)) << 52) * d2;
        }
        if (Double.isNaN(d2) || Double.isInfinite(d2) || d2 == 0.0d) {
            return d2;
        }
        if (i2 < -2098) {
            return d2 > 0.0d ? 0.0d : -0.0d;
        }
        if (i2 > 2097) {
            return d2 > 0.0d ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
        }
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2);
        long j2 = Long.MIN_VALUE & jDoubleToRawLongBits;
        int i3 = ((int) (jDoubleToRawLongBits >>> 52)) & 2047;
        long j3 = jDoubleToRawLongBits & 4503599627370495L;
        int i4 = i3 + i2;
        if (i2 < 0) {
            if (i4 > 0) {
                return Double.longBitsToDouble((((long) i4) << 52) | j2 | j3);
            }
            if (i4 <= -53) {
                return j2 == 0 ? 0.0d : -0.0d;
            }
            long j4 = 4503599627370496L | j3;
            long j5 = j4 >>> (1 - i4);
            if (((1 << (-i4)) & j4) != 0) {
                j5++;
            }
            return Double.longBitsToDouble(j5 | j2);
        }
        if (i3 != 0) {
            if (i4 < 2047) {
                return Double.longBitsToDouble((((long) i4) << 52) | j2 | j3);
            }
            return j2 == 0 ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
        }
        while ((j3 >>> 52) != 1) {
            j3 <<= 1;
            i4--;
        }
        int i5 = i4 + 1;
        long j6 = 4503599627370495L & j3;
        if (i5 < 2047) {
            return Double.longBitsToDouble((((long) i5) << 52) | j2 | j6);
        }
        return j2 == 0 ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
    }

    public static float scalb(float f2, int i2) {
        if (i2 > -127 && i2 < 128) {
            return Float.intBitsToFloat((i2 + 127) << 23) * f2;
        }
        if (Float.isNaN(f2) || Float.isInfinite(f2) || f2 == 0.0f) {
            return f2;
        }
        if (i2 < -277) {
            return f2 > 0.0f ? 0.0f : -0.0f;
        }
        if (i2 > 276) {
            return f2 > 0.0f ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
        }
        int iFloatToIntBits = Float.floatToIntBits(f2);
        int i3 = Integer.MIN_VALUE & iFloatToIntBits;
        int i4 = (iFloatToIntBits >>> 23) & 255;
        int i5 = iFloatToIntBits & GroupFlagsSpec.CHILD_NODE_COUNT_MASK;
        int i6 = i4 + i2;
        if (i2 < 0) {
            if (i6 > 0) {
                return Float.intBitsToFloat(i5 | (i6 << 23) | i3);
            }
            if (i6 <= -24) {
                return i3 == 0 ? 0.0f : -0.0f;
            }
            int i7 = i5 | 8388608;
            int i8 = (1 << (-i6)) & i7;
            int i9 = i7 >>> (1 - i6);
            if (i8 != 0) {
                i9++;
            }
            return Float.intBitsToFloat(i9 | i3);
        }
        if (i4 != 0) {
            if (i6 < 255) {
                return Float.intBitsToFloat(i5 | (i6 << 23) | i3);
            }
            return i3 == 0 ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
        }
        while ((i5 >>> 23) != 1) {
            i5 <<= 1;
            i6--;
        }
        int i10 = i6 + 1;
        int i11 = i5 & GroupFlagsSpec.CHILD_NODE_COUNT_MASK;
        if (i10 < 255) {
            return Float.intBitsToFloat(i11 | (i10 << 23) | i3);
        }
        return i3 == 0 ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY;
    }

    public static double signum(double d2) {
        if (d2 < 0.0d) {
            return -1.0d;
        }
        if (d2 > 0.0d) {
            return 1.0d;
        }
        return d2;
    }

    public static float signum(float f2) {
        if (f2 < 0.0f) {
            return -1.0f;
        }
        if (f2 > 0.0f) {
            return 1.0f;
        }
        return f2;
    }

    public static double sin(double d2) {
        double d3;
        boolean z2;
        double dSinQ;
        double d4 = 0.0d;
        int i2 = 0;
        if (d2 < 0.0d) {
            d3 = -d2;
            z2 = true;
        } else {
            d3 = d2;
            z2 = false;
        }
        if (d3 == 0.0d) {
            return Double.doubleToRawLongBits(d2) < 0 ? -0.0d : 0.0d;
        }
        if (d3 != d3 || d3 == Double.POSITIVE_INFINITY) {
            return Double.NaN;
        }
        if (d3 > 3294198.0d) {
            double[] dArr = new double[3];
            reducePayneHanek(d3, dArr);
            i2 = ((int) dArr[0]) & 3;
            d3 = dArr[1];
            d4 = dArr[2];
        } else if (d3 > 1.5707963267948966d) {
            CodyWaite codyWaite = new CodyWaite(d3);
            i2 = codyWaite.finalK & 3;
            d3 = codyWaite.finalRemA;
            d4 = codyWaite.finalRemB;
        }
        if (z2) {
            i2 ^= 2;
        }
        if (i2 == 0) {
            return sinQ(d3, d4);
        }
        if (i2 == 1) {
            return cosQ(d3, d4);
        }
        if (i2 == 2) {
            dSinQ = sinQ(d3, d4);
        } else {
            if (i2 != 3) {
                return Double.NaN;
            }
            dSinQ = cosQ(d3, d4);
        }
        return -dSinQ;
    }

    private static double sinQ(double d2, double d3) {
        int i2 = (int) ((8.0d * d2) + 0.5d);
        double d4 = d2 - EIGHTHS[i2];
        double d5 = SINE_TABLE_A[i2];
        double d6 = SINE_TABLE_B[i2];
        double d7 = COSINE_TABLE_A[i2];
        double d8 = COSINE_TABLE_B[i2];
        double dPolySine = polySine(d4);
        double dPolyCosine = polyCosine(d4);
        double d9 = 1.073741824E9d * d4;
        double d10 = (d4 + d9) - d9;
        double d11 = (d4 - d10) + dPolySine;
        double d12 = d5 + 0.0d;
        double d13 = d7 * d10;
        double d14 = d12 + d13;
        double d15 = (d8 * d10) + (d7 * d11) + (d5 * dPolyCosine) + (-((d12 - 0.0d) - d5)) + 0.0d + (-((d14 - d12) - d13)) + d6;
        double d16 = (d8 * d11) + (d6 * dPolyCosine) + d15;
        if (d3 != 0.0d) {
            double d17 = (((dPolyCosine + 1.0d) * (d7 + d8)) - ((d10 + d11) * (d5 + d6))) * d3;
            double d18 = d14 + d17;
            d16 += -((d18 - d14) - d17);
            d14 = d18;
        }
        return d14 + d16;
    }

    public static double sinh(double d2) {
        boolean z2;
        double d3;
        double d4;
        double d5;
        double dExp;
        double dExp2;
        double d6 = d2;
        if (d6 == d6) {
            double d7 = 0.5d;
            if (d6 > 20.0d) {
                if (d6 >= LOG_MAX_VALUE) {
                    dExp2 = exp(d6 * 0.5d);
                    return d7 * dExp2 * dExp2;
                }
                dExp = exp(d6);
                return dExp * d7;
            }
            if (d6 < -20.0d) {
                d7 = -0.5d;
                if (d6 <= (-LOG_MAX_VALUE)) {
                    dExp2 = exp(d6 * (-0.5d));
                    return d7 * dExp2 * dExp2;
                }
                dExp = exp(-d6);
                return dExp * d7;
            }
            if (d6 != 0.0d) {
                if (d6 < 0.0d) {
                    d6 = -d6;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (d6 > F_1_4) {
                    double[] dArr = new double[2];
                    exp(d6, 0.0d, dArr);
                    double d8 = dArr[0];
                    double d9 = dArr[1];
                    double d10 = d8 + d9;
                    double d11 = -((d10 - d8) - d9);
                    double d12 = d10 * 1.073741824E9d;
                    double d13 = (d10 + d12) - d12;
                    double d14 = d10 - d13;
                    double d15 = 1.0d / d10;
                    double d16 = 1.073741824E9d * d15;
                    double d17 = (d15 + d16) - d16;
                    double d18 = d15 - d17;
                    double d19 = (((((1.0d - (d13 * d17)) - (d13 * d18)) - (d14 * d17)) - (d14 * d18)) * d15) + d18;
                    double d20 = -d17;
                    double d21 = -LinearGradient$$ExternalSyntheticOutline0.m(-d11, d15, d15, d19);
                    double d22 = d10 + d20;
                    d3 = d11 + (-((d22 - d10) - d20));
                    d4 = d22 + d21;
                    d5 = -((d4 - d22) - d21);
                } else {
                    double[] dArr2 = new double[2];
                    expm1(d6, dArr2);
                    double d23 = dArr2[0];
                    double d24 = dArr2[1];
                    double d25 = d23 + d24;
                    double d26 = -((d25 - d23) - d24);
                    double d27 = d25 + 1.0d;
                    double d28 = 1.0d / d27;
                    double d29 = (-((d27 - 1.0d) - d25)) + d26;
                    double d30 = d25 * d28;
                    double d31 = d30 * 1.073741824E9d;
                    double d32 = (d30 + d31) - d31;
                    double d33 = d30 - d32;
                    double d34 = 1.073741824E9d * d27;
                    double d35 = (d27 + d34) - d34;
                    double d36 = d27 - d35;
                    double d37 = ((-d25) * d29 * d28 * d28) + (d26 * d28) + (((((d25 - (d35 * d32)) - (d35 * d33)) - (d36 * d32)) - (d36 * d33)) * d28) + d33;
                    double d38 = d25 + d32;
                    d3 = d26 + (-((d38 - d25) - d32));
                    d4 = d38 + d37;
                    d5 = -((d4 - d38) - d37);
                }
                double d39 = (d3 + d5 + d4) * 0.5d;
                return z2 ? -d39 : d39;
            }
        }
        return d6;
    }

    public static double sqrt(double d2) {
        return Math.sqrt(d2);
    }

    public static int subtractExact(int i2, int i3) {
        int i4 = i2 - i3;
        if ((i2 ^ i3) >= 0 || (i4 ^ i3) < 0) {
            return i4;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static long subtractExact(long j2, long j3) {
        long j4 = j2 - j3;
        if ((j2 ^ j3) >= 0 || (j4 ^ j3) < 0) {
            return j4;
        }
        throw new MathArithmeticException(LocalizedFormats.OVERFLOW_IN_SUBTRACTION, Long.valueOf(j2), Long.valueOf(j3));
    }

    public static double tan(double d2) {
        double d3;
        boolean z2;
        int i2;
        double d4 = 0.0d;
        if (d2 < 0.0d) {
            d3 = -d2;
            z2 = true;
        } else {
            d3 = d2;
            z2 = false;
        }
        if (d3 == 0.0d) {
            return Double.doubleToRawLongBits(d2) < 0 ? -0.0d : 0.0d;
        }
        if (d3 != d3 || d3 == Double.POSITIVE_INFINITY) {
            return Double.NaN;
        }
        if (d3 > 3294198.0d) {
            double[] dArr = new double[3];
            reducePayneHanek(d3, dArr);
            i2 = 3 & ((int) dArr[0]);
            d3 = dArr[1];
            d4 = dArr[2];
        } else if (d3 > 1.5707963267948966d) {
            CodyWaite codyWaite = new CodyWaite(d3);
            i2 = 3 & codyWaite.finalK;
            d3 = codyWaite.finalRemA;
            d4 = codyWaite.finalRemB;
        } else {
            i2 = 0;
        }
        if (d3 > 1.5d) {
            double d5 = 1.5707963267948966d - d3;
            double d6 = (6.123233995736766E-17d - d4) + (-((d5 - 1.5707963267948966d) + d3));
            d3 = d5 + d6;
            d4 = -((d3 - d5) - d6);
            i2 ^= 1;
            z2 = !z2;
        }
        double dTanQ = (i2 & 1) == 0 ? tanQ(d3, d4, false) : -tanQ(d3, d4, true);
        return z2 ? -dTanQ : dTanQ;
    }

    private static double tanQ(double d2, double d3, boolean z2) {
        double d4;
        double d5;
        int i2 = (int) ((8.0d * d2) + 0.5d);
        double d6 = d2 - EIGHTHS[i2];
        double d7 = SINE_TABLE_A[i2];
        double d8 = SINE_TABLE_B[i2];
        double d9 = COSINE_TABLE_A[i2];
        double d10 = COSINE_TABLE_B[i2];
        double dPolySine = polySine(d6);
        double dPolyCosine = polyCosine(d6);
        double d11 = d6 * 1.073741824E9d;
        double d12 = (d6 + d11) - d11;
        double d13 = (d6 - d12) + dPolySine;
        double d14 = d7 + 0.0d;
        double d15 = d9 * d12;
        double d16 = d14 + d15;
        double d17 = d10 * d13;
        double d18 = d17 + (d8 * dPolyCosine) + (d10 * d12) + d8 + (d9 * d13) + (d7 * dPolyCosine) + (-((d14 - 0.0d) - d7)) + 0.0d + (-((d16 - d14) - d15));
        double d19 = d16 + d18;
        double d20 = -((d19 - d16) - d18);
        double d21 = d9 * 1.0d;
        double d22 = d21 + 0.0d;
        double d23 = d20;
        double d24 = (-d7) * d12;
        double d25 = d22 + d24;
        double d26 = (d10 * dPolyCosine) + (d9 * dPolyCosine) + (1.0d * d10);
        double d27 = (d26 + (((-((d22 - 0.0d) - d21)) + 0.0d) + (-((d25 - d22) - d24)))) - ((d8 * d13) + ((d7 * d13) + (d12 * d8)));
        double d28 = d25 + d27;
        double d29 = -((d28 - d25) - d27);
        if (z2) {
            d4 = d19;
            d19 = d28;
            d5 = d29;
        } else {
            d4 = d28;
            d5 = d23;
            d23 = d29;
        }
        double d30 = d19 / d4;
        double d31 = d30 * 1.073741824E9d;
        double d32 = (d30 + d31) - d31;
        double d33 = d30 - d32;
        double d34 = 1.073741824E9d * d4;
        double d35 = (d4 + d34) - d34;
        double d36 = d4 - d35;
        double dM = ((((-d19) * d23) / d4) / d4) + (d5 / d4) + CanvasKt$$ExternalSyntheticOutline0.m(d33, d36, ((d19 - (d32 * d35)) - (d32 * d36)) - (d35 * d33), d4);
        if (d3 != 0.0d) {
            double dM2 = LinearGradient$$ExternalSyntheticOutline0.m(d30, d30, d3, d3);
            if (z2) {
                dM2 = -dM2;
            }
            dM += dM2;
        }
        return d30 + dM;
    }

    public static double tanh(double d2) {
        boolean z2;
        double d3;
        double d4 = d2;
        if (d4 == d4) {
            if (d4 > 20.0d) {
                return 1.0d;
            }
            if (d4 < -20.0d) {
                return -1.0d;
            }
            if (d4 != 0.0d) {
                if (d4 < 0.0d) {
                    d4 = -d4;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (d4 >= 0.5d) {
                    double[] dArr = new double[2];
                    exp(d4 * 2.0d, 0.0d, dArr);
                    double d5 = dArr[0];
                    double d6 = dArr[1];
                    double d7 = d5 + d6;
                    double d8 = -((d7 - d5) - d6);
                    double d9 = (-1.0d) + d7;
                    double d10 = d9 + d8;
                    double d11 = (-((d9 + 1.0d) - d7)) + (-((d10 - d9) - d8));
                    double d12 = d7 + 1.0d;
                    double d13 = -((d12 - 1.0d) - d7);
                    double d14 = d12 + d8;
                    double d15 = d13 + (-((d14 - d12) - d8));
                    double d16 = d14 * 1.073741824E9d;
                    double d17 = (d14 + d16) - d16;
                    double d18 = d14 - d17;
                    double d19 = d10 / d14;
                    double d20 = 1.073741824E9d * d19;
                    double d21 = (d19 + d20) - d20;
                    double d22 = d19 - d21;
                    d3 = ((((-d15) * d10) / d14) / d14) + (d11 / d14) + (((((d10 - (d17 * d21)) - (d17 * d22)) - (d18 * d21)) - (d18 * d22)) / d14) + d22 + d21;
                } else {
                    double[] dArr2 = new double[2];
                    expm1(d4 * 2.0d, dArr2);
                    double d23 = dArr2[0];
                    double d24 = dArr2[1];
                    double d25 = d23 + d24;
                    double d26 = -((d25 - d23) - d24);
                    double d27 = d25 + 2.0d;
                    double d28 = d27 + d26;
                    double d29 = (-((d27 - 2.0d) - d25)) + (-((d28 - d27) - d26));
                    double d30 = d28 * 1.073741824E9d;
                    double d31 = (d28 + d30) - d30;
                    double d32 = d28 - d31;
                    double d33 = d25 / d28;
                    double d34 = 1.073741824E9d * d33;
                    double d35 = (d33 + d34) - d34;
                    double d36 = d33 - d35;
                    d3 = ((((-d29) * d25) / d28) / d28) + (d26 / d28) + (((((d25 - (d31 * d35)) - (d31 * d36)) - (d32 * d35)) - (d32 * d36)) / d28) + d36 + d35;
                }
                return z2 ? -d3 : d3;
            }
        }
        return d4;
    }

    public static double toDegrees(double d2) {
        if (Double.isInfinite(d2) || d2 == 0.0d) {
            return d2;
        }
        double dDoubleHighPart = doubleHighPart(d2);
        double d3 = d2 - dDoubleHighPart;
        double d4 = 3.145894820876798E-6d * dDoubleHighPart;
        return (dDoubleHighPart * 57.2957763671875d) + d4 + (d3 * 57.2957763671875d) + (d3 * 3.145894820876798E-6d);
    }

    public static int toIntExact(long j2) throws MathArithmeticException {
        if (j2 < SieveCacheKt.NodeMetaAndPreviousMask || j2 > SieveCacheKt.NodeLinkMask) {
            throw new MathArithmeticException(LocalizedFormats.OVERFLOW, new Object[0]);
        }
        return (int) j2;
    }

    public static double toRadians(double d2) {
        if (Double.isInfinite(d2) || d2 == 0.0d) {
            return d2;
        }
        double dDoubleHighPart = doubleHighPart(d2);
        double d3 = d2 - dDoubleHighPart;
        double d4 = 1.997844754509471E-9d * dDoubleHighPart;
        double d5 = (dDoubleHighPart * 0.01745329052209854d) + d4 + (d3 * 0.01745329052209854d) + (d3 * 1.997844754509471E-9d);
        return d5 == 0.0d ? d5 * d2 : d5;
    }

    public static double ulp(double d2) {
        if (Double.isInfinite(d2)) {
            return Double.POSITIVE_INFINITY;
        }
        return abs(d2 - Double.longBitsToDouble(Double.doubleToRawLongBits(d2) ^ 1));
    }

    public static float ulp(float f2) {
        if (Float.isInfinite(f2)) {
            return Float.POSITIVE_INFINITY;
        }
        return abs(f2 - Float.intBitsToFloat(Float.floatToIntBits(f2) ^ 1));
    }
}
