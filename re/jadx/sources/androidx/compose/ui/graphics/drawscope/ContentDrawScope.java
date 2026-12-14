package androidx.compose.ui.graphics.drawscope;

import androidx.annotation.FloatRange;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.DpRect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ContentDrawScope.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawContent", "", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ContentDrawScope extends DrawScope {

    /* JADX INFO: compiled from: ContentDrawScope.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: drawImage-AZ2fEMs, reason: not valid java name */
        public static void m7131drawImageAZ2fEMs(ContentDrawScope contentDrawScope, ImageBitmap imageBitmap, long j2, long j3, long j4, long j5, @FloatRange(from = 0.0d, to = 1.0d) float f2, DrawStyle drawStyle, ColorFilter colorFilter, int i2, int i3) {
            ContentDrawScope.super.mo7087drawImageAZ2fEMs(imageBitmap, j2, j3, j4, j5, f2, drawStyle, colorFilter, i2, i3);
        }

        @Deprecated
        /* JADX INFO: renamed from: getCenter-F1C5BW0, reason: not valid java name */
        public static long m7132getCenterF1C5BW0(ContentDrawScope contentDrawScope) {
            return ContentDrawScope.super.mo7184getCenterF1C5BW0();
        }

        @Deprecated
        /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
        public static long m7133getSizeNHjbRc(ContentDrawScope contentDrawScope) {
            return ContentDrawScope.super.mo7185getSizeNHjbRc();
        }

        @Deprecated
        /* JADX INFO: renamed from: record-JVtK1S4, reason: not valid java name */
        public static void m7134recordJVtK1S4(ContentDrawScope contentDrawScope, GraphicsLayer graphicsLayer, long j2, Function1<? super DrawScope, Unit> function1) {
            ContentDrawScope.super.mo7186recordJVtK1S4(graphicsLayer, j2, function1);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m7135roundToPxR2X_6o(ContentDrawScope contentDrawScope, long j2) {
            return ContentDrawScope.super.mo656roundToPxR2X_6o(j2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m7136roundToPx0680j_4(ContentDrawScope contentDrawScope, float f2) {
            return ContentDrawScope.super.mo657roundToPx0680j_4(f2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m7137toDpGaN1DYA(ContentDrawScope contentDrawScope, long j2) {
            return ContentDrawScope.super.mo658toDpGaN1DYA(j2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m7138toDpu2uoSUM(ContentDrawScope contentDrawScope, float f2) {
            return ContentDrawScope.super.mo659toDpu2uoSUM(f2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m7139toDpu2uoSUM(ContentDrawScope contentDrawScope, int i2) {
            return ContentDrawScope.super.mo660toDpu2uoSUM(i2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m7140toDpSizekrfVVM(ContentDrawScope contentDrawScope, long j2) {
            return ContentDrawScope.super.mo661toDpSizekrfVVM(j2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m7141toPxR2X_6o(ContentDrawScope contentDrawScope, long j2) {
            return ContentDrawScope.super.mo662toPxR2X_6o(j2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m7142toPx0680j_4(ContentDrawScope contentDrawScope, float f2) {
            return ContentDrawScope.super.mo663toPx0680j_4(f2);
        }

        @Stable
        @Deprecated
        public static Rect toRect(ContentDrawScope contentDrawScope, DpRect dpRect) {
            return ContentDrawScope.super.toRect(dpRect);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m7143toSizeXkaWNTQ(ContentDrawScope contentDrawScope, long j2) {
            return ContentDrawScope.super.mo664toSizeXkaWNTQ(j2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m7144toSp0xMU5do(ContentDrawScope contentDrawScope, float f2) {
            return ContentDrawScope.super.mo665toSp0xMU5do(f2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m7145toSpkPz2Gy4(ContentDrawScope contentDrawScope, float f2) {
            return ContentDrawScope.super.mo666toSpkPz2Gy4(f2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m7146toSpkPz2Gy4(ContentDrawScope contentDrawScope, int i2) {
            return ContentDrawScope.super.mo667toSpkPz2Gy4(i2);
        }
    }

    void drawContent();
}
