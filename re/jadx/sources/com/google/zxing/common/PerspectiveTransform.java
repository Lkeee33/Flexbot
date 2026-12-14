package com.google.zxing.common;

import androidx.camera.core.impl.utils.Exif$$ExternalSyntheticOutline0;

/* JADX INFO: loaded from: classes15.dex */
public final class PerspectiveTransform {
    public final float a11;
    public final float a12;
    public final float a13;
    public final float a21;
    public final float a22;
    public final float a23;
    public final float a31;
    public final float a32;
    public final float a33;

    public PerspectiveTransform(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        this.a11 = f2;
        this.a12 = f5;
        this.a13 = f8;
        this.a21 = f3;
        this.a22 = f6;
        this.a23 = f9;
        this.a31 = f4;
        this.a32 = f7;
        this.a33 = f10;
    }

    public static PerspectiveTransform quadrilateralToQuadrilateral(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        PerspectiveTransform perspectiveTransformQuadrilateralToSquare = quadrilateralToSquare(f2, f3, f4, f5, f6, f7, f8, f9);
        PerspectiveTransform perspectiveTransformSquareToQuadrilateral = squareToQuadrilateral(f10, f11, f12, f13, f14, f15, f16, f17);
        float f18 = perspectiveTransformSquareToQuadrilateral.a11;
        float f19 = perspectiveTransformQuadrilateralToSquare.a11;
        float f20 = perspectiveTransformSquareToQuadrilateral.a21;
        float f21 = perspectiveTransformQuadrilateralToSquare.a12;
        float f22 = perspectiveTransformSquareToQuadrilateral.a31;
        float f23 = perspectiveTransformQuadrilateralToSquare.a13;
        float f24 = (f22 * f23) + (f20 * f21) + (f18 * f19);
        float f25 = perspectiveTransformQuadrilateralToSquare.a21;
        float f26 = perspectiveTransformQuadrilateralToSquare.a22;
        float f27 = perspectiveTransformQuadrilateralToSquare.a23;
        float f28 = (f22 * f27) + (f20 * f26) + (f18 * f25);
        float f29 = perspectiveTransformQuadrilateralToSquare.a31;
        float f30 = perspectiveTransformQuadrilateralToSquare.a32;
        float f31 = perspectiveTransformQuadrilateralToSquare.a33;
        float f32 = f22 * f31;
        float f33 = f32 + (f20 * f30) + (f18 * f29);
        float f34 = perspectiveTransformSquareToQuadrilateral.a12;
        float f35 = perspectiveTransformSquareToQuadrilateral.a22;
        float f36 = perspectiveTransformSquareToQuadrilateral.a32;
        float f37 = (f36 * f23) + (f35 * f21) + (f34 * f19);
        float f38 = (f36 * f27) + (f35 * f26) + (f34 * f25);
        float f39 = f36 * f31;
        float f40 = f39 + (f35 * f30) + (f34 * f29);
        float f41 = perspectiveTransformSquareToQuadrilateral.a13;
        float f42 = perspectiveTransformSquareToQuadrilateral.a23;
        float f43 = f21 * f42;
        float f44 = perspectiveTransformSquareToQuadrilateral.a33;
        return new PerspectiveTransform(f24, f28, f33, f37, f38, f40, (f23 * f44) + f43 + (f19 * f41), (f27 * f44) + (f26 * f42) + (f25 * f41), (f44 * f31) + (f42 * f30) + (f41 * f29));
    }

    public static PerspectiveTransform quadrilateralToSquare(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        PerspectiveTransform perspectiveTransformSquareToQuadrilateral = squareToQuadrilateral(f2, f3, f4, f5, f6, f7, f8, f9);
        float f10 = perspectiveTransformSquareToQuadrilateral.a22;
        float f11 = perspectiveTransformSquareToQuadrilateral.a33;
        float f12 = perspectiveTransformSquareToQuadrilateral.a23;
        float f13 = perspectiveTransformSquareToQuadrilateral.a32;
        float f14 = (f10 * f11) - (f12 * f13);
        float f15 = perspectiveTransformSquareToQuadrilateral.a31;
        float f16 = perspectiveTransformSquareToQuadrilateral.a21;
        float f17 = (f12 * f15) - (f16 * f11);
        float f18 = (f16 * f13) - (f10 * f15);
        float f19 = perspectiveTransformSquareToQuadrilateral.a13;
        float f20 = perspectiveTransformSquareToQuadrilateral.a12;
        float f21 = perspectiveTransformSquareToQuadrilateral.a11;
        return new PerspectiveTransform(f14, f17, f18, (f19 * f13) - (f20 * f11), (f11 * f21) - (f19 * f15), (f15 * f20) - (f13 * f21), (f20 * f12) - (f19 * f10), (f19 * f16) - (f12 * f21), (f21 * f10) - (f20 * f16));
    }

    public static PerspectiveTransform squareToQuadrilateral(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        float f10 = ((f2 - f4) + f6) - f8;
        float f11 = ((f3 - f5) + f7) - f9;
        if (f10 == 0.0f && f11 == 0.0f) {
            return new PerspectiveTransform(f4 - f2, f6 - f4, f2, f5 - f3, f7 - f5, f3, 0.0f, 0.0f, 1.0f);
        }
        float f12 = f4 - f6;
        float f13 = f8 - f6;
        float f14 = f5 - f7;
        float f15 = f9 - f7;
        float f16 = (f12 * f15) - (f13 * f14);
        float fM = Exif$$ExternalSyntheticOutline0.m(f13, f11, f15 * f10, f16);
        float fM2 = Exif$$ExternalSyntheticOutline0.m(f10, f14, f12 * f11, f16);
        return new PerspectiveTransform((fM * f4) + (f4 - f2), (fM2 * f8) + (f8 - f2), f2, (fM * f5) + (f5 - f3), (fM2 * f9) + (f9 - f3), f3, fM, fM2, 1.0f);
    }
}
