package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.browser.trusted.TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.LinearGradient$$ExternalSyntheticOutline0;
import com.amazon.geostudiogam.model.AttributeSummary$$ExternalSyntheticOutline0;
import com.amplifyframework.core.model.ModelIdentifier;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import io.ktor.util.date.GMTDateParser;
import java.util.ArrayList;
import org.bouncycastle.asn1.eac.EACTags;

/* JADX INFO: loaded from: classes13.dex */
public final class PathParser {
    private static final String LOGTAG = "PathParser";

    public static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;
    }

    public static class PathDataNode {
        private final float[] mParams;
        private char mType;

        public PathDataNode(char c2, float[] fArr) {
            this.mType = c2;
            this.mParams = fArr;
        }

        public PathDataNode(PathDataNode pathDataNode) {
            this.mType = pathDataNode.mType;
            float[] fArr = pathDataNode.mParams;
            this.mParams = PathParser.copyOfRange(fArr, 0, fArr.length);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void addCommand(Path path, float[] fArr, char c2, char c3, float[] fArr2) {
            int i2;
            int i3;
            boolean z2;
            boolean z3;
            char c4;
            char c5;
            int i4;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            Path path2 = path;
            boolean z4 = false;
            float f15 = fArr[0];
            boolean z5 = true;
            float f16 = fArr[1];
            char c6 = 2;
            float f17 = fArr[2];
            char c7 = 3;
            float f18 = fArr[3];
            float f19 = fArr[4];
            float f20 = fArr[5];
            switch (c3) {
                case 'A':
                case 'a':
                    i2 = 7;
                    i3 = i2;
                    break;
                case 'C':
                case 'c':
                    i2 = 6;
                    i3 = i2;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i3 = 1;
                    break;
                case 'L':
                case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                case 'T':
                case 'l':
                case 'm':
                case 't':
                default:
                    i3 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i3 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f19, f20);
                    f15 = f19;
                    f17 = f15;
                    f16 = f20;
                    f18 = f16;
                    i3 = 2;
                    break;
            }
            float f21 = f15;
            float f22 = f16;
            float f23 = f19;
            float f24 = f20;
            int i5 = 0;
            char c8 = c2;
            while (i5 < fArr2.length) {
                if (c3 == 'A') {
                    z2 = z4;
                    z3 = z5;
                    c4 = c6;
                    c5 = c7;
                    i4 = i5;
                    int i6 = i4 + 5;
                    int i7 = i4 + 6;
                    drawArc(path, f21, f22, fArr2[i6], fArr2[i7], fArr2[i4], fArr2[i4 + 1], fArr2[i4 + 2], fArr2[i4 + 3] != 0.0f ? z3 : z2, fArr2[i4 + 4] != 0 ? z3 : z2);
                    f17 = fArr2[i6];
                    f21 = f17;
                    f18 = fArr2[i7];
                    f22 = f18;
                } else if (c3 == 'C') {
                    z2 = z4;
                    z3 = z5;
                    c4 = c6;
                    c5 = c7;
                    i4 = i5;
                    int i8 = i4 + 2;
                    int i9 = i4 + 3;
                    int i10 = i4 + 4;
                    int i11 = i4 + 5;
                    path2.cubicTo(fArr2[i4], fArr2[i4 + 1], fArr2[i8], fArr2[i9], fArr2[i10], fArr2[i11]);
                    float f25 = fArr2[i10];
                    float f26 = fArr2[i11];
                    float f27 = fArr2[i8];
                    float f28 = fArr2[i9];
                    f21 = f25;
                    f22 = f26;
                    f18 = f28;
                    f17 = f27;
                } else if (c3 != 'H') {
                    if (c3 != 'Q') {
                        z2 = z4;
                        if (c3 == 'V') {
                            z3 = z5;
                            c4 = c6;
                            c5 = c7;
                            i4 = i5;
                            path2.lineTo(f21, fArr2[i4]);
                            f4 = fArr2[i4];
                        } else if (c3 != 'a') {
                            if (c3 != 'c') {
                                z3 = z5;
                                if (c3 != 'h') {
                                    if (c3 != 'q') {
                                        c4 = c6;
                                        if (c3 != 'v') {
                                            if (c3 != 'L') {
                                                if (c3 != 'M') {
                                                    c5 = c7;
                                                    if (c3 == 'S') {
                                                        if (c8 == 'c' || c8 == 's' || c8 == 'C' || c8 == 'S') {
                                                            f21 = (f21 * 2.0f) - f17;
                                                            f22 = (f22 * 2.0f) - f18;
                                                        }
                                                        float f29 = f21;
                                                        float f30 = f22;
                                                        int i12 = i5 + 1;
                                                        int i13 = i5 + 2;
                                                        int i14 = i5 + 3;
                                                        path2.cubicTo(f29, f30, fArr2[i5], fArr2[i12], fArr2[i13], fArr2[i14]);
                                                        f2 = fArr2[i5];
                                                        f3 = fArr2[i12];
                                                        f21 = fArr2[i13];
                                                        f22 = fArr2[i14];
                                                        i4 = i5;
                                                    } else if (c3 == 'T') {
                                                        if (c8 == 'q' || c8 == 't' || c8 == 'Q' || c8 == 'T') {
                                                            f21 = (f21 * 2.0f) - f17;
                                                            f22 = (f22 * 2.0f) - f18;
                                                        }
                                                        int i15 = i5 + 1;
                                                        path2.quadTo(f21, f22, fArr2[i5], fArr2[i15]);
                                                        float f31 = fArr2[i5];
                                                        f4 = fArr2[i15];
                                                        f17 = f21;
                                                        f18 = f22;
                                                        i4 = i5;
                                                        f21 = f31;
                                                    } else if (c3 == 'l') {
                                                        int i16 = i5 + 1;
                                                        path2.rLineTo(fArr2[i5], fArr2[i16]);
                                                        f21 += fArr2[i5];
                                                        f8 = fArr2[i16];
                                                    } else if (c3 == 'm') {
                                                        float f32 = fArr2[i5];
                                                        f21 += f32;
                                                        float f33 = fArr2[i5 + 1];
                                                        f22 += f33;
                                                        if (i5 > 0) {
                                                            path2.rLineTo(f32, f33);
                                                        } else {
                                                            path2.rMoveTo(f32, f33);
                                                            f23 = f21;
                                                        }
                                                    } else if (c3 == 's') {
                                                        if (c8 == 'c' || c8 == 's' || c8 == 'C' || c8 == 'S') {
                                                            f11 = f22 - f18;
                                                            f12 = f21 - f17;
                                                        } else {
                                                            f12 = 0.0f;
                                                            f11 = 0.0f;
                                                        }
                                                        int i17 = i5 + 1;
                                                        int i18 = i5 + 2;
                                                        int i19 = i5 + 3;
                                                        path2.rCubicTo(f12, f11, fArr2[i5], fArr2[i17], fArr2[i18], fArr2[i19]);
                                                        f5 = fArr2[i5] + f21;
                                                        f6 = fArr2[i17] + f22;
                                                        f21 += fArr2[i18];
                                                        f7 = fArr2[i19];
                                                    } else if (c3 == 't') {
                                                        if (c8 == 'q' || c8 == 't' || c8 == 'Q' || c8 == 'T') {
                                                            f13 = f21 - f17;
                                                            f14 = f22 - f18;
                                                        } else {
                                                            f14 = 0.0f;
                                                            f13 = 0.0f;
                                                        }
                                                        int i20 = i5 + 1;
                                                        path2.rQuadTo(f13, f14, fArr2[i5], fArr2[i20]);
                                                        float f34 = f13 + f21;
                                                        float f35 = f14 + f22;
                                                        f21 += fArr2[i5];
                                                        f22 += fArr2[i20];
                                                        f18 = f35;
                                                        f17 = f34;
                                                    }
                                                } else {
                                                    c5 = c7;
                                                    f9 = fArr2[i5];
                                                    f10 = fArr2[i5 + 1];
                                                    if (i5 > 0) {
                                                        path2.lineTo(f9, f10);
                                                    } else {
                                                        path2.moveTo(f9, f10);
                                                        f21 = f9;
                                                        f23 = f21;
                                                        f22 = f10;
                                                    }
                                                }
                                                f24 = f22;
                                            } else {
                                                c5 = c7;
                                                int i21 = i5 + 1;
                                                path2.lineTo(fArr2[i5], fArr2[i21]);
                                                f9 = fArr2[i5];
                                                f10 = fArr2[i21];
                                            }
                                            f21 = f9;
                                            f22 = f10;
                                        } else {
                                            c5 = c7;
                                            path2.rLineTo(0.0f, fArr2[i5]);
                                            f8 = fArr2[i5];
                                        }
                                        f22 += f8;
                                    } else {
                                        c4 = c6;
                                        c5 = c7;
                                        int i22 = i5 + 1;
                                        int i23 = i5 + 2;
                                        int i24 = i5 + 3;
                                        path2.rQuadTo(fArr2[i5], fArr2[i22], fArr2[i23], fArr2[i24]);
                                        f5 = fArr2[i5] + f21;
                                        f6 = fArr2[i22] + f22;
                                        f21 += fArr2[i23];
                                        f7 = fArr2[i24];
                                    }
                                    f22 += f7;
                                    f17 = f5;
                                    f18 = f6;
                                } else {
                                    c4 = c6;
                                    c5 = c7;
                                    path2.rLineTo(fArr2[i5], 0.0f);
                                    f21 += fArr2[i5];
                                }
                            } else {
                                z3 = z5;
                                c4 = c6;
                                c5 = c7;
                                int i25 = i5 + 2;
                                int i26 = i5 + 3;
                                int i27 = i5 + 4;
                                int i28 = i5 + 5;
                                path2.rCubicTo(fArr2[i5], fArr2[i5 + 1], fArr2[i25], fArr2[i26], fArr2[i27], fArr2[i28]);
                                float f36 = fArr2[i25] + f21;
                                float f37 = fArr2[i26] + f22;
                                f21 += fArr2[i27];
                                f22 += fArr2[i28];
                                f17 = f36;
                                f18 = f37;
                            }
                            i4 = i5;
                        } else {
                            z3 = z5;
                            c4 = c6;
                            c5 = c7;
                            int i29 = i5 + 5;
                            int i30 = i5 + 6;
                            i4 = i5;
                            float f38 = f21;
                            drawArc(path, f38, f22, fArr2[i29] + f21, fArr2[i30] + f22, fArr2[i5], fArr2[i5 + 1], fArr2[i5 + 2], fArr2[i5 + 3] != 0.0f ? z3 : z2, fArr2[i5 + 4] != 0 ? z3 : z2);
                            f21 = f38 + fArr2[i29];
                            f22 += fArr2[i30];
                            f17 = f21;
                            f18 = f22;
                        }
                        f22 = f4;
                    } else {
                        z2 = z4;
                        z3 = z5;
                        c4 = c6;
                        c5 = c7;
                        i4 = i5;
                        int i31 = i4 + 1;
                        int i32 = i4 + 2;
                        int i33 = i4 + 3;
                        path2.quadTo(fArr2[i4], fArr2[i31], fArr2[i32], fArr2[i33]);
                        f2 = fArr2[i4];
                        f3 = fArr2[i31];
                        f21 = fArr2[i32];
                        f22 = fArr2[i33];
                    }
                    f17 = f2;
                    f18 = f3;
                } else {
                    z2 = z4;
                    z3 = z5;
                    c4 = c6;
                    c5 = c7;
                    i4 = i5;
                    path2.lineTo(fArr2[i4], f22);
                    f21 = fArr2[i4];
                }
                i5 = i4 + i3;
                path2 = path;
                c8 = c3;
                z4 = z2;
                z5 = z3;
                c6 = c4;
                c7 = c5;
            }
            fArr[z4 ? 1 : 0] = f21;
            fArr[z5 ? 1 : 0] = f22;
            fArr[c6] = f17;
            fArr[c7] = f18;
            fArr[4] = f23;
            fArr[5] = f24;
        }

        private static void arcToBezier(Path path, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10) {
            int iCeil = (int) Math.ceil(Math.abs((d10 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d8);
            double dSin = Math.sin(d8);
            double dCos2 = Math.cos(d9);
            double dSin2 = Math.sin(d9);
            double d11 = d4;
            double d12 = -d11;
            double d13 = d12 * dCos;
            double d14 = d5 * dSin;
            double d15 = (d13 * dSin2) - (d14 * dCos2);
            double d16 = d12 * dSin;
            double d17 = d5 * dCos;
            double d18 = (dCos2 * d17) + (dSin2 * d16);
            double d19 = d10 / ((double) iCeil);
            double d20 = d18;
            double d21 = d15;
            int i2 = 0;
            double d22 = d6;
            double d23 = d7;
            double d24 = d9;
            while (i2 < iCeil) {
                double d25 = d24 + d19;
                double dSin3 = Math.sin(d25);
                double dCos3 = Math.cos(d25);
                double d26 = dCos;
                double dM = LinearGradient$$ExternalSyntheticOutline0.m(d11, d26, dCos3, d2) - (d14 * dSin3);
                double d27 = dSin;
                double dM2 = (d17 * dSin3) + LinearGradient$$ExternalSyntheticOutline0.m(d4, d27, dCos3, d3);
                double d28 = (d13 * dSin3) - (d14 * dCos3);
                double d29 = (dCos3 * d17) + (dSin3 * d16);
                double d30 = d25 - d24;
                double dTan = Math.tan(d30 / 2.0d);
                double dSqrt = ((Math.sqrt(LinearGradient$$ExternalSyntheticOutline0.m(dTan, 3.0d, dTan, 4.0d)) - 1.0d) * Math.sin(d30)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) ((d21 * dSqrt) + d22), (float) ((d20 * dSqrt) + d23), (float) (dM - (dSqrt * d28)), (float) (dM2 - (dSqrt * d29)), (float) dM, (float) dM2);
                i2++;
                d11 = d4;
                d19 = d19;
                d22 = dM;
                iCeil = iCeil;
                d16 = d16;
                d24 = d25;
                d20 = d29;
                d21 = d28;
                dCos = d26;
                d23 = dM2;
                dSin = d27;
            }
        }

        private static void drawArc(Path path, float f2, float f3, float f4, float f5, float f6, float f7, float f8, boolean z2, boolean z3) {
            double d2;
            double d3;
            double radians = Math.toRadians(f8);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d4 = f2;
            double d5 = f3;
            double d6 = f6;
            double d7 = ((d5 * dSin) + (d4 * dCos)) / d6;
            double d8 = f7;
            double d9 = ((d5 * dCos) + (((double) (-f2)) * dSin)) / d8;
            double d10 = f5;
            double dM = AttributeSummary$$ExternalSyntheticOutline0.m(d10, dSin, ((double) f4) * dCos, d6);
            double dM2 = AttributeSummary$$ExternalSyntheticOutline0.m(d10, dCos, ((double) (-f4)) * dSin, d8);
            double d11 = d7 - dM;
            double d12 = d9 - dM2;
            double d13 = (d7 + dM) / 2.0d;
            double d14 = (d9 + dM2) / 2.0d;
            double d15 = (d12 * d12) + (d11 * d11);
            if (d15 == 0.0d) {
                Log.w(PathParser.LOGTAG, " Points are coincident");
                return;
            }
            double d16 = (1.0d / d15) - 0.25d;
            if (d16 < 0.0d) {
                Log.w(PathParser.LOGTAG, "Points are too far apart " + d15);
                float fSqrt = (float) (Math.sqrt(d15) / 1.99999d);
                drawArc(path, f2, f3, f4, f5, f6 * fSqrt, fSqrt * f7, f8, z2, z3);
                return;
            }
            double dSqrt = Math.sqrt(d16);
            double d17 = d11 * dSqrt;
            double d18 = dSqrt * d12;
            if (z2 == z3) {
                d2 = d13 - d18;
                d3 = d14 + d17;
            } else {
                d2 = d13 + d18;
                d3 = d14 - d17;
            }
            double dAtan2 = Math.atan2(d9 - d3, d7 - d2);
            double dAtan3 = Math.atan2(dM2 - d3, dM - d2) - dAtan2;
            if (z3 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d19 = d2 * d6;
            double d20 = d3 * d8;
            arcToBezier(path, (d19 * dCos) - (d20 * dSin), (d20 * dCos) + (d19 * dSin), d6, d8, d4, d5, radians, dAtan2, dAtan3);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
            PathParser.nodesToPath(pathDataNodeArr, path);
        }

        public float[] getParams() {
            return this.mParams;
        }

        public char getType() {
            return this.mType;
        }

        public void interpolatePathDataNode(PathDataNode pathDataNode, PathDataNode pathDataNode2, float f2) {
            this.mType = pathDataNode.mType;
            int i2 = 0;
            while (true) {
                float[] fArr = pathDataNode.mParams;
                if (i2 >= fArr.length) {
                    return;
                }
                this.mParams[i2] = (pathDataNode2.mParams[i2] * f2) + ((1.0f - f2) * fArr[i2]);
                i2++;
            }
        }
    }

    private PathParser() {
    }

    private static void addNode(ArrayList<PathDataNode> arrayList, char c2, float[] fArr) {
        arrayList.add(new PathDataNode(c2, fArr));
    }

    public static boolean canMorph(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr.length != pathDataNodeArr2.length) {
            return false;
        }
        for (int i2 = 0; i2 < pathDataNodeArr.length; i2++) {
            if (pathDataNodeArr[i2].mType != pathDataNodeArr2[i2].mType || pathDataNodeArr[i2].mParams.length != pathDataNodeArr2[i2].mParams.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] copyOfRange(float[] fArr, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i2 < 0 || i2 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i4 = i3 - i2;
        int iMin = Math.min(i4, length - i2);
        float[] fArr2 = new float[i4];
        System.arraycopy(fArr, i2, fArr2, 0, iMin);
        return fArr2;
    }

    public static PathDataNode[] createNodesFromPathData(String str) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        int i3 = 1;
        while (i3 < str.length()) {
            int iNextStart = nextStart(str, i3);
            String strTrim = str.substring(i2, iNextStart).trim();
            if (!strTrim.isEmpty()) {
                addNode(arrayList, strTrim.charAt(0), getFloats(strTrim));
            }
            i2 = iNextStart;
            i3 = iNextStart + 1;
        }
        if (i3 - i2 == 1 && i2 < str.length()) {
            addNode(arrayList, str.charAt(i2), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[0]);
    }

    public static Path createPathFromPathData(String str) {
        Path path = new Path();
        try {
            PathDataNode.nodesToPath(createNodesFromPathData(str), path);
            return path;
        } catch (RuntimeException e2) {
            throw new RuntimeException(TrustedWebActivityServiceConnection$$ExternalSyntheticOutline0.m("Error in parsing ", str), e2);
        }
    }

    public static PathDataNode[] deepCopyNodes(PathDataNode[] pathDataNodeArr) {
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i2 = 0; i2 < pathDataNodeArr.length; i2++) {
            pathDataNodeArr2[i2] = new PathDataNode(pathDataNodeArr[i2]);
        }
        return pathDataNodeArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    private static void extract(String str, int i2, ExtractFloatResult extractFloatResult) {
        extractFloatResult.mEndWithNegOrDot = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        for (int i3 = i2; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == ' ') {
                z2 = false;
                z4 = true;
            } else if (cCharAt != 'E' && cCharAt != 'e') {
                switch (cCharAt) {
                    case ',':
                        z2 = false;
                        z4 = true;
                        break;
                    case '-':
                        if (i3 == i2 || z2) {
                            z2 = false;
                        } else {
                            extractFloatResult.mEndWithNegOrDot = true;
                            z2 = false;
                            z4 = true;
                        }
                        break;
                    case '.':
                        if (z3) {
                            extractFloatResult.mEndWithNegOrDot = true;
                            z2 = false;
                            z4 = true;
                        } else {
                            z2 = false;
                            z3 = true;
                        }
                        break;
                    default:
                        z2 = false;
                        break;
                }
            } else {
                z2 = true;
            }
            if (z4) {
                extractFloatResult.mEndPosition = i3;
            }
        }
        extractFloatResult.mEndPosition = i3;
    }

    private static float[] getFloats(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            int i2 = 1;
            int i3 = 0;
            while (i2 < length) {
                extract(str, i2, extractFloatResult);
                int i4 = extractFloatResult.mEndPosition;
                if (i2 < i4) {
                    fArr[i3] = Float.parseFloat(str.substring(i2, i4));
                    i3++;
                }
                i2 = extractFloatResult.mEndWithNegOrDot ? i4 : i4 + 1;
            }
            return copyOfRange(fArr, 0, i3);
        } catch (NumberFormatException e2) {
            throw new RuntimeException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("error in parsing \"", str, ModelIdentifier.Helper.PRIMARY_KEY_ENCAPSULATE_CHAR), e2);
        }
    }

    public static void interpolatePathDataNodes(PathDataNode[] pathDataNodeArr, float f2, PathDataNode[] pathDataNodeArr2, PathDataNode[] pathDataNodeArr3) {
        if (!interpolatePathDataNodes(pathDataNodeArr, pathDataNodeArr2, pathDataNodeArr3, f2)) {
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static boolean interpolatePathDataNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2, PathDataNode[] pathDataNodeArr3, float f2) {
        if (pathDataNodeArr.length != pathDataNodeArr2.length || pathDataNodeArr2.length != pathDataNodeArr3.length) {
            throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
        }
        if (!canMorph(pathDataNodeArr2, pathDataNodeArr3)) {
            return false;
        }
        for (int i2 = 0; i2 < pathDataNodeArr.length; i2++) {
            pathDataNodeArr[i2].interpolatePathDataNode(pathDataNodeArr2[i2], pathDataNodeArr3[i2], f2);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    private static int nextStart(String str, int i2) {
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                    continue;
                } else if (cCharAt != 'e' && cCharAt != 'E') {
                    break;
                }
            } else if (cCharAt != 'e') {
                continue;
            }
            i2++;
        }
        return i2;
    }

    public static void nodesToPath(PathDataNode[] pathDataNodeArr, Path path) {
        float[] fArr = new float[6];
        char c2 = GMTDateParser.MINUTES;
        for (PathDataNode pathDataNode : pathDataNodeArr) {
            PathDataNode.addCommand(path, fArr, c2, pathDataNode.mType, pathDataNode.mParams);
            c2 = pathDataNode.mType;
        }
    }

    public static void updateNodes(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        for (int i2 = 0; i2 < pathDataNodeArr2.length; i2++) {
            pathDataNodeArr[i2].mType = pathDataNodeArr2[i2].mType;
            for (int i3 = 0; i3 < pathDataNodeArr2[i2].mParams.length; i3++) {
                pathDataNodeArr[i2].mParams[i3] = pathDataNodeArr2[i2].mParams[i3];
            }
        }
    }
}
