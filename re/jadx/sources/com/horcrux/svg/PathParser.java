package com.horcrux.svg;

import android.graphics.Path;
import android.graphics.RectF;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import org.bouncycastle.asn1.eac.EACTags;
import org.bouncycastle.pqc.legacy.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes15.dex */
public class PathParser {
    static ArrayList<PathElement> elements;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f3336i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f3337l;
    private static Path mPath;
    private static boolean mPenDown;
    private static float mPenDownX;
    private static float mPenDownY;
    private static float mPenX;
    private static float mPenY;
    private static float mPivotX;
    private static float mPivotY;
    static float mScale;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static String f3338s;

    private static void arc(float f2, float f3, float f4, boolean z2, boolean z3, float f5, float f6) {
        arcTo(f2, f3, f4, z2, z3, f5 + mPenX, f6 + mPenY);
    }

    private static void arcTo(float f2, float f3, float f4, boolean z2, boolean z3, float f5, float f6) {
        float f7;
        float f8;
        float f9;
        float f10;
        float f11 = mPenX;
        float f12 = mPenY;
        if (f3 == 0.0f) {
            f7 = f2 == 0.0f ? f6 - f12 : f2;
        } else {
            f7 = f3;
        }
        float fAbs = Math.abs(f7);
        float fAbs2 = Math.abs(f2 == 0.0f ? f5 - f11 : f2);
        if (fAbs2 == 0.0f || fAbs == 0.0f || (f5 == f11 && f6 == f12)) {
            lineTo(f5, f6);
            return;
        }
        float radians = (float) Math.toRadians(f4);
        double d2 = radians;
        float fCos = (float) Math.cos(d2);
        float fSin = (float) Math.sin(d2);
        float f13 = f5 - f11;
        float f14 = f6 - f12;
        float f15 = ((fSin * f14) / 2.0f) + ((fCos * f13) / 2.0f);
        float f16 = -fSin;
        float f17 = ((fCos * f14) / 2.0f) + ((f16 * f13) / 2.0f);
        float f18 = fAbs2 * fAbs2;
        float f19 = f18 * fAbs * fAbs;
        float f20 = fAbs * fAbs * f15 * f15;
        float f21 = f18 * f17 * f17;
        float f22 = (f19 - f21) - f20;
        if (f22 < 0.0f) {
            float fSqrt = (float) Math.sqrt(1.0f - (f22 / f19));
            fAbs2 *= fSqrt;
            float f23 = fAbs * fSqrt;
            f8 = f13 / 2.0f;
            f9 = f14 / 2.0f;
            f10 = f23;
        } else {
            float fSqrt2 = (float) Math.sqrt(f22 / (f21 + f20));
            if (z2 == z3) {
                fSqrt2 = -fSqrt2;
            }
            float f24 = (((-fSqrt2) * f17) * fAbs2) / fAbs;
            float f25 = ((fSqrt2 * f15) * fAbs) / fAbs2;
            f8 = ((fCos * f24) - (fSin * f25)) + (f13 / 2.0f);
            f9 = (f14 / 2.0f) + (f25 * fCos) + (f24 * fSin);
            f10 = fAbs;
        }
        float f26 = fCos / fAbs2;
        float f27 = fSin / fAbs2;
        float f28 = f16 / f10;
        float f29 = fCos / f10;
        float f30 = -f8;
        float f31 = -f9;
        float f32 = f10;
        float fAtan2 = (float) Math.atan2((f29 * f31) + (f28 * f30), (f27 * f31) + (f30 * f26));
        float f33 = f13 - f8;
        float f34 = f14 - f9;
        float fAtan3 = (float) Math.atan2((f29 * f34) + (f28 * f33), (f27 * f34) + (f26 * f33));
        float f35 = f8 + f11;
        float f36 = f9 + f12;
        float f37 = f13 + f11;
        float f38 = f14 + f12;
        setPenDown();
        mPivotX = f37;
        mPenX = f37;
        mPivotY = f38;
        mPenY = f38;
        if (fAbs2 != f32 || radians != 0) {
            arcToBezier(f35, f36, fAbs2, f32, fAtan2, fAtan3, z3, radians);
            return;
        }
        float degrees = (float) Math.toDegrees(fAtan2);
        float fAbs3 = Math.abs((degrees - ((float) Math.toDegrees(fAtan3))) % 360.0f);
        if (!z2 ? fAbs3 > 180.0f : fAbs3 < 180.0f) {
            fAbs3 = 360.0f - fAbs3;
        }
        if (!z3) {
            fAbs3 = -fAbs3;
        }
        float f39 = mScale;
        mPath.arcTo(new RectF((f35 - fAbs2) * f39, (f36 - fAbs2) * f39, (f35 + fAbs2) * f39, (f36 + fAbs2) * f39), degrees, fAbs3);
        elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point(f37, f38)}));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0067 A[LOOP:0: B:12:0x0065->B:13:0x0067, LOOP_END] */
    private static void arcToBezier(float f2, float f3, float f4, float f5, float f6, float f7, boolean z2, float f8) {
        double d2;
        int iCeil;
        float f9;
        float fTan;
        float fCos;
        float fSin;
        int i2;
        float f10 = f6;
        double d3 = f8;
        float fCos2 = (float) Math.cos(d3);
        float fSin2 = (float) Math.sin(d3);
        float f11 = fCos2 * f4;
        float f12 = (-fSin2) * f5;
        float f13 = fSin2 * f4;
        float f14 = fCos2 * f5;
        float f15 = f7 - f10;
        if (f15 >= 0.0f || !z2) {
            if (f15 > 0.0f && !z2) {
                d2 = ((double) f15) - 6.283185307179586d;
            }
            iCeil = (int) Math.ceil(Math.abs(round(((double) f15) / 1.5707963267948966d)));
            f9 = f15 / iCeil;
            fTan = (float) (Math.tan(f9 / 4.0f) * 1.3333333333333333d);
            double d4 = f10;
            fCos = (float) Math.cos(d4);
            fSin = (float) Math.sin(d4);
            i2 = 0;
            while (i2 < iCeil) {
                float f16 = fCos - (fTan * fSin);
                float f17 = (fCos * fTan) + fSin;
                float f18 = f10 + f9;
                double d5 = f18;
                float fCos3 = (float) Math.cos(d5);
                float fSin3 = (float) Math.sin(d5);
                float f19 = (fTan * fSin3) + fCos3;
                float f20 = fSin3 - (fTan * fCos3);
                float f21 = (f12 * f17) + (f11 * f16) + f2;
                float f22 = (f17 * f14) + (f16 * f13) + f3;
                float f23 = (f12 * f20) + (f11 * f19) + f2;
                float f24 = (f20 * f14) + (f19 * f13) + f3;
                float f25 = (f12 * fSin3) + (f11 * fCos3) + f2;
                float f26 = (f14 * fSin3) + (f13 * fCos3) + f3;
                Path path = mPath;
                float f27 = mScale;
                path.cubicTo(f21 * f27, f22 * f27, f23 * f27, f24 * f27, f25 * f27, f27 * f26);
                float f28 = f9;
                elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point(f21, f22), new Point(f23, f24), new Point(f25, f26)}));
                i2++;
                f10 = f18;
                f14 = f14;
                f9 = f28;
                f13 = f13;
                fSin = fSin3;
                fTan = fTan;
                f11 = f11;
                f12 = f12;
                iCeil = iCeil;
                fCos = fCos3;
            }
        }
        d2 = ((double) f15) + 6.283185307179586d;
        f15 = (float) d2;
        iCeil = (int) Math.ceil(Math.abs(round(((double) f15) / 1.5707963267948966d)));
        f9 = f15 / iCeil;
        fTan = (float) (Math.tan(f9 / 4.0f) * 1.3333333333333333d);
        double d6 = f10;
        fCos = (float) Math.cos(d6);
        fSin = (float) Math.sin(d6);
        i2 = 0;
        while (i2 < iCeil) {
            float f110 = fCos - (fTan * fSin);
            float f111 = (fCos * fTan) + fSin;
            float f112 = f10 + f9;
            double d7 = f112;
            float fCos4 = (float) Math.cos(d7);
            float fSin4 = (float) Math.sin(d7);
            float f113 = (fTan * fSin4) + fCos4;
            float f29 = fSin4 - (fTan * fCos4);
            float f210 = (f12 * f111) + (f11 * f110) + f2;
            float f211 = (f111 * f14) + (f110 * f13) + f3;
            float f212 = (f12 * f29) + (f11 * f113) + f2;
            float f213 = (f29 * f14) + (f113 * f13) + f3;
            float f214 = (f12 * fSin4) + (f11 * fCos4) + f2;
            float f215 = (f14 * fSin4) + (f13 * fCos4) + f3;
            Path path2 = mPath;
            float f216 = mScale;
            path2.cubicTo(f210 * f216, f211 * f216, f212 * f216, f213 * f216, f214 * f216, f216 * f215);
            float f217 = f9;
            elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point(f210, f211), new Point(f212, f213), new Point(f214, f215)}));
            i2++;
            f10 = f112;
            f14 = f14;
            f9 = f217;
            f13 = f13;
            fSin = fSin4;
            fTan = fTan;
            f11 = f11;
            f12 = f12;
            iCeil = iCeil;
            fCos = fCos4;
        }
    }

    private static void close() {
        if (mPenDown) {
            mPenX = mPenDownX;
            mPenY = mPenDownY;
            mPenDown = false;
            mPath.close();
            elements.add(new PathElement(ElementType.kCGPathElementCloseSubpath, new Point[]{new Point(mPenX, mPenY)}));
        }
    }

    private static void cubicTo(float f2, float f3, float f4, float f5, float f6, float f7) {
        setPenDown();
        mPenX = f6;
        mPenY = f7;
        Path path = mPath;
        float f8 = mScale;
        path.cubicTo(f2 * f8, f3 * f8, f4 * f8, f5 * f8, f6 * f8, f8 * f7);
        elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point(f2, f3), new Point(f4, f5), new Point(f6, f7)}));
    }

    private static void curve(float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = mPenX;
        float f9 = mPenY;
        curveTo(f2 + f8, f3 + f9, f4 + f8, f5 + f9, f6 + f8, f7 + f9);
    }

    private static void curveTo(float f2, float f3, float f4, float f5, float f6, float f7) {
        mPivotX = f4;
        mPivotY = f5;
        cubicTo(f2, f3, f4, f5, f6, f7);
    }

    private static boolean is_absolute(char c2) {
        return Character.isUpperCase(c2);
    }

    private static boolean is_cmd(char c2) {
        switch (c2) {
            case 'A':
            case 'C':
            case 'H':
            case 'L':
            case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
            case 'Q':
            case 'S':
            case 'T':
            case 'V':
            case 'Z':
            case 'a':
            case 'c':
            case 'h':
            case 'l':
            case 'm':
            case 'q':
            case 's':
            case 't':
            case 'v':
            case 'z':
                return true;
            default:
                return false;
        }
    }

    private static boolean is_number_start(char c2) {
        return (c2 >= '0' && c2 <= '9') || c2 == '.' || c2 == '-' || c2 == '+';
    }

    private static void line(float f2, float f3) {
        lineTo(f2 + mPenX, f3 + mPenY);
    }

    private static void lineTo(float f2, float f3) {
        setPenDown();
        mPenX = f2;
        mPivotX = f2;
        mPenY = f3;
        mPivotY = f3;
        Path path = mPath;
        float f4 = mScale;
        path.lineTo(f2 * f4, f4 * f3);
        elements.add(new PathElement(ElementType.kCGPathElementAddLineToPoint, new Point[]{new Point(f2, f3)}));
    }

    private static void move(float f2, float f3) {
        moveTo(f2 + mPenX, f3 + mPenY);
    }

    private static void moveTo(float f2, float f3) {
        mPenX = f2;
        mPivotX = f2;
        mPenDownX = f2;
        mPenY = f3;
        mPivotY = f3;
        mPenDownY = f3;
        Path path = mPath;
        float f4 = mScale;
        path.moveTo(f2 * f4, f4 * f3);
        elements.add(new PathElement(ElementType.kCGPathElementMoveToPoint, new Point[]{new Point(f2, f3)}));
    }

    public static Path parse(String str) {
        elements = new ArrayList<>();
        Path path = new Path();
        mPath = path;
        if (str == null) {
            return path;
        }
        f3337l = str.length();
        f3338s = str;
        f3336i = 0;
        mPenX = 0.0f;
        mPenY = 0.0f;
        mPivotX = 0.0f;
        mPivotY = 0.0f;
        mPenDownX = 0.0f;
        mPenDownY = 0.0f;
        mPenDown = false;
        char c2 = ' ';
        while (f3336i < f3337l) {
            skip_spaces();
            int i2 = f3336i;
            if (i2 >= f3337l) {
                return mPath;
            }
            boolean z2 = true;
            boolean z3 = c2 != ' ';
            char cCharAt = f3338s.charAt(i2);
            if (!z3 && cCharAt != 'M' && cCharAt != 'm') {
                throw new IllegalArgumentException(String.format("Unexpected character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt), Integer.valueOf(f3336i), f3338s));
            }
            if (is_cmd(cCharAt)) {
                f3336i++;
                z2 = false;
                c2 = cCharAt;
            } else {
                if (!is_number_start(cCharAt) || !z3) {
                    throw new IllegalArgumentException(String.format("Unexpected character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt), Integer.valueOf(f3336i), f3338s));
                }
                if (c2 == 'Z' || c2 == 'z') {
                    throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Unexpected number after 'z' (s=", f3338s, CrashDetailKeys.CLOSED_PARENTHESIS));
                }
                if (c2 == 'M' || c2 == 'm') {
                    c2 = is_absolute(c2) ? Matrix.MATRIX_TYPE_RANDOM_LT : 'l';
                } else {
                    z2 = false;
                }
            }
            boolean zIs_absolute = is_absolute(c2);
            switch (c2) {
                case 'A':
                    arcTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_flag(), parse_flag(), parse_list_number(), parse_list_number());
                    break;
                case 'C':
                    curveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 'H':
                    lineTo(parse_list_number(), mPenY);
                    break;
                case 'L':
                    lineTo(parse_list_number(), parse_list_number());
                    break;
                case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                    moveTo(parse_list_number(), parse_list_number());
                    break;
                case 'Q':
                    quadraticBezierCurveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 'S':
                    smoothCurveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 'T':
                    smoothQuadraticBezierCurveTo(parse_list_number(), parse_list_number());
                    break;
                case 'V':
                    lineTo(mPenX, parse_list_number());
                    break;
                case 'Z':
                case 'z':
                    close();
                    break;
                case 'a':
                    arc(parse_list_number(), parse_list_number(), parse_list_number(), parse_flag(), parse_flag(), parse_list_number(), parse_list_number());
                    break;
                case 'c':
                    curve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 'h':
                    line(parse_list_number(), 0.0f);
                    break;
                case 'l':
                    line(parse_list_number(), parse_list_number());
                    break;
                case 'm':
                    move(parse_list_number(), parse_list_number());
                    break;
                case 'q':
                    quadraticBezierCurve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 's':
                    smoothCurve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 't':
                    smoothQuadraticBezierCurve(parse_list_number(), parse_list_number());
                    break;
                case 'v':
                    line(0.0f, parse_list_number());
                    break;
                default:
                    throw new IllegalArgumentException(String.format("Unexpected comand '%c' (s=%s)", Character.valueOf(c2), f3338s));
            }
            if (z2) {
                c2 = zIs_absolute ? 'M' : 'm';
            }
        }
        return mPath;
    }

    private static boolean parse_flag() {
        skip_spaces();
        char cCharAt = f3338s.charAt(f3336i);
        if (cCharAt != '0' && cCharAt != '1') {
            throw new Error(String.format("Unexpected flag '%c' (i=%d, s=%s)", Character.valueOf(cCharAt), Integer.valueOf(f3336i), f3338s));
        }
        int i2 = f3336i + 1;
        f3336i = i2;
        if (i2 < f3337l && f3338s.charAt(i2) == ',') {
            f3336i++;
        }
        skip_spaces();
        return cCharAt == '1';
    }

    private static float parse_list_number() {
        if (f3336i == f3337l) {
            throw new Error(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Unexpected end (s=", f3338s, CrashDetailKeys.CLOSED_PARENTHESIS));
        }
        float f2 = parse_number();
        skip_spaces();
        parse_list_separator();
        return f2;
    }

    private static void parse_list_separator() {
        int i2 = f3336i;
        if (i2 >= f3337l || f3338s.charAt(i2) != ',') {
            return;
        }
        f3336i++;
    }

    private static float parse_number() {
        char cCharAt;
        skip_spaces();
        int i2 = f3336i;
        if (i2 == f3337l) {
            throw new Error(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Unexpected end (s=", f3338s, CrashDetailKeys.CLOSED_PARENTHESIS));
        }
        char cCharAt2 = f3338s.charAt(i2);
        if (cCharAt2 == '-' || cCharAt2 == '+') {
            int i3 = f3336i + 1;
            f3336i = i3;
            cCharAt2 = f3338s.charAt(i3);
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            skip_digits();
            int i4 = f3336i;
            if (i4 < f3337l) {
                cCharAt2 = f3338s.charAt(i4);
            }
        } else if (cCharAt2 != '.') {
            throw new IllegalArgumentException(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt2), Integer.valueOf(f3336i), f3338s));
        }
        if (cCharAt2 == '.') {
            f3336i++;
            skip_digits();
            int i5 = f3336i;
            if (i5 < f3337l) {
                cCharAt2 = f3338s.charAt(i5);
            }
        }
        if (cCharAt2 == 'e' || cCharAt2 == 'E') {
            int i6 = f3336i;
            if (i6 + 1 < f3337l && (cCharAt = f3338s.charAt(i6 + 1)) != 'm' && cCharAt != 'x') {
                int i7 = f3336i + 1;
                f3336i = i7;
                char cCharAt3 = f3338s.charAt(i7);
                if (cCharAt3 == '+' || cCharAt3 == '-') {
                    f3336i++;
                    skip_digits();
                } else {
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        throw new IllegalArgumentException(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt3), Integer.valueOf(f3336i), f3338s));
                    }
                    skip_digits();
                }
            }
        }
        String strSubstring = f3338s.substring(i2, f3336i);
        float f2 = Float.parseFloat(strSubstring);
        if (Float.isInfinite(f2) || Float.isNaN(f2)) {
            throw new IllegalArgumentException(String.format("Invalid number '%s' (start=%d, i=%d, s=%s)", strSubstring, Integer.valueOf(i2), Integer.valueOf(f3336i), f3338s));
        }
        return f2;
    }

    private static void quadraticBezierCurve(float f2, float f3, float f4, float f5) {
        float f6 = mPenX;
        float f7 = mPenY;
        quadraticBezierCurveTo(f2 + f6, f3 + f7, f4 + f6, f5 + f7);
    }

    private static void quadraticBezierCurveTo(float f2, float f3, float f4, float f5) {
        mPivotX = f2;
        mPivotY = f3;
        float f6 = f2 * 2.0f;
        float f7 = f3 * 2.0f;
        cubicTo((mPenX + f6) / 3.0f, (mPenY + f7) / 3.0f, (f4 + f6) / 3.0f, (f5 + f7) / 3.0f, f4, f5);
    }

    private static double round(double d2) {
        double dPow = Math.pow(10.0d, 4.0d);
        return Math.round(d2 * dPow) / dPow;
    }

    private static void setPenDown() {
        if (mPenDown) {
            return;
        }
        mPenDownX = mPenX;
        mPenDownY = mPenY;
        mPenDown = true;
    }

    private static void skip_digits() {
        while (true) {
            int i2 = f3336i;
            if (i2 >= f3337l || !Character.isDigit(f3338s.charAt(i2))) {
                return;
            } else {
                f3336i++;
            }
        }
    }

    private static void skip_spaces() {
        while (true) {
            int i2 = f3336i;
            if (i2 >= f3337l || !Character.isWhitespace(f3338s.charAt(i2))) {
                return;
            } else {
                f3336i++;
            }
        }
    }

    private static void smoothCurve(float f2, float f3, float f4, float f5) {
        float f6 = mPenX;
        float f7 = mPenY;
        smoothCurveTo(f2 + f6, f3 + f7, f4 + f6, f5 + f7);
    }

    private static void smoothCurveTo(float f2, float f3, float f4, float f5) {
        float f6 = (mPenX * 2.0f) - mPivotX;
        float f7 = (mPenY * 2.0f) - mPivotY;
        mPivotX = f2;
        mPivotY = f3;
        cubicTo(f6, f7, f2, f3, f4, f5);
    }

    private static void smoothQuadraticBezierCurve(float f2, float f3) {
        smoothQuadraticBezierCurveTo(f2 + mPenX, f3 + mPenY);
    }

    private static void smoothQuadraticBezierCurveTo(float f2, float f3) {
        quadraticBezierCurveTo((mPenX * 2.0f) - mPivotX, (mPenY * 2.0f) - mPivotY, f2, f3);
    }
}
