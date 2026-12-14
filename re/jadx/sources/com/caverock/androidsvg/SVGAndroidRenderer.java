package com.caverock.androidsvg;

import a.D$$ExternalSyntheticOutline1;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Base64;
import android.util.Log;
import com.amazon.geo.mapsv2.metrics.MapsClientInterceptor;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazonaws.services.s3.internal.Constants;
import com.facebook.react.devsupport.CxxInspectorPackagerConnection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: loaded from: classes27.dex */
public final class SVGAndroidRenderer {
    private static final float BEZIER_ARC_FACTOR = 0.5522848f;
    private static final String DEFAULT_FONT_FAMILY = "serif";
    public static final float LUMINANCE_TO_ALPHA_BLUE = 0.0722f;
    public static final float LUMINANCE_TO_ALPHA_GREEN = 0.7151f;
    public static final float LUMINANCE_TO_ALPHA_RED = 0.2127f;
    private static final String TAG = "SVGAndroidRenderer";
    private static HashSet<String> supportedFeatures;
    public final Canvas canvas;
    public SVG document;
    public Stack<Matrix> matrixStack;
    public Stack<SVG.SvgContainer> parentStack;
    public RendererState state;
    public Stack<RendererState> stateStack;

    /* JADX INFO: renamed from: com.caverock.androidsvg.SVGAndroidRenderer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$caverock$androidsvg$PreserveAspectRatio$Alignment;
        static final /* synthetic */ int[] $SwitchMap$com$caverock$androidsvg$SVG$Style$LineCap;
        static final /* synthetic */ int[] $SwitchMap$com$caverock$androidsvg$SVG$Style$LineJoin;

        static {
            int[] iArr = new int[SVG.Style.LineJoin.values().length];
            $SwitchMap$com$caverock$androidsvg$SVG$Style$LineJoin = iArr;
            try {
                iArr[SVG.Style.LineJoin.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVG$Style$LineJoin[SVG.Style.LineJoin.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVG$Style$LineJoin[SVG.Style.LineJoin.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[SVG.Style.LineCap.values().length];
            $SwitchMap$com$caverock$androidsvg$SVG$Style$LineCap = iArr2;
            try {
                iArr2[SVG.Style.LineCap.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVG$Style$LineCap[SVG.Style.LineCap.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$SVG$Style$LineCap[SVG.Style.LineCap.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[PreserveAspectRatio.Alignment.values().length];
            $SwitchMap$com$caverock$androidsvg$PreserveAspectRatio$Alignment = iArr3;
            try {
                iArr3[PreserveAspectRatio.Alignment.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$PreserveAspectRatio$Alignment[PreserveAspectRatio.Alignment.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$PreserveAspectRatio$Alignment[PreserveAspectRatio.Alignment.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$PreserveAspectRatio$Alignment[PreserveAspectRatio.Alignment.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$PreserveAspectRatio$Alignment[PreserveAspectRatio.Alignment.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$PreserveAspectRatio$Alignment[PreserveAspectRatio.Alignment.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$PreserveAspectRatio$Alignment[PreserveAspectRatio.Alignment.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$caverock$androidsvg$PreserveAspectRatio$Alignment[PreserveAspectRatio.Alignment.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public class MarkerPositionCalculator implements SVG.PathInterface {
        public boolean closepathReAdjustPending;
        public MarkerVector lastPos;
        public final ArrayList markers;
        public boolean normalCubic;
        public boolean startArc;
        public float startX;
        public float startY;
        public int subpathStartIndex;

        public MarkerPositionCalculator(SVGAndroidRenderer sVGAndroidRenderer, SVG.PathDefinition pathDefinition) {
            ArrayList arrayList = new ArrayList();
            this.markers = arrayList;
            this.lastPos = null;
            this.startArc = false;
            this.normalCubic = true;
            this.subpathStartIndex = -1;
            if (pathDefinition == null) {
                return;
            }
            pathDefinition.enumeratePath(this);
            if (this.closepathReAdjustPending) {
                this.lastPos.add((MarkerVector) arrayList.get(this.subpathStartIndex));
                arrayList.set(this.subpathStartIndex, this.lastPos);
                this.closepathReAdjustPending = false;
            }
            MarkerVector markerVector = this.lastPos;
            if (markerVector != null) {
                arrayList.add(markerVector);
            }
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void arcTo(float f2, float f3, float f4, boolean z2, boolean z3, float f5, float f6) {
            this.startArc = true;
            this.normalCubic = false;
            MarkerVector markerVector = this.lastPos;
            SVGAndroidRenderer.arcTo(markerVector.f3186x, markerVector.f3187y, f2, f3, f4, z2, z3, f5, f6, this);
            this.normalCubic = true;
            this.closepathReAdjustPending = false;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void close() {
            this.markers.add(this.lastPos);
            lineTo(this.startX, this.startY);
            this.closepathReAdjustPending = true;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void cubicTo(float f2, float f3, float f4, float f5, float f6, float f7) {
            if (this.normalCubic || this.startArc) {
                this.lastPos.add(f2, f3);
                this.markers.add(this.lastPos);
                this.startArc = false;
            }
            this.lastPos = new MarkerVector(f6, f7, f6 - f4, f7 - f5);
            this.closepathReAdjustPending = false;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void lineTo(float f2, float f3) {
            this.lastPos.add(f2, f3);
            this.markers.add(this.lastPos);
            MarkerVector markerVector = this.lastPos;
            this.lastPos = new MarkerVector(f2, f3, f2 - markerVector.f3186x, f3 - markerVector.f3187y);
            this.closepathReAdjustPending = false;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void moveTo(float f2, float f3) {
            boolean z2 = this.closepathReAdjustPending;
            ArrayList arrayList = this.markers;
            if (z2) {
                this.lastPos.add((MarkerVector) arrayList.get(this.subpathStartIndex));
                arrayList.set(this.subpathStartIndex, this.lastPos);
                this.closepathReAdjustPending = false;
            }
            MarkerVector markerVector = this.lastPos;
            if (markerVector != null) {
                arrayList.add(markerVector);
            }
            this.startX = f2;
            this.startY = f3;
            this.lastPos = new MarkerVector(f2, f3, 0.0f, 0.0f);
            this.subpathStartIndex = arrayList.size();
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void quadTo(float f2, float f3, float f4, float f5) {
            this.lastPos.add(f2, f3);
            this.markers.add(this.lastPos);
            this.lastPos = new MarkerVector(f4, f5, f4 - f2, f5 - f3);
            this.closepathReAdjustPending = false;
        }
    }

    public class MarkerVector {
        public float dx;
        public float dy;
        public boolean isAmbiguous = false;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final float f3186x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final float f3187y;

        public MarkerVector(float f2, float f3, float f4, float f5) {
            this.dx = 0.0f;
            this.dy = 0.0f;
            this.f3186x = f2;
            this.f3187y = f3;
            double dSqrt = Math.sqrt((f5 * f5) + (f4 * f4));
            if (dSqrt != 0.0d) {
                this.dx = (float) (((double) f4) / dSqrt);
                this.dy = (float) (((double) f5) / dSqrt);
            }
        }

        public final void add(float f2, float f3) {
            float f4 = f2 - this.f3186x;
            float f5 = f3 - this.f3187y;
            double dSqrt = Math.sqrt((f5 * f5) + (f4 * f4));
            if (dSqrt != 0.0d) {
                f4 = (float) (((double) f4) / dSqrt);
                f5 = (float) (((double) f5) / dSqrt);
            }
            float f6 = this.dx;
            if (f4 != (-f6) || f5 != (-this.dy)) {
                this.dx = f6 + f4;
                this.dy += f5;
            } else {
                this.isAmbiguous = true;
                this.dx = -f5;
                this.dy = f4;
            }
        }

        public final void add(MarkerVector markerVector) {
            float f2 = markerVector.dx;
            float f3 = this.dx;
            if (f2 == (-f3)) {
                float f4 = markerVector.dy;
                if (f4 == (-this.dy)) {
                    this.isAmbiguous = true;
                    this.dx = -f4;
                    this.dy = markerVector.dx;
                    return;
                }
            }
            this.dx = f3 + f2;
            this.dy += markerVector.dy;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("(");
            sb.append(this.f3186x);
            sb.append(",");
            sb.append(this.f3187y);
            sb.append(" ");
            sb.append(this.dx);
            sb.append(",");
            return D$$ExternalSyntheticOutline1.m(sb, CrashDetailKeys.CLOSED_PARENTHESIS, this.dy);
        }
    }

    public class PathConverter implements SVG.PathInterface {
        public float lastX;
        public float lastY;
        public final Path path = new Path();

        public PathConverter(SVG.PathDefinition pathDefinition) {
            if (pathDefinition == null) {
                return;
            }
            pathDefinition.enumeratePath(this);
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void arcTo(float f2, float f3, float f4, boolean z2, boolean z3, float f5, float f6) {
            SVGAndroidRenderer.arcTo(this.lastX, this.lastY, f2, f3, f4, z2, z3, f5, f6, this);
            this.lastX = f5;
            this.lastY = f6;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void close() {
            this.path.close();
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void cubicTo(float f2, float f3, float f4, float f5, float f6, float f7) {
            this.path.cubicTo(f2, f3, f4, f5, f6, f7);
            this.lastX = f6;
            this.lastY = f7;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void lineTo(float f2, float f3) {
            this.path.lineTo(f2, f3);
            this.lastX = f2;
            this.lastY = f3;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void moveTo(float f2, float f3) {
            this.path.moveTo(f2, f3);
            this.lastX = f2;
            this.lastY = f3;
        }

        @Override // com.caverock.androidsvg.SVG.PathInterface
        public final void quadTo(float f2, float f3, float f4, float f5) {
            this.path.quadTo(f2, f3, f4, f5);
            this.lastX = f4;
            this.lastY = f5;
        }
    }

    public class PathTextDrawer extends PlainTextDrawer {
        public final Path path;

        public PathTextDrawer(Path path, float f2) {
            super(f2, 0.0f);
            this.path = path;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.PlainTextDrawer, com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final void processText(String str) {
            String str2;
            SVGAndroidRenderer sVGAndroidRenderer = SVGAndroidRenderer.this;
            if (sVGAndroidRenderer.visible()) {
                if (sVGAndroidRenderer.state.hasFill) {
                    str2 = str;
                    sVGAndroidRenderer.canvas.drawTextOnPath(str2, this.path, this.f3188x, this.f3189y, sVGAndroidRenderer.state.fillPaint);
                } else {
                    str2 = str;
                }
                if (sVGAndroidRenderer.state.hasStroke) {
                    String str3 = str2;
                    sVGAndroidRenderer.canvas.drawTextOnPath(str3, this.path, this.f3188x, this.f3189y, sVGAndroidRenderer.state.strokePaint);
                }
            } else {
                str2 = str;
            }
            this.f3188x = sVGAndroidRenderer.state.fillPaint.measureText(str2) + this.f3188x;
        }
    }

    public class PlainTextDrawer extends TextProcessor {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public float f3188x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public float f3189y;

        public PlainTextDrawer(float f2, float f3) {
            this.f3188x = f2;
            this.f3189y = f3;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public void processText(String str) {
            SVGAndroidRenderer.debug("TextSequence render", new Object[0]);
            SVGAndroidRenderer sVGAndroidRenderer = SVGAndroidRenderer.this;
            if (sVGAndroidRenderer.visible()) {
                if (sVGAndroidRenderer.state.hasFill) {
                    sVGAndroidRenderer.canvas.drawText(str, this.f3188x, this.f3189y, sVGAndroidRenderer.state.fillPaint);
                }
                if (sVGAndroidRenderer.state.hasStroke) {
                    sVGAndroidRenderer.canvas.drawText(str, this.f3188x, this.f3189y, sVGAndroidRenderer.state.strokePaint);
                }
            }
            this.f3188x = sVGAndroidRenderer.state.fillPaint.measureText(str) + this.f3188x;
        }
    }

    public class PlainTextToPath extends TextProcessor {
        public final Path textAsPath;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public float f3190x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final float f3191y;

        public PlainTextToPath(float f2, float f3, Path path) {
            this.f3190x = f2;
            this.f3191y = f3;
            this.textAsPath = path;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final boolean doTextContainer(SVG.TextContainer textContainer) {
            if (!(textContainer instanceof SVG.TextPath)) {
                return true;
            }
            SVGAndroidRenderer.warn("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final void processText(String str) {
            String str2;
            SVGAndroidRenderer sVGAndroidRenderer = SVGAndroidRenderer.this;
            if (sVGAndroidRenderer.visible()) {
                Path path = new Path();
                str2 = str;
                sVGAndroidRenderer.state.fillPaint.getTextPath(str2, 0, str.length(), this.f3190x, this.f3191y, path);
                this.textAsPath.addPath(path);
            } else {
                str2 = str;
            }
            this.f3190x = sVGAndroidRenderer.state.fillPaint.measureText(str2) + this.f3190x;
        }
    }

    public class RendererState {
        public final Paint fillPaint;
        public boolean hasFill;
        public boolean hasStroke;
        public boolean spacePreserve;
        public final Paint strokePaint;
        public final SVG.Style style;
        public SVG.Box viewBox;
        public SVG.Box viewPort;

        public RendererState() {
            Paint paint = new Paint();
            this.fillPaint = paint;
            paint.setFlags(193);
            paint.setHinting(0);
            paint.setStyle(Paint.Style.FILL);
            Typeface typeface = Typeface.DEFAULT;
            paint.setTypeface(typeface);
            Paint paint2 = new Paint();
            this.strokePaint = paint2;
            paint2.setFlags(193);
            paint2.setHinting(0);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setTypeface(typeface);
            this.style = SVG.Style.getDefaultStyle();
        }

        public RendererState(RendererState rendererState) {
            this.hasFill = rendererState.hasFill;
            this.hasStroke = rendererState.hasStroke;
            this.fillPaint = new Paint(rendererState.fillPaint);
            this.strokePaint = new Paint(rendererState.strokePaint);
            SVG.Box box = rendererState.viewPort;
            if (box != null) {
                this.viewPort = new SVG.Box(box);
            }
            SVG.Box box2 = rendererState.viewBox;
            if (box2 != null) {
                this.viewBox = new SVG.Box(box2);
            }
            this.spacePreserve = rendererState.spacePreserve;
            try {
                this.style = (SVG.Style) rendererState.style.clone();
            } catch (CloneNotSupportedException e2) {
                Log.e(SVGAndroidRenderer.TAG, "Unexpected clone error", e2);
                this.style = SVG.Style.getDefaultStyle();
            }
        }
    }

    public class TextBoundsCalculator extends TextProcessor {
        public final RectF bbox = new RectF();

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public float f3192x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final float f3193y;

        public TextBoundsCalculator(float f2, float f3) {
            this.f3192x = f2;
            this.f3193y = f3;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final boolean doTextContainer(SVG.TextContainer textContainer) {
            if (!(textContainer instanceof SVG.TextPath)) {
                return true;
            }
            SVG.TextPath textPath = (SVG.TextPath) textContainer;
            SVG.SvgElementBase svgElementBaseResolveIRI = textContainer.document.resolveIRI(textPath.href);
            if (svgElementBaseResolveIRI == null) {
                SVGAndroidRenderer.error("TextPath path reference '%s' not found", textPath.href);
                return false;
            }
            SVG.Path path = (SVG.Path) svgElementBaseResolveIRI;
            PathConverter pathConverter = new PathConverter(path.f3174d);
            Matrix matrix = path.transform;
            Path path2 = pathConverter.path;
            if (matrix != null) {
                path2.transform(matrix);
            }
            RectF rectF = new RectF();
            path2.computeBounds(rectF, true);
            this.bbox.union(rectF);
            return false;
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final void processText(String str) {
            SVGAndroidRenderer sVGAndroidRenderer = SVGAndroidRenderer.this;
            if (sVGAndroidRenderer.visible()) {
                Rect rect = new Rect();
                sVGAndroidRenderer.state.fillPaint.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f3192x, this.f3193y);
                this.bbox.union(rectF);
            }
            this.f3192x = sVGAndroidRenderer.state.fillPaint.measureText(str) + this.f3192x;
        }
    }

    public abstract class TextProcessor {
        public boolean doTextContainer(SVG.TextContainer textContainer) {
            return true;
        }

        public abstract void processText(String str);
    }

    public class TextWidthCalculator extends TextProcessor {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public float f3194x = 0.0f;

        public TextWidthCalculator() {
        }

        @Override // com.caverock.androidsvg.SVGAndroidRenderer.TextProcessor
        public final void processText(String str) {
            this.f3194x = SVGAndroidRenderer.this.state.fillPaint.measureText(str) + this.f3194x;
        }
    }

    public SVGAndroidRenderer(Canvas canvas) {
        this.canvas = canvas;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void arcTo(float f2, float f3, float f4, float f5, float f6, boolean z2, boolean z3, float f7, float f8, SVG.PathInterface pathInterface) {
        if (f2 == f7 && f3 == f8) {
            return;
        }
        if (f4 == 0.0f || f5 == 0.0f) {
            pathInterface.lineTo(f7, f8);
            return;
        }
        float fAbs = Math.abs(f4);
        float fAbs2 = Math.abs(f5);
        double radians = Math.toRadians(((double) f6) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d2 = ((double) (f2 - f7)) / 2.0d;
        double d3 = ((double) (f3 - f8)) / 2.0d;
        double d4 = (dSin * d3) + (dCos * d2);
        double d5 = (dCos * d3) + ((-dSin) * d2);
        double d6 = fAbs * fAbs;
        double d7 = fAbs2 * fAbs2;
        double d8 = d4 * d4;
        double d9 = d5 * d5;
        double d10 = (d9 / d7) + (d8 / d6);
        if (d10 > 0.99999d) {
            double dSqrt = Math.sqrt(d10) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d6 = fAbs * fAbs;
            d7 = fAbs2 * fAbs2;
        }
        double d11 = z2 == z3 ? -1.0d : 1.0d;
        double d12 = d6 * d7;
        double d13 = d6 * d9;
        double d14 = d7 * d8;
        double d15 = ((d12 - d13) - d14) / (d13 + d14);
        if (d15 < 0.0d) {
            d15 = 0.0d;
        }
        double dSqrt2 = Math.sqrt(d15) * d11;
        double d16 = fAbs;
        double d17 = fAbs2;
        double d18 = ((d16 * d5) / d17) * dSqrt2;
        double d19 = dSqrt2 * (-((d17 * d4) / d16));
        double d20 = ((dCos * d18) - (dSin * d19)) + (((double) (f2 + f7)) / 2.0d);
        double d21 = (dCos * d19) + (dSin * d18) + (((double) (f3 + f8)) / 2.0d);
        double d22 = (d4 - d18) / d16;
        double d23 = (d5 - d19) / d17;
        double d24 = ((-d4) - d18) / d16;
        double d25 = ((-d5) - d19) / d17;
        double d26 = (d23 * d23) + (d22 * d22);
        double dAcos = Math.acos(d22 / Math.sqrt(d26)) * (d23 < 0.0d ? -1.0d : 1.0d);
        double dCheckedArcCos = ((d22 * d25) - (d23 * d24) < 0.0d ? -1.0d : 1.0d) * checkedArcCos(((d23 * d25) + (d22 * d24)) / Math.sqrt(((d25 * d25) + (d24 * d24)) * d26));
        if (!z3 && dCheckedArcCos > 0.0d) {
            dCheckedArcCos -= 6.283185307179586d;
        } else if (z3 && dCheckedArcCos < 0.0d) {
            dCheckedArcCos += 6.283185307179586d;
        }
        float[] fArrArcToBeziers = arcToBeziers(dAcos % 6.283185307179586d, dCheckedArcCos % 6.283185307179586d);
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f6);
        matrix.postTranslate((float) d20, (float) d21);
        matrix.mapPoints(fArrArcToBeziers);
        fArrArcToBeziers[fArrArcToBeziers.length - 2] = f7;
        fArrArcToBeziers[fArrArcToBeziers.length - 1] = f8;
        for (int i2 = 0; i2 < fArrArcToBeziers.length; i2 += 6) {
            pathInterface.cubicTo(fArrArcToBeziers[i2], fArrArcToBeziers[i2 + 1], fArrArcToBeziers[i2 + 2], fArrArcToBeziers[i2 + 3], fArrArcToBeziers[i2 + 4], fArrArcToBeziers[i2 + 5]);
        }
    }

    private static float[] arcToBeziers(double d2, double d3) {
        int iCeil = (int) Math.ceil((Math.abs(d3) * 2.0d) / 3.141592653589793d);
        double d4 = d3 / ((double) iCeil);
        double d5 = d4 / 2.0d;
        double dSin = (Math.sin(d5) * 1.3333333333333333d) / (Math.cos(d5) + 1.0d);
        float[] fArr = new float[iCeil * 6];
        int i2 = 0;
        int i3 = 0;
        while (i2 < iCeil) {
            double d6 = (((double) i2) * d4) + d2;
            double dCos = Math.cos(d6);
            double dSin2 = Math.sin(d6);
            float[] fArr2 = fArr;
            fArr2[i3] = (float) (dCos - (dSin * dSin2));
            fArr2[i3 + 1] = (float) ((dCos * dSin) + dSin2);
            double d7 = d6 + d4;
            double dCos2 = Math.cos(d7);
            double dSin3 = Math.sin(d7);
            fArr2[i3 + 2] = (float) ((dSin * dSin3) + dCos2);
            fArr2[i3 + 3] = (float) (dSin3 - (dSin * dCos2));
            int i4 = i3 + 5;
            fArr2[i3 + 4] = (float) dCos2;
            i3 += 6;
            fArr2[i4] = (float) dSin3;
            i2++;
            fArr = fArr2;
            iCeil = iCeil;
        }
        return fArr;
    }

    public static SVG.Box calculatePathBounds(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new SVG.Box(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0069  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        if (r1 != 8) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Matrix calculateViewBoxTransform(com.caverock.androidsvg.SVG.Box r9, com.caverock.androidsvg.SVG.Box r10, com.caverock.androidsvg.PreserveAspectRatio r11) {
        /*
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r11 == 0) goto L91
            com.caverock.androidsvg.PreserveAspectRatio$Alignment r1 = r11.alignment
            if (r1 != 0) goto Ld
            goto L91
        Ld:
            float r2 = r9.width
            float r3 = r10.width
            float r2 = r2 / r3
            float r3 = r9.height
            float r4 = r10.height
            float r3 = r3 / r4
            float r4 = r10.minX
            float r4 = -r4
            float r5 = r10.minY
            float r5 = -r5
            com.caverock.androidsvg.PreserveAspectRatio r6 = com.caverock.androidsvg.PreserveAspectRatio.STRETCH
            boolean r6 = r11.equals(r6)
            if (r6 == 0) goto L33
            float r10 = r9.minX
            float r9 = r9.minY
            r0.preTranslate(r10, r9)
            r0.preScale(r2, r3)
            r0.preTranslate(r4, r5)
            return r0
        L33:
            com.caverock.androidsvg.PreserveAspectRatio$Scale r11 = r11.scale
            com.caverock.androidsvg.PreserveAspectRatio$Scale r6 = com.caverock.androidsvg.PreserveAspectRatio.Scale.slice
            if (r11 != r6) goto L3e
            float r11 = java.lang.Math.max(r2, r3)
            goto L42
        L3e:
            float r11 = java.lang.Math.min(r2, r3)
        L42:
            float r2 = r9.width
            float r2 = r2 / r11
            float r3 = r9.height
            float r3 = r3 / r11
            int[] r6 = com.caverock.androidsvg.SVGAndroidRenderer.AnonymousClass1.$SwitchMap$com$caverock$androidsvg$PreserveAspectRatio$Alignment
            int r7 = r1.ordinal()
            r7 = r6[r7]
            r8 = 1073741824(0x40000000, float:2.0)
            switch(r7) {
                case 1: goto L5b;
                case 2: goto L5b;
                case 3: goto L5b;
                case 4: goto L56;
                case 5: goto L56;
                case 6: goto L56;
                default: goto L55;
            }
        L55:
            goto L60
        L56:
            float r7 = r10.width
            float r7 = r7 - r2
        L59:
            float r4 = r4 - r7
            goto L60
        L5b:
            float r7 = r10.width
            float r7 = r7 - r2
            float r7 = r7 / r8
            goto L59
        L60:
            int r1 = r1.ordinal()
            r1 = r6[r1]
            r2 = 2
            if (r1 == r2) goto L7f
            r2 = 3
            if (r1 == r2) goto L7a
            r2 = 5
            if (r1 == r2) goto L7f
            r2 = 6
            if (r1 == r2) goto L7a
            r2 = 7
            if (r1 == r2) goto L7f
            r2 = 8
            if (r1 == r2) goto L7a
            goto L84
        L7a:
            float r10 = r10.height
            float r10 = r10 - r3
        L7d:
            float r5 = r5 - r10
            goto L84
        L7f:
            float r10 = r10.height
            float r10 = r10 - r3
            float r10 = r10 / r8
            goto L7d
        L84:
            float r10 = r9.minX
            float r9 = r9.minY
            r0.preTranslate(r10, r9)
            r0.preScale(r11, r11)
            r0.preTranslate(r4, r5)
        L91:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVGAndroidRenderer.calculateViewBoxTransform(com.caverock.androidsvg.SVG$Box, com.caverock.androidsvg.SVG$Box, com.caverock.androidsvg.PreserveAspectRatio):android.graphics.Matrix");
    }

    public static Typeface checkGenericFont(String str, Integer num, SVG.Style.FontStyle fontStyle) {
        int i2;
        boolean z2 = fontStyle == SVG.Style.FontStyle.Italic;
        if (num.intValue() > 500) {
            i2 = z2 ? 3 : 1;
        } else {
            i2 = z2 ? 2 : 0;
        }
        str.getClass();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i2);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            case "serif":
                return Typeface.create(Typeface.SERIF, i2);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i2);
            default:
                return null;
        }
    }

    private static double checkedArcCos(double d2) {
        if (d2 < -1.0d) {
            return 3.141592653589793d;
        }
        if (d2 > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d2);
    }

    private static int clamp255(float f2) {
        int i2 = (int) (f2 * 256.0f);
        if (i2 < 0) {
            return 0;
        }
        if (i2 > 255) {
            return 255;
        }
        return i2;
    }

    private static int colourWithOpacity(int i2, float f2) {
        int i3 = 255;
        int iRound = Math.round(((i2 >> 24) & 255) * f2);
        if (iRound < 0) {
            i3 = 0;
        } else if (iRound <= 255) {
            i3 = iRound;
        }
        return (i2 & 16777215) | (i3 << 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void debug(String str, Object... objArr) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void error(String str, Object... objArr) {
        Log.e(TAG, String.format(str, objArr));
    }

    public static void fillInChainedGradientFields(SVG.GradientElement gradientElement, String str) {
        SVG.SvgElementBase svgElementBaseResolveIRI = gradientElement.document.resolveIRI(str);
        if (svgElementBaseResolveIRI == null) {
            warn("Gradient reference '%s' not found", str);
            return;
        }
        if (!(svgElementBaseResolveIRI instanceof SVG.GradientElement)) {
            error("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (svgElementBaseResolveIRI == gradientElement) {
            error("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        SVG.GradientElement gradientElement2 = (SVG.GradientElement) svgElementBaseResolveIRI;
        if (gradientElement.gradientUnitsAreUser == null) {
            gradientElement.gradientUnitsAreUser = gradientElement2.gradientUnitsAreUser;
        }
        if (gradientElement.gradientTransform == null) {
            gradientElement.gradientTransform = gradientElement2.gradientTransform;
        }
        if (gradientElement.spreadMethod == null) {
            gradientElement.spreadMethod = gradientElement2.spreadMethod;
        }
        if (gradientElement.children.isEmpty()) {
            gradientElement.children = gradientElement2.children;
        }
        try {
            if (gradientElement instanceof SVG.SvgLinearGradient) {
                SVG.SvgLinearGradient svgLinearGradient = (SVG.SvgLinearGradient) gradientElement;
                SVG.SvgLinearGradient svgLinearGradient2 = (SVG.SvgLinearGradient) svgElementBaseResolveIRI;
                if (svgLinearGradient.x1 == null) {
                    svgLinearGradient.x1 = svgLinearGradient2.x1;
                }
                if (svgLinearGradient.y1 == null) {
                    svgLinearGradient.y1 = svgLinearGradient2.y1;
                }
                if (svgLinearGradient.x2 == null) {
                    svgLinearGradient.x2 = svgLinearGradient2.x2;
                }
                if (svgLinearGradient.y2 == null) {
                    svgLinearGradient.y2 = svgLinearGradient2.y2;
                }
            } else {
                fillInChainedGradientFields((SVG.SvgRadialGradient) gradientElement, (SVG.SvgRadialGradient) svgElementBaseResolveIRI);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = gradientElement2.href;
        if (str2 != null) {
            fillInChainedGradientFields(gradientElement, str2);
        }
    }

    public static void fillInChainedGradientFields(SVG.SvgRadialGradient svgRadialGradient, SVG.SvgRadialGradient svgRadialGradient2) {
        if (svgRadialGradient.cx == null) {
            svgRadialGradient.cx = svgRadialGradient2.cx;
        }
        if (svgRadialGradient.cy == null) {
            svgRadialGradient.cy = svgRadialGradient2.cy;
        }
        if (svgRadialGradient.f3181r == null) {
            svgRadialGradient.f3181r = svgRadialGradient2.f3181r;
        }
        if (svgRadialGradient.fx == null) {
            svgRadialGradient.fx = svgRadialGradient2.fx;
        }
        if (svgRadialGradient.fy == null) {
            svgRadialGradient.fy = svgRadialGradient2.fy;
        }
    }

    public static void fillInChainedPatternFields(SVG.Pattern pattern, String str) {
        SVG.SvgElementBase svgElementBaseResolveIRI = pattern.document.resolveIRI(str);
        if (svgElementBaseResolveIRI == null) {
            warn("Pattern reference '%s' not found", str);
            return;
        }
        if (!(svgElementBaseResolveIRI instanceof SVG.Pattern)) {
            error("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (svgElementBaseResolveIRI == pattern) {
            error("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        SVG.Pattern pattern2 = (SVG.Pattern) svgElementBaseResolveIRI;
        if (pattern.patternUnitsAreUser == null) {
            pattern.patternUnitsAreUser = pattern2.patternUnitsAreUser;
        }
        if (pattern.patternContentUnitsAreUser == null) {
            pattern.patternContentUnitsAreUser = pattern2.patternContentUnitsAreUser;
        }
        if (pattern.patternTransform == null) {
            pattern.patternTransform = pattern2.patternTransform;
        }
        if (pattern.f3175x == null) {
            pattern.f3175x = pattern2.f3175x;
        }
        if (pattern.f3176y == null) {
            pattern.f3176y = pattern2.f3176y;
        }
        if (pattern.width == null) {
            pattern.width = pattern2.width;
        }
        if (pattern.height == null) {
            pattern.height = pattern2.height;
        }
        if (pattern.children.isEmpty()) {
            pattern.children = pattern2.children;
        }
        if (pattern.viewBox == null) {
            pattern.viewBox = pattern2.viewBox;
        }
        if (pattern.preserveAspectRatio == null) {
            pattern.preserveAspectRatio = pattern2.preserveAspectRatio;
        }
        String str2 = pattern2.href;
        if (str2 != null) {
            fillInChainedPatternFields(pattern, str2);
        }
    }

    private static synchronized void initialiseSupportedFeaturesMap() {
        HashSet<String> hashSet = new HashSet<>();
        supportedFeatures = hashSet;
        hashSet.add("Structure");
        supportedFeatures.add("BasicStructure");
        supportedFeatures.add("ConditionalProcessing");
        supportedFeatures.add("Image");
        supportedFeatures.add(MapsClientInterceptor.RESOURCE_STYLE);
        supportedFeatures.add("ViewportAttribute");
        supportedFeatures.add("Shape");
        supportedFeatures.add("BasicText");
        supportedFeatures.add("PaintAttribute");
        supportedFeatures.add("BasicPaintAttribute");
        supportedFeatures.add("OpacityAttribute");
        supportedFeatures.add("BasicGraphicsAttribute");
        supportedFeatures.add("Marker");
        supportedFeatures.add("Gradient");
        supportedFeatures.add("Pattern");
        supportedFeatures.add("Clip");
        supportedFeatures.add("BasicClip");
        supportedFeatures.add("Mask");
        supportedFeatures.add("View");
    }

    public static boolean isSpecified(SVG.Style style, long j2) {
        return (style.specifiedFlags & j2) != 0;
    }

    public static Path makePathAndBoundingBox(SVG.PolyLine polyLine) {
        Path path = new Path();
        float[] fArr = polyLine.points;
        path.moveTo(fArr[0], fArr[1]);
        int i2 = 2;
        while (true) {
            float[] fArr2 = polyLine.points;
            if (i2 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i2], fArr2[i2 + 1]);
            i2 += 2;
        }
        if (polyLine instanceof SVG.Polygon) {
            path.close();
        }
        if (polyLine.boundingBox == null) {
            polyLine.boundingBox = calculatePathBounds(path);
        }
        return path;
    }

    public static void setPaintColour(RendererState rendererState, boolean z2, SVG.SvgPaint svgPaint) {
        int i2;
        SVG.Style style = rendererState.style;
        float fFloatValue = (z2 ? style.fillOpacity : style.strokeOpacity).floatValue();
        if (svgPaint instanceof SVG.Colour) {
            i2 = ((SVG.Colour) svgPaint).colour;
        } else if (!(svgPaint instanceof SVG.CurrentColor)) {
            return;
        } else {
            i2 = rendererState.style.color.colour;
        }
        int iColourWithOpacity = colourWithOpacity(i2, fFloatValue);
        if (z2) {
            rendererState.fillPaint.setColor(iColourWithOpacity);
        } else {
            rendererState.strokePaint.setColor(iColourWithOpacity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void warn(String str, Object... objArr) {
        Log.w(TAG, String.format(str, objArr));
    }

    @TargetApi(19)
    public final Path calculateClipPath(SVG.SvgElement svgElement, SVG.Box box) {
        Path pathObjectToPath;
        SVG.SvgElementBase svgElementBaseResolveIRI = svgElement.document.resolveIRI(this.state.style.clipPath);
        if (svgElementBaseResolveIRI == null) {
            error("ClipPath reference '%s' not found", this.state.style.clipPath);
            return null;
        }
        SVG.ClipPath clipPath = (SVG.ClipPath) svgElementBaseResolveIRI;
        this.stateStack.push(this.state);
        this.state = findInheritFromAncestorState(clipPath);
        Boolean bool = clipPath.clipPathUnitsAreUser;
        boolean z2 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z2) {
            matrix.preTranslate(box.minX, box.minY);
            matrix.preScale(box.width, box.height);
        }
        Matrix matrix2 = clipPath.transform;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (SVG.SvgObject svgObject : clipPath.children) {
            if ((svgObject instanceof SVG.SvgElement) && (pathObjectToPath = objectToPath((SVG.SvgElement) svgObject, true)) != null) {
                path.op(pathObjectToPath, Path.Op.UNION);
            }
        }
        if (this.state.style.clipPath != null) {
            if (clipPath.boundingBox == null) {
                clipPath.boundingBox = calculatePathBounds(path);
            }
            Path pathCalculateClipPath = calculateClipPath(clipPath, clipPath.boundingBox);
            if (pathCalculateClipPath != null) {
                path.op(pathCalculateClipPath, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.state = this.stateStack.pop();
        return path;
    }

    public final float calculateTextWidth(SVG.TextContainer textContainer) {
        TextWidthCalculator textWidthCalculator = new TextWidthCalculator();
        enumerateTextSpans(textContainer, textWidthCalculator);
        return textWidthCalculator.f3194x;
    }

    public final void checkForClipPath(SVG.SvgElement svgElement, SVG.Box box) {
        Path pathCalculateClipPath;
        if (this.state.style.clipPath == null || (pathCalculateClipPath = calculateClipPath(svgElement, box)) == null) {
            return;
        }
        this.canvas.clipPath(pathCalculateClipPath);
    }

    public final void checkForGradientsAndPatterns(SVG.SvgElement svgElement) {
        SVG.SvgPaint svgPaint = this.state.style.fill;
        if (svgPaint instanceof SVG.PaintReference) {
            decodePaintReference(true, svgElement.boundingBox, (SVG.PaintReference) svgPaint);
        }
        SVG.SvgPaint svgPaint2 = this.state.style.stroke;
        if (svgPaint2 instanceof SVG.PaintReference) {
            decodePaintReference(false, svgElement.boundingBox, (SVG.PaintReference) svgPaint2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void decodePaintReference(boolean z2, SVG.Box box, SVG.PaintReference paintReference) {
        float fFloatValue;
        float fFloatValue2;
        float f2;
        float fFloatValue3;
        float fFloatValue4;
        float f3;
        float f4;
        SVG.SvgElementBase svgElementBaseResolveIRI = this.document.resolveIRI(paintReference.href);
        int i2 = 0;
        int i3 = 0;
        if (svgElementBaseResolveIRI == null) {
            error("%s reference '%s' not found", z2 ? "Fill" : "Stroke", paintReference.href);
            SVG.SvgPaint svgPaint = paintReference.fallback;
            if (svgPaint != null) {
                setPaintColour(this.state, z2, svgPaint);
                return;
            } else if (z2) {
                this.state.hasFill = false;
                return;
            } else {
                this.state.hasStroke = false;
                return;
            }
        }
        float f5 = -1.0f;
        if (svgElementBaseResolveIRI instanceof SVG.SvgLinearGradient) {
            SVG.SvgLinearGradient svgLinearGradient = (SVG.SvgLinearGradient) svgElementBaseResolveIRI;
            String str = svgLinearGradient.href;
            if (str != null) {
                fillInChainedGradientFields(svgLinearGradient, str);
            }
            Boolean bool = svgLinearGradient.gradientUnitsAreUser;
            Object[] objArr = bool != null && bool.booleanValue();
            RendererState rendererState = this.state;
            Paint paint = z2 ? rendererState.fillPaint : rendererState.strokePaint;
            if (objArr == true) {
                RendererState rendererState2 = this.state;
                SVG.Box box2 = rendererState2.viewBox;
                if (box2 == null) {
                    box2 = rendererState2.viewPort;
                }
                SVG.Length length = svgLinearGradient.x1;
                float fFloatValueX = length != null ? length.floatValueX(this) : 0.0f;
                SVG.Length length2 = svgLinearGradient.y1;
                fFloatValue3 = length2 != null ? length2.floatValueY(this) : 0.0f;
                SVG.Length length3 = svgLinearGradient.x2;
                float fFloatValueX2 = length3 != null ? length3.floatValueX(this) : box2.width;
                SVG.Length length4 = svgLinearGradient.y2;
                f3 = fFloatValueX;
                f4 = fFloatValueX2;
                fFloatValue4 = length4 != null ? length4.floatValueY(this) : 0.0f;
            } else {
                SVG.Length length5 = svgLinearGradient.x1;
                float fFloatValue5 = length5 != null ? length5.floatValue(this, 1.0f) : 0.0f;
                SVG.Length length6 = svgLinearGradient.y1;
                fFloatValue3 = length6 != null ? length6.floatValue(this, 1.0f) : 0.0f;
                SVG.Length length7 = svgLinearGradient.x2;
                float fFloatValue6 = length7 != null ? length7.floatValue(this, 1.0f) : 1.0f;
                SVG.Length length8 = svgLinearGradient.y2;
                fFloatValue4 = length8 != null ? length8.floatValue(this, 1.0f) : 0.0f;
                f3 = fFloatValue5;
                f4 = fFloatValue6;
            }
            float f6 = fFloatValue3;
            statePush();
            this.state = findInheritFromAncestorState(svgLinearGradient);
            Matrix matrix = new Matrix();
            if (objArr == false) {
                matrix.preTranslate(box.minX, box.minY);
                matrix.preScale(box.width, box.height);
            }
            Matrix matrix2 = svgLinearGradient.gradientTransform;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            int size = svgLinearGradient.children.size();
            if (size == 0) {
                statePop();
                if (z2) {
                    this.state.hasFill = false;
                    return;
                } else {
                    this.state.hasStroke = false;
                    return;
                }
            }
            int[] iArr = new int[size];
            float[] fArr = new float[size];
            Iterator<SVG.SvgObject> it = svgLinearGradient.children.iterator();
            while (it.hasNext()) {
                SVG.Stop stop = (SVG.Stop) it.next();
                Float f7 = stop.offset;
                float fFloatValue7 = f7 != null ? f7.floatValue() : 0.0f;
                if (i2 == 0 || fFloatValue7 >= f5) {
                    fArr[i2] = fFloatValue7;
                    f5 = fFloatValue7;
                } else {
                    fArr[i2] = f5;
                }
                statePush();
                updateStyleForElement(this.state, stop);
                SVG.Style style = this.state.style;
                SVG.Colour colour = (SVG.Colour) style.stopColor;
                if (colour == null) {
                    colour = SVG.Colour.BLACK;
                }
                iArr[i2] = colourWithOpacity(colour.colour, style.stopOpacity.floatValue());
                i2++;
                statePop();
            }
            if ((f3 == f4 && f6 == fFloatValue4) || size == 1) {
                statePop();
                paint.setColor(iArr[size - 1]);
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            SVG.GradientSpread gradientSpread = svgLinearGradient.spreadMethod;
            if (gradientSpread != null) {
                if (gradientSpread == SVG.GradientSpread.reflect) {
                    tileMode = Shader.TileMode.MIRROR;
                } else if (gradientSpread == SVG.GradientSpread.repeat) {
                    tileMode = Shader.TileMode.REPEAT;
                }
            }
            Shader.TileMode tileMode2 = tileMode;
            statePop();
            LinearGradient linearGradient = new LinearGradient(f3, f6, f4, fFloatValue4, iArr, fArr, tileMode2);
            linearGradient.setLocalMatrix(matrix);
            paint.setShader(linearGradient);
            paint.setAlpha(clamp255(this.state.style.fillOpacity.floatValue()));
            return;
        }
        if (!(svgElementBaseResolveIRI instanceof SVG.SvgRadialGradient)) {
            if (svgElementBaseResolveIRI instanceof SVG.SolidColor) {
                SVG.SolidColor solidColor = (SVG.SolidColor) svgElementBaseResolveIRI;
                if (z2) {
                    if (isSpecified(solidColor.baseStyle, 2147483648L)) {
                        RendererState rendererState3 = this.state;
                        SVG.Style style2 = rendererState3.style;
                        SVG.SvgPaint svgPaint2 = solidColor.baseStyle.solidColor;
                        style2.fill = svgPaint2;
                        rendererState3.hasFill = svgPaint2 != null;
                    }
                    if (isSpecified(solidColor.baseStyle, 4294967296L)) {
                        this.state.style.fillOpacity = solidColor.baseStyle.solidOpacity;
                    }
                    if (isSpecified(solidColor.baseStyle, 6442450944L)) {
                        RendererState rendererState4 = this.state;
                        setPaintColour(rendererState4, z2, rendererState4.style.fill);
                        return;
                    }
                    return;
                }
                if (isSpecified(solidColor.baseStyle, 2147483648L)) {
                    RendererState rendererState5 = this.state;
                    SVG.Style style3 = rendererState5.style;
                    SVG.SvgPaint svgPaint3 = solidColor.baseStyle.solidColor;
                    style3.stroke = svgPaint3;
                    rendererState5.hasStroke = svgPaint3 != null;
                }
                if (isSpecified(solidColor.baseStyle, 4294967296L)) {
                    this.state.style.strokeOpacity = solidColor.baseStyle.solidOpacity;
                }
                if (isSpecified(solidColor.baseStyle, 6442450944L)) {
                    RendererState rendererState6 = this.state;
                    setPaintColour(rendererState6, z2, rendererState6.style.stroke);
                    return;
                }
                return;
            }
            return;
        }
        SVG.SvgRadialGradient svgRadialGradient = (SVG.SvgRadialGradient) svgElementBaseResolveIRI;
        String str2 = svgRadialGradient.href;
        if (str2 != null) {
            fillInChainedGradientFields(svgRadialGradient, str2);
        }
        Boolean bool2 = svgRadialGradient.gradientUnitsAreUser;
        Object[] objArr2 = bool2 != null && bool2.booleanValue();
        RendererState rendererState7 = this.state;
        Paint paint2 = z2 ? rendererState7.fillPaint : rendererState7.strokePaint;
        if (objArr2 == true) {
            SVG.Length length9 = new SVG.Length(50.0f, SVG.Unit.percent);
            SVG.Length length10 = svgRadialGradient.cx;
            fFloatValue = length10 != null ? length10.floatValueX(this) : length9.floatValueX(this);
            SVG.Length length11 = svgRadialGradient.cy;
            float fFloatValueY = length11 != null ? length11.floatValueY(this) : length9.floatValueY(this);
            SVG.Length length12 = svgRadialGradient.f3181r;
            fFloatValue2 = length12 != null ? length12.floatValue(this) : length9.floatValue(this);
            f2 = fFloatValueY;
        } else {
            SVG.Length length13 = svgRadialGradient.cx;
            fFloatValue = length13 != null ? length13.floatValue(this, 1.0f) : 0.5f;
            SVG.Length length14 = svgRadialGradient.cy;
            float fFloatValue8 = length14 != null ? length14.floatValue(this, 1.0f) : 0.5f;
            SVG.Length length15 = svgRadialGradient.f3181r;
            fFloatValue2 = length15 != null ? length15.floatValue(this, 1.0f) : 0.5f;
            f2 = fFloatValue8;
        }
        float f8 = fFloatValue2;
        float f9 = fFloatValue;
        statePush();
        this.state = findInheritFromAncestorState(svgRadialGradient);
        Matrix matrix3 = new Matrix();
        if (objArr2 == false) {
            matrix3.preTranslate(box.minX, box.minY);
            matrix3.preScale(box.width, box.height);
        }
        Matrix matrix4 = svgRadialGradient.gradientTransform;
        if (matrix4 != null) {
            matrix3.preConcat(matrix4);
        }
        int size2 = svgRadialGradient.children.size();
        if (size2 == 0) {
            statePop();
            if (z2) {
                this.state.hasFill = false;
                return;
            } else {
                this.state.hasStroke = false;
                return;
            }
        }
        int[] iArr2 = new int[size2];
        float[] fArr2 = new float[size2];
        Iterator<SVG.SvgObject> it2 = svgRadialGradient.children.iterator();
        while (it2.hasNext()) {
            SVG.Stop stop2 = (SVG.Stop) it2.next();
            Float f10 = stop2.offset;
            float fFloatValue9 = f10 != null ? f10.floatValue() : 0.0f;
            if (i3 == 0 || fFloatValue9 >= f5) {
                fArr2[i3] = fFloatValue9;
                f5 = fFloatValue9;
            } else {
                fArr2[i3] = f5;
            }
            statePush();
            updateStyleForElement(this.state, stop2);
            SVG.Style style4 = this.state.style;
            SVG.Colour colour2 = (SVG.Colour) style4.stopColor;
            if (colour2 == null) {
                colour2 = SVG.Colour.BLACK;
            }
            iArr2[i3] = colourWithOpacity(colour2.colour, style4.stopOpacity.floatValue());
            i3++;
            statePop();
        }
        if (f8 == 0.0f || size2 == 1) {
            statePop();
            paint2.setColor(iArr2[size2 - 1]);
            return;
        }
        Shader.TileMode tileMode3 = Shader.TileMode.CLAMP;
        SVG.GradientSpread gradientSpread2 = svgRadialGradient.spreadMethod;
        if (gradientSpread2 != null) {
            if (gradientSpread2 == SVG.GradientSpread.reflect) {
                tileMode3 = Shader.TileMode.MIRROR;
            } else if (gradientSpread2 == SVG.GradientSpread.repeat) {
                tileMode3 = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode4 = tileMode3;
        statePop();
        RadialGradient radialGradient = new RadialGradient(f9, f2, f8, iArr2, fArr2, tileMode4);
        radialGradient.setLocalMatrix(matrix3);
        paint2.setShader(radialGradient);
        paint2.setAlpha(clamp255(this.state.style.fillOpacity.floatValue()));
    }

    public final boolean display() {
        Boolean bool = this.state.style.display;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0171  */
    public final void doFilledPath(SVG.SvgElement svgElement, Path path) {
        float fFloatValueX;
        float fFloatValueY;
        float fFloatValueY2;
        float fFloatValueX2;
        boolean z2;
        boolean z3;
        SVG.SvgPaint svgPaint = this.state.style.fill;
        boolean z4 = svgPaint instanceof SVG.PaintReference;
        Canvas canvas = this.canvas;
        if (z4) {
            SVG.SvgElementBase svgElementBaseResolveIRI = this.document.resolveIRI(((SVG.PaintReference) svgPaint).href);
            if (svgElementBaseResolveIRI instanceof SVG.Pattern) {
                SVG.Pattern pattern = (SVG.Pattern) svgElementBaseResolveIRI;
                Boolean bool = pattern.patternUnitsAreUser;
                boolean z5 = bool != null && bool.booleanValue();
                String str = pattern.href;
                if (str != null) {
                    fillInChainedPatternFields(pattern, str);
                }
                if (z5) {
                    SVG.Length length = pattern.f3175x;
                    fFloatValueX = length != null ? length.floatValueX(this) : 0.0f;
                    SVG.Length length2 = pattern.f3176y;
                    fFloatValueY2 = length2 != null ? length2.floatValueY(this) : 0.0f;
                    SVG.Length length3 = pattern.width;
                    fFloatValueX2 = length3 != null ? length3.floatValueX(this) : 0.0f;
                    SVG.Length length4 = pattern.height;
                    fFloatValueY = length4 != null ? length4.floatValueY(this) : 0.0f;
                } else {
                    SVG.Length length5 = pattern.f3175x;
                    float fFloatValue = length5 != null ? length5.floatValue(this, 1.0f) : 0.0f;
                    SVG.Length length6 = pattern.f3176y;
                    float fFloatValue2 = length6 != null ? length6.floatValue(this, 1.0f) : 0.0f;
                    SVG.Length length7 = pattern.width;
                    float fFloatValue3 = length7 != null ? length7.floatValue(this, 1.0f) : 0.0f;
                    SVG.Length length8 = pattern.height;
                    float fFloatValue4 = length8 != null ? length8.floatValue(this, 1.0f) : 0.0f;
                    SVG.Box box = svgElement.boundingBox;
                    float f2 = box.minX;
                    float f3 = box.width;
                    fFloatValueX = (fFloatValue * f3) + f2;
                    float f4 = box.minY;
                    float f5 = box.height;
                    float f6 = fFloatValue3 * f3;
                    fFloatValueY = fFloatValue4 * f5;
                    fFloatValueY2 = (fFloatValue2 * f5) + f4;
                    fFloatValueX2 = f6;
                }
                if (fFloatValueX2 == 0.0f || fFloatValueY == 0.0f) {
                    return;
                }
                PreserveAspectRatio preserveAspectRatio = pattern.preserveAspectRatio;
                if (preserveAspectRatio == null) {
                    preserveAspectRatio = PreserveAspectRatio.LETTERBOX;
                }
                statePush();
                canvas.clipPath(path);
                RendererState rendererState = new RendererState();
                updateStyle(rendererState, SVG.Style.getDefaultStyle());
                rendererState.style.overflow = Boolean.FALSE;
                findInheritFromAncestorState(pattern, rendererState);
                this.state = rendererState;
                SVG.Box box2 = svgElement.boundingBox;
                Matrix matrix = pattern.patternTransform;
                if (matrix != null) {
                    canvas.concat(matrix);
                    Matrix matrix2 = new Matrix();
                    if (pattern.patternTransform.invert(matrix2)) {
                        SVG.Box box3 = svgElement.boundingBox;
                        float f7 = box3.minX;
                        float f8 = box3.minY;
                        float fMaxX = box3.maxX();
                        z2 = true;
                        SVG.Box box4 = svgElement.boundingBox;
                        z3 = false;
                        float f9 = box4.minY;
                        float fMaxX2 = box4.maxX();
                        float fMaxY = svgElement.boundingBox.maxY();
                        SVG.Box box5 = svgElement.boundingBox;
                        float[] fArr = {f7, f8, fMaxX, f9, fMaxX2, fMaxY, box5.minX, box5.maxY()};
                        matrix2.mapPoints(fArr);
                        float f10 = fArr[0];
                        float f11 = fArr[1];
                        RectF rectF = new RectF(f10, f11, f10, f11);
                        for (int i2 = 2; i2 <= 6; i2 += 2) {
                            float f12 = fArr[i2];
                            if (f12 < rectF.left) {
                                rectF.left = f12;
                            }
                            if (f12 > rectF.right) {
                                rectF.right = f12;
                            }
                            float f13 = fArr[i2 + 1];
                            if (f13 < rectF.top) {
                                rectF.top = f13;
                            }
                            if (f13 > rectF.bottom) {
                                rectF.bottom = f13;
                            }
                        }
                        float f14 = rectF.left;
                        float f15 = rectF.top;
                        box2 = new SVG.Box(f14, f15, rectF.right - f14, rectF.bottom - f15);
                    } else {
                        z2 = true;
                        z3 = false;
                    }
                } else {
                    z2 = true;
                    z3 = false;
                }
                float fFloor = (((float) Math.floor((box2.minX - fFloatValueX) / fFloatValueX2)) * fFloatValueX2) + fFloatValueX;
                float fMaxX3 = box2.maxX();
                float fMaxY2 = box2.maxY();
                SVG.Box box6 = new SVG.Box(0.0f, 0.0f, fFloatValueX2, fFloatValueY);
                boolean zPushLayer = pushLayer();
                for (float fFloor2 = (((float) Math.floor((box2.minY - fFloatValueY2) / fFloatValueY)) * fFloatValueY) + fFloatValueY2; fFloor2 < fMaxY2; fFloor2 += fFloatValueY) {
                    float f16 = fFloor;
                    while (f16 < fMaxX3) {
                        box6.minX = f16;
                        box6.minY = fFloor2;
                        statePush();
                        if (!this.state.style.overflow.booleanValue()) {
                            setClipRect(box6.minX, box6.minY, box6.width, box6.height);
                        }
                        SVG.Box box7 = pattern.viewBox;
                        if (box7 != null) {
                            canvas.concat(calculateViewBoxTransform(box6, box7, preserveAspectRatio));
                        } else {
                            Boolean bool2 = pattern.patternContentUnitsAreUser;
                            boolean z6 = (bool2 == null || bool2.booleanValue()) ? z2 : z3;
                            canvas.translate(f16, fFloor2);
                            if (!z6) {
                                SVG.Box box8 = svgElement.boundingBox;
                                canvas.scale(box8.width, box8.height);
                            }
                        }
                        Iterator<SVG.SvgObject> it = pattern.children.iterator();
                        while (it.hasNext()) {
                            render(it.next());
                        }
                        statePop();
                        f16 += fFloatValueX2;
                        fMaxY2 = fMaxY2;
                        fFloor = fFloor;
                    }
                }
                if (zPushLayer) {
                    popLayer(pattern.boundingBox);
                }
                statePop();
                return;
            }
        }
        canvas.drawPath(path, this.state.fillPaint);
    }

    public final void doStroke(Path path) {
        RendererState rendererState = this.state;
        SVG.Style.VectorEffect vectorEffect = rendererState.style.vectorEffect;
        SVG.Style.VectorEffect vectorEffect2 = SVG.Style.VectorEffect.NonScalingStroke;
        Canvas canvas = this.canvas;
        if (vectorEffect != vectorEffect2) {
            canvas.drawPath(path, rendererState.strokePaint);
            return;
        }
        Matrix matrix = canvas.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        canvas.setMatrix(new Matrix());
        Shader shader = this.state.strokePaint.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        canvas.drawPath(path2, this.state.strokePaint);
        canvas.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    public final void enumerateTextSpans(SVG.TextContainer textContainer, TextProcessor textProcessor) {
        float f2;
        float fFloatValueY;
        float fFloatValueX;
        SVG.Style.TextAnchor anchorPosition;
        if (display()) {
            Iterator<SVG.SvgObject> it = textContainer.children.iterator();
            boolean z2 = true;
            while (it.hasNext()) {
                SVG.SvgObject next = it.next();
                if (next instanceof SVG.TextSequence) {
                    textProcessor.processText(textXMLSpaceTransform(((SVG.TextSequence) next).text, z2, !it.hasNext()));
                } else if (textProcessor.doTextContainer((SVG.TextContainer) next)) {
                    float fFloatValueY2 = 0.0f;
                    if (next instanceof SVG.TextPath) {
                        statePush();
                        SVG.TextPath textPath = (SVG.TextPath) next;
                        debug("TextPath render", new Object[0]);
                        updateStyleForElement(this.state, textPath);
                        if (display() && visible()) {
                            SVG.SvgElementBase svgElementBaseResolveIRI = textPath.document.resolveIRI(textPath.href);
                            if (svgElementBaseResolveIRI == null) {
                                error("TextPath reference '%s' not found", textPath.href);
                            } else {
                                SVG.Path path = (SVG.Path) svgElementBaseResolveIRI;
                                PathConverter pathConverter = new PathConverter(path.f3174d);
                                Matrix matrix = path.transform;
                                Path path2 = pathConverter.path;
                                if (matrix != null) {
                                    path2.transform(matrix);
                                }
                                PathMeasure pathMeasure = new PathMeasure(path2, false);
                                SVG.Length length = textPath.startOffset;
                                fFloatValueY2 = length != null ? length.floatValue(this, pathMeasure.getLength()) : 0.0f;
                                SVG.Style.TextAnchor anchorPosition2 = getAnchorPosition();
                                if (anchorPosition2 != SVG.Style.TextAnchor.Start) {
                                    float fCalculateTextWidth = calculateTextWidth(textPath);
                                    if (anchorPosition2 == SVG.Style.TextAnchor.Middle) {
                                        fCalculateTextWidth /= 2.0f;
                                    }
                                    fFloatValueY2 -= fCalculateTextWidth;
                                }
                                checkForGradientsAndPatterns((SVG.SvgElement) textPath.textRoot);
                                boolean zPushLayer = pushLayer();
                                enumerateTextSpans(textPath, new PathTextDrawer(path2, fFloatValueY2));
                                if (zPushLayer) {
                                    popLayer(textPath.boundingBox);
                                }
                            }
                        }
                        statePop();
                    } else if (next instanceof SVG.TSpan) {
                        debug("TSpan render", new Object[0]);
                        statePush();
                        SVG.TSpan tSpan = (SVG.TSpan) next;
                        updateStyleForElement(this.state, tSpan);
                        if (display()) {
                            List<SVG.Length> list = tSpan.f3182x;
                            boolean z3 = list != null && list.size() > 0;
                            boolean z4 = textProcessor instanceof PlainTextDrawer;
                            if (z4) {
                                float fFloatValueX2 = !z3 ? ((PlainTextDrawer) textProcessor).f3188x : tSpan.f3182x.get(0).floatValueX(this);
                                List<SVG.Length> list2 = tSpan.f3183y;
                                fFloatValueY = (list2 == null || list2.size() == 0) ? ((PlainTextDrawer) textProcessor).f3189y : tSpan.f3183y.get(0).floatValueY(this);
                                List<SVG.Length> list3 = tSpan.dx;
                                fFloatValueX = (list3 == null || list3.size() == 0) ? 0.0f : tSpan.dx.get(0).floatValueX(this);
                                List<SVG.Length> list4 = tSpan.dy;
                                if (list4 != null && list4.size() != 0) {
                                    fFloatValueY2 = tSpan.dy.get(0).floatValueY(this);
                                }
                                float f3 = fFloatValueX2;
                                f2 = fFloatValueY2;
                                fFloatValueY2 = f3;
                            } else {
                                f2 = 0.0f;
                                fFloatValueY = 0.0f;
                                fFloatValueX = 0.0f;
                            }
                            if (z3 && (anchorPosition = getAnchorPosition()) != SVG.Style.TextAnchor.Start) {
                                float fCalculateTextWidth2 = calculateTextWidth(tSpan);
                                if (anchorPosition == SVG.Style.TextAnchor.Middle) {
                                    fCalculateTextWidth2 /= 2.0f;
                                }
                                fFloatValueY2 -= fCalculateTextWidth2;
                            }
                            checkForGradientsAndPatterns((SVG.SvgElement) tSpan.textRoot);
                            if (z4) {
                                PlainTextDrawer plainTextDrawer = (PlainTextDrawer) textProcessor;
                                plainTextDrawer.f3188x = fFloatValueY2 + fFloatValueX;
                                plainTextDrawer.f3189y = fFloatValueY + f2;
                            }
                            boolean zPushLayer2 = pushLayer();
                            enumerateTextSpans(tSpan, textProcessor);
                            if (zPushLayer2) {
                                popLayer(tSpan.boundingBox);
                            }
                        }
                        statePop();
                    } else if (next instanceof SVG.TRef) {
                        statePush();
                        SVG.TRef tRef = (SVG.TRef) next;
                        updateStyleForElement(this.state, tRef);
                        if (display()) {
                            checkForGradientsAndPatterns((SVG.SvgElement) tRef.textRoot);
                            SVG.SvgElementBase svgElementBaseResolveIRI2 = next.document.resolveIRI(tRef.href);
                            if (svgElementBaseResolveIRI2 == null || !(svgElementBaseResolveIRI2 instanceof SVG.TextContainer)) {
                                error("Tref reference '%s' not found", tRef.href);
                            } else {
                                StringBuilder sb = new StringBuilder();
                                extractRawText((SVG.TextContainer) svgElementBaseResolveIRI2, sb);
                                if (sb.length() > 0) {
                                    textProcessor.processText(sb.toString());
                                }
                            }
                        }
                        statePop();
                    }
                }
                z2 = false;
            }
        }
    }

    public final void extractRawText(SVG.TextContainer textContainer, StringBuilder sb) {
        Iterator<SVG.SvgObject> it = textContainer.children.iterator();
        boolean z2 = true;
        while (it.hasNext()) {
            SVG.SvgObject next = it.next();
            if (next instanceof SVG.TextContainer) {
                extractRawText((SVG.TextContainer) next, sb);
            } else if (next instanceof SVG.TextSequence) {
                sb.append(textXMLSpaceTransform(((SVG.TextSequence) next).text, z2, !it.hasNext()));
            }
            z2 = false;
        }
    }

    public final RendererState findInheritFromAncestorState(SVG.SvgElementBase svgElementBase) {
        RendererState rendererState = new RendererState();
        updateStyle(rendererState, SVG.Style.getDefaultStyle());
        findInheritFromAncestorState(svgElementBase, rendererState);
        return rendererState;
    }

    public final void findInheritFromAncestorState(SVG.SvgObject svgObject, RendererState rendererState) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (svgObject instanceof SVG.SvgElementBase) {
                arrayList.add(0, (SVG.SvgElementBase) svgObject);
            }
            Object obj = svgObject.parent;
            if (obj == null) {
                break;
            } else {
                svgObject = (SVG.SvgObject) obj;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            updateStyleForElement(rendererState, (SVG.SvgElementBase) it.next());
        }
        RendererState rendererState2 = this.state;
        rendererState.viewBox = rendererState2.viewBox;
        rendererState.viewPort = rendererState2.viewPort;
    }

    public final SVG.Style.TextAnchor getAnchorPosition() {
        SVG.Style.TextAnchor textAnchor;
        SVG.Style style = this.state.style;
        if (style.direction == SVG.Style.TextDirection.LTR || (textAnchor = style.textAnchor) == SVG.Style.TextAnchor.Middle) {
            return style.textAnchor;
        }
        SVG.Style.TextAnchor textAnchor2 = SVG.Style.TextAnchor.Start;
        return textAnchor == textAnchor2 ? SVG.Style.TextAnchor.End : textAnchor2;
    }

    public final Path.FillType getClipRuleFromState() {
        SVG.Style.FillRule fillRule = this.state.style.clipRule;
        return (fillRule == null || fillRule != SVG.Style.FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    public final Path makePathAndBoundingBox(SVG.Circle circle) {
        SVG.Length length = circle.cx;
        float fFloatValueX = length != null ? length.floatValueX(this) : 0.0f;
        SVG.Length length2 = circle.cy;
        float fFloatValueY = length2 != null ? length2.floatValueY(this) : 0.0f;
        float fFloatValue = circle.f3171r.floatValue(this);
        float f2 = fFloatValueX - fFloatValue;
        float f3 = fFloatValueY - fFloatValue;
        float f4 = fFloatValueX + fFloatValue;
        float f5 = fFloatValueY + fFloatValue;
        if (circle.boundingBox == null) {
            float f6 = 2.0f * fFloatValue;
            circle.boundingBox = new SVG.Box(f2, f3, f6, f6);
        }
        float f7 = fFloatValue * BEZIER_ARC_FACTOR;
        Path path = new Path();
        path.moveTo(fFloatValueX, f3);
        float f8 = fFloatValueX + f7;
        float f9 = fFloatValueY - f7;
        path.cubicTo(f8, f3, f4, f9, f4, fFloatValueY);
        float f10 = fFloatValueY + f7;
        path.cubicTo(f4, f10, f8, f5, fFloatValueX, f5);
        float f11 = fFloatValueX - f7;
        path.cubicTo(f11, f5, f2, f10, f2, fFloatValueY);
        path.cubicTo(f2, f9, f11, f3, fFloatValueX, f3);
        path.close();
        return path;
    }

    public final Path makePathAndBoundingBox(SVG.Ellipse ellipse) {
        SVG.Length length = ellipse.cx;
        float fFloatValueX = length != null ? length.floatValueX(this) : 0.0f;
        SVG.Length length2 = ellipse.cy;
        float fFloatValueY = length2 != null ? length2.floatValueY(this) : 0.0f;
        float fFloatValueX2 = ellipse.rx.floatValueX(this);
        float fFloatValueY2 = ellipse.ry.floatValueY(this);
        float f2 = fFloatValueX - fFloatValueX2;
        float f3 = fFloatValueY - fFloatValueY2;
        float f4 = fFloatValueX + fFloatValueX2;
        float f5 = fFloatValueY + fFloatValueY2;
        if (ellipse.boundingBox == null) {
            ellipse.boundingBox = new SVG.Box(f2, f3, fFloatValueX2 * 2.0f, 2.0f * fFloatValueY2);
        }
        float f6 = fFloatValueX2 * BEZIER_ARC_FACTOR;
        float f7 = fFloatValueY2 * BEZIER_ARC_FACTOR;
        Path path = new Path();
        path.moveTo(fFloatValueX, f3);
        float f8 = fFloatValueX + f6;
        float f9 = fFloatValueY - f7;
        path.cubicTo(f8, f3, f4, f9, f4, fFloatValueY);
        float f10 = fFloatValueY + f7;
        path.cubicTo(f4, f10, f8, f5, fFloatValueX, f5);
        float f11 = fFloatValueX - f6;
        path.cubicTo(f11, f5, f2, f10, f2, fFloatValueY);
        path.cubicTo(f2, f9, f11, f3, fFloatValueX, f3);
        path.close();
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    public final Path makePathAndBoundingBox(SVG.Rect rect) {
        float fFloatValueX;
        float fFloatValueY;
        float fMin;
        SVG.Length length;
        float fFloatValueX2;
        SVG.Length length2;
        float fFloatValueY2;
        float fFloatValueX3;
        float fFloatValueY3;
        float f2;
        float f3;
        Path path;
        SVG.Length length3 = rect.rx;
        if (length3 == null && rect.ry == null) {
            fFloatValueX = 0.0f;
        } else {
            if (length3 != null) {
                if (rect.ry == null) {
                    fFloatValueX = length3.floatValueX(this);
                } else {
                    fFloatValueX = length3.floatValueX(this);
                    fFloatValueY = rect.ry.floatValueY(this);
                }
                fMin = Math.min(fFloatValueX, rect.width.floatValueX(this) / 2.0f);
                float fMin2 = Math.min(fFloatValueY, rect.height.floatValueY(this) / 2.0f);
                length = rect.f3177x;
                if (length != null) {
                    fFloatValueX2 = length.floatValueX(this);
                } else {
                    fFloatValueX2 = 0.0f;
                }
                length2 = rect.f3178y;
                if (length2 != null) {
                    fFloatValueY2 = length2.floatValueY(this);
                } else {
                    fFloatValueY2 = 0.0f;
                }
                fFloatValueX3 = rect.width.floatValueX(this);
                fFloatValueY3 = rect.height.floatValueY(this);
                if (rect.boundingBox == null) {
                    rect.boundingBox = new SVG.Box(fFloatValueX2, fFloatValueY2, fFloatValueX3, fFloatValueY3);
                }
                f2 = fFloatValueX3 + fFloatValueX2;
                f3 = fFloatValueY2 + fFloatValueY3;
                path = new Path();
                if (fMin != 0.0f || fMin2 == 0.0f) {
                    path.moveTo(fFloatValueX2, fFloatValueY2);
                    path.lineTo(f2, fFloatValueY2);
                    path.lineTo(f2, f3);
                    path.lineTo(fFloatValueX2, f3);
                    path.lineTo(fFloatValueX2, fFloatValueY2);
                } else {
                    float f4 = fMin * BEZIER_ARC_FACTOR;
                    float f5 = BEZIER_ARC_FACTOR * fMin2;
                    float f6 = fFloatValueY2 + fMin2;
                    path.moveTo(fFloatValueX2, f6);
                    float f7 = f6 - f5;
                    float f8 = fFloatValueX2 + fMin;
                    float f9 = f8 - f4;
                    path.cubicTo(fFloatValueX2, f7, f9, fFloatValueY2, f8, fFloatValueY2);
                    float f10 = f2 - fMin;
                    path.lineTo(f10, fFloatValueY2);
                    float f11 = f10 + f4;
                    path.cubicTo(f11, fFloatValueY2, f2, f7, f2, f6);
                    float f12 = f3 - fMin2;
                    path.lineTo(f2, f12);
                    float f13 = f12 + f5;
                    path.cubicTo(f2, f13, f11, f3, f10, f3);
                    path.lineTo(f8, f3);
                    float f14 = fFloatValueX2;
                    path.cubicTo(f9, f3, f14, f13, fFloatValueX2, f12);
                    path.lineTo(f14, f6);
                }
                path.close();
                return path;
            }
            fFloatValueX = rect.ry.floatValueY(this);
        }
        fFloatValueY = fFloatValueX;
        fMin = Math.min(fFloatValueX, rect.width.floatValueX(this) / 2.0f);
        float fMin3 = Math.min(fFloatValueY, rect.height.floatValueY(this) / 2.0f);
        length = rect.f3177x;
        if (length != null) {
            fFloatValueX2 = length.floatValueX(this);
        } else {
            fFloatValueX2 = 0.0f;
        }
        length2 = rect.f3178y;
        if (length2 != null) {
            fFloatValueY2 = length2.floatValueY(this);
        } else {
            fFloatValueY2 = 0.0f;
        }
        fFloatValueX3 = rect.width.floatValueX(this);
        fFloatValueY3 = rect.height.floatValueY(this);
        if (rect.boundingBox == null) {
            rect.boundingBox = new SVG.Box(fFloatValueX2, fFloatValueY2, fFloatValueX3, fFloatValueY3);
        }
        f2 = fFloatValueX3 + fFloatValueX2;
        f3 = fFloatValueY2 + fFloatValueY3;
        path = new Path();
        if (fMin != 0.0f) {
            path.moveTo(fFloatValueX2, fFloatValueY2);
            path.lineTo(f2, fFloatValueY2);
            path.lineTo(f2, f3);
            path.lineTo(fFloatValueX2, f3);
            path.lineTo(fFloatValueX2, fFloatValueY2);
        } else {
            path.moveTo(fFloatValueX2, fFloatValueY2);
            path.lineTo(f2, fFloatValueY2);
            path.lineTo(f2, f3);
            path.lineTo(fFloatValueX2, f3);
            path.lineTo(fFloatValueX2, fFloatValueY2);
        }
        path.close();
        return path;
    }

    public final SVG.Box makeViewPort(SVG.Length length, SVG.Length length2, SVG.Length length3, SVG.Length length4) {
        float fFloatValueX = length != null ? length.floatValueX(this) : 0.0f;
        float fFloatValueY = length2 != null ? length2.floatValueY(this) : 0.0f;
        RendererState rendererState = this.state;
        SVG.Box box = rendererState.viewBox;
        if (box == null) {
            box = rendererState.viewPort;
        }
        return new SVG.Box(fFloatValueX, fFloatValueY, length3 != null ? length3.floatValueX(this) : box.width, length4 != null ? length4.floatValueY(this) : box.height);
    }

    @TargetApi(19)
    public final Path objectToPath(SVG.SvgElement svgElement, boolean z2) {
        Path pathMakePathAndBoundingBox;
        Path pathCalculateClipPath;
        this.stateStack.push(this.state);
        RendererState rendererState = new RendererState(this.state);
        this.state = rendererState;
        updateStyleForElement(rendererState, svgElement);
        if (!display() || !visible()) {
            this.state = this.stateStack.pop();
            return null;
        }
        if (svgElement instanceof SVG.Use) {
            if (!z2) {
                error("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            SVG.Use use = (SVG.Use) svgElement;
            SVG.SvgElementBase svgElementBaseResolveIRI = svgElement.document.resolveIRI(use.href);
            if (svgElementBaseResolveIRI == null) {
                error("Use reference '%s' not found", use.href);
                this.state = this.stateStack.pop();
                return null;
            }
            if (!(svgElementBaseResolveIRI instanceof SVG.SvgElement)) {
                this.state = this.stateStack.pop();
                return null;
            }
            pathMakePathAndBoundingBox = objectToPath((SVG.SvgElement) svgElementBaseResolveIRI, false);
            if (pathMakePathAndBoundingBox != null) {
                if (use.boundingBox == null) {
                    use.boundingBox = calculatePathBounds(pathMakePathAndBoundingBox);
                }
                Matrix matrix = use.transform;
                if (matrix != null) {
                    pathMakePathAndBoundingBox.transform(matrix);
                }
                if (this.state.style.clipPath != null && (pathCalculateClipPath = calculateClipPath(svgElement, svgElement.boundingBox)) != null) {
                    pathMakePathAndBoundingBox.op(pathCalculateClipPath, Path.Op.INTERSECT);
                }
                this.state = this.stateStack.pop();
                return pathMakePathAndBoundingBox;
            }
            return null;
        }
        if (svgElement instanceof SVG.GraphicsElement) {
            SVG.GraphicsElement graphicsElement = (SVG.GraphicsElement) svgElement;
            if (svgElement instanceof SVG.Path) {
                PathConverter pathConverter = new PathConverter(((SVG.Path) svgElement).f3174d);
                SVG.Box box = svgElement.boundingBox;
                Path path = pathConverter.path;
                if (box == null) {
                    svgElement.boundingBox = calculatePathBounds(path);
                }
                pathMakePathAndBoundingBox = path;
            } else if (svgElement instanceof SVG.Rect) {
                pathMakePathAndBoundingBox = makePathAndBoundingBox((SVG.Rect) svgElement);
            } else if (svgElement instanceof SVG.Circle) {
                pathMakePathAndBoundingBox = makePathAndBoundingBox((SVG.Circle) svgElement);
            } else if (svgElement instanceof SVG.Ellipse) {
                pathMakePathAndBoundingBox = makePathAndBoundingBox((SVG.Ellipse) svgElement);
            } else {
                pathMakePathAndBoundingBox = svgElement instanceof SVG.PolyLine ? makePathAndBoundingBox((SVG.PolyLine) svgElement) : null;
            }
            if (pathMakePathAndBoundingBox != null) {
                if (graphicsElement.boundingBox == null) {
                    graphicsElement.boundingBox = calculatePathBounds(pathMakePathAndBoundingBox);
                }
                Matrix matrix2 = graphicsElement.transform;
                if (matrix2 != null) {
                    pathMakePathAndBoundingBox.transform(matrix2);
                }
                pathMakePathAndBoundingBox.setFillType(getClipRuleFromState());
            }
            return null;
        }
        if (!(svgElement instanceof SVG.Text)) {
            error("Invalid %s element found in clipPath definition", svgElement.getNodeName());
            return null;
        }
        SVG.Text text = (SVG.Text) svgElement;
        List<SVG.Length> list = text.f3182x;
        float fFloatValueY = 0.0f;
        float fFloatValueX = (list == null || list.size() == 0) ? 0.0f : text.f3182x.get(0).floatValueX(this);
        List<SVG.Length> list2 = text.f3183y;
        float fFloatValueY2 = (list2 == null || list2.size() == 0) ? 0.0f : text.f3183y.get(0).floatValueY(this);
        List<SVG.Length> list3 = text.dx;
        float fFloatValueX2 = (list3 == null || list3.size() == 0) ? 0.0f : text.dx.get(0).floatValueX(this);
        List<SVG.Length> list4 = text.dy;
        if (list4 != null && list4.size() != 0) {
            fFloatValueY = text.dy.get(0).floatValueY(this);
        }
        if (this.state.style.textAnchor != SVG.Style.TextAnchor.Start) {
            float fCalculateTextWidth = calculateTextWidth(text);
            if (this.state.style.textAnchor == SVG.Style.TextAnchor.Middle) {
                fCalculateTextWidth /= 2.0f;
            }
            fFloatValueX -= fCalculateTextWidth;
        }
        if (text.boundingBox == null) {
            TextBoundsCalculator textBoundsCalculator = new TextBoundsCalculator(fFloatValueX, fFloatValueY2);
            enumerateTextSpans(text, textBoundsCalculator);
            RectF rectF = textBoundsCalculator.bbox;
            text.boundingBox = new SVG.Box(rectF.left, rectF.top, rectF.width(), textBoundsCalculator.bbox.height());
        }
        Path path2 = new Path();
        enumerateTextSpans(text, new PlainTextToPath(fFloatValueX + fFloatValueX2, fFloatValueY2 + fFloatValueY, path2));
        Matrix matrix3 = text.transform;
        if (matrix3 != null) {
            path2.transform(matrix3);
        }
        path2.setFillType(getClipRuleFromState());
        pathMakePathAndBoundingBox = path2;
        if (this.state.style.clipPath != null) {
            pathMakePathAndBoundingBox.op(pathCalculateClipPath, Path.Op.INTERSECT);
        }
        this.state = this.stateStack.pop();
        return pathMakePathAndBoundingBox;
    }

    public final void popLayer(SVG.Box box) {
        if (this.state.style.mask != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            Canvas canvas = this.canvas;
            canvas.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            canvas.saveLayer(null, paint2, 31);
            SVG.Mask mask = (SVG.Mask) this.document.resolveIRI(this.state.style.mask);
            renderMask(mask, box);
            canvas.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            canvas.saveLayer(null, paint3, 31);
            renderMask(mask, box);
            canvas.restore();
            canvas.restore();
        }
        statePop();
    }

    public final boolean pushLayer() {
        SVG.SvgElementBase svgElementBaseResolveIRI;
        if (this.state.style.opacity.floatValue() >= 1.0f && this.state.style.mask == null) {
            return false;
        }
        this.canvas.saveLayerAlpha(null, clamp255(this.state.style.opacity.floatValue()), 31);
        this.stateStack.push(this.state);
        RendererState rendererState = new RendererState(this.state);
        this.state = rendererState;
        String str = rendererState.style.mask;
        if (str != null && ((svgElementBaseResolveIRI = this.document.resolveIRI(str)) == null || !(svgElementBaseResolveIRI instanceof SVG.Mask))) {
            error("Mask reference '%s' not found", this.state.style.mask);
            this.state.style.mask = null;
        }
        return true;
    }

    public final void render(SVG.Svg svg, SVG.Box box, SVG.Box box2, PreserveAspectRatio preserveAspectRatio) {
        debug("Svg render", new Object[0]);
        if (box.width == 0.0f || box.height == 0.0f) {
            return;
        }
        if (preserveAspectRatio == null && (preserveAspectRatio = svg.preserveAspectRatio) == null) {
            preserveAspectRatio = PreserveAspectRatio.LETTERBOX;
        }
        updateStyleForElement(this.state, svg);
        if (display()) {
            RendererState rendererState = this.state;
            rendererState.viewPort = box;
            if (!rendererState.style.overflow.booleanValue()) {
                SVG.Box box3 = this.state.viewPort;
                setClipRect(box3.minX, box3.minY, box3.width, box3.height);
            }
            checkForClipPath(svg, this.state.viewPort);
            Canvas canvas = this.canvas;
            if (box2 != null) {
                canvas.concat(calculateViewBoxTransform(this.state.viewPort, box2, preserveAspectRatio));
                this.state.viewBox = svg.viewBox;
            } else {
                SVG.Box box4 = this.state.viewPort;
                canvas.translate(box4.minX, box4.minY);
            }
            boolean zPushLayer = pushLayer();
            viewportFill();
            renderChildren(svg, true);
            if (zPushLayer) {
                popLayer(svg.boundingBox);
            }
            updateParentBoundingBox(svg);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void render(SVG.SvgObject svgObject) {
        SVG.Length length;
        String str;
        int iIndexOf;
        Bitmap bitmapDecodeByteArray;
        Set<String> systemLanguage;
        SVG.Length length2;
        Boolean bool;
        if (svgObject instanceof SVG.NotDirectlyRendered) {
            return;
        }
        statePush();
        if ((svgObject instanceof SVG.SvgElementBase) && (bool = ((SVG.SvgElementBase) svgObject).spacePreserve) != null) {
            this.state.spacePreserve = bool.booleanValue();
        }
        if (svgObject instanceof SVG.Svg) {
            SVG.Svg svg = (SVG.Svg) svgObject;
            render(svg, makeViewPort(svg.f3179x, svg.f3180y, svg.width, svg.height), svg.viewBox, svg.preserveAspectRatio);
        } else {
            boolean z2 = svgObject instanceof SVG.Use;
            Bitmap bitmap = null;
            float fFloatValueY = 0.0f;
            Canvas canvas = this.canvas;
            if (z2) {
                SVG.Use use = (SVG.Use) svgObject;
                debug("Use render", new Object[0]);
                SVG.Length length3 = use.width;
                if ((length3 == null || !length3.isZero()) && ((length2 = use.height) == null || !length2.isZero())) {
                    updateStyleForElement(this.state, use);
                    if (display()) {
                        SVG.SvgObject svgObjectResolveIRI = use.document.resolveIRI(use.href);
                        if (svgObjectResolveIRI == null) {
                            error("Use reference '%s' not found", use.href);
                        } else {
                            Matrix matrix = use.transform;
                            if (matrix != null) {
                                canvas.concat(matrix);
                            }
                            SVG.Length length4 = use.f3184x;
                            float fFloatValueX = length4 != null ? length4.floatValueX(this) : 0.0f;
                            SVG.Length length5 = use.f3185y;
                            canvas.translate(fFloatValueX, length5 != null ? length5.floatValueY(this) : 0.0f);
                            checkForClipPath(use, use.boundingBox);
                            boolean zPushLayer = pushLayer();
                            this.parentStack.push(use);
                            this.matrixStack.push(canvas.getMatrix());
                            if (svgObjectResolveIRI instanceof SVG.Svg) {
                                SVG.Svg svg2 = (SVG.Svg) svgObjectResolveIRI;
                                SVG.Box boxMakeViewPort = makeViewPort(null, null, use.width, use.height);
                                statePush();
                                render(svg2, boxMakeViewPort, svg2.viewBox, svg2.preserveAspectRatio);
                                statePop();
                            } else if (svgObjectResolveIRI instanceof SVG.Symbol) {
                                SVG.Length length6 = use.width;
                                if (length6 == null) {
                                    length6 = new SVG.Length(100.0f, SVG.Unit.percent);
                                }
                                SVG.Length length7 = use.height;
                                if (length7 == null) {
                                    length7 = new SVG.Length(100.0f, SVG.Unit.percent);
                                }
                                SVG.Box boxMakeViewPort2 = makeViewPort(null, null, length6, length7);
                                statePush();
                                SVG.Symbol symbol = (SVG.Symbol) svgObjectResolveIRI;
                                debug("Symbol render", new Object[0]);
                                if (boxMakeViewPort2.width != 0.0f && boxMakeViewPort2.height != 0.0f) {
                                    PreserveAspectRatio preserveAspectRatio = symbol.preserveAspectRatio;
                                    if (preserveAspectRatio == null) {
                                        preserveAspectRatio = PreserveAspectRatio.LETTERBOX;
                                    }
                                    updateStyleForElement(this.state, symbol);
                                    RendererState rendererState = this.state;
                                    rendererState.viewPort = boxMakeViewPort2;
                                    if (!rendererState.style.overflow.booleanValue()) {
                                        SVG.Box box = this.state.viewPort;
                                        setClipRect(box.minX, box.minY, box.width, box.height);
                                    }
                                    SVG.Box box2 = symbol.viewBox;
                                    if (box2 != null) {
                                        canvas.concat(calculateViewBoxTransform(this.state.viewPort, box2, preserveAspectRatio));
                                        this.state.viewBox = symbol.viewBox;
                                    } else {
                                        SVG.Box box3 = this.state.viewPort;
                                        canvas.translate(box3.minX, box3.minY);
                                    }
                                    boolean zPushLayer2 = pushLayer();
                                    renderChildren(symbol, true);
                                    if (zPushLayer2) {
                                        popLayer(symbol.boundingBox);
                                    }
                                    updateParentBoundingBox(symbol);
                                }
                                statePop();
                            } else {
                                render(svgObjectResolveIRI);
                            }
                            this.parentStack.pop();
                            this.matrixStack.pop();
                            if (zPushLayer) {
                                popLayer(use.boundingBox);
                            }
                            updateParentBoundingBox(use);
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Switch) {
                SVG.Switch r14 = (SVG.Switch) svgObject;
                debug("Switch render", new Object[0]);
                updateStyleForElement(this.state, r14);
                if (display()) {
                    Matrix matrix2 = r14.transform;
                    if (matrix2 != null) {
                        canvas.concat(matrix2);
                    }
                    checkForClipPath(r14, r14.boundingBox);
                    boolean zPushLayer3 = pushLayer();
                    String language = Locale.getDefault().getLanguage();
                    SVGExternalFileResolver fileResolver = SVG.getFileResolver();
                    for (SVG.SvgObject svgObject2 : r14.children) {
                        if (svgObject2 instanceof SVG.SvgConditional) {
                            SVG.SvgConditional svgConditional = (SVG.SvgConditional) svgObject2;
                            if (svgConditional.getRequiredExtensions() == null && ((systemLanguage = svgConditional.getSystemLanguage()) == null || (!systemLanguage.isEmpty() && systemLanguage.contains(language)))) {
                                Set<String> requiredFeatures = svgConditional.getRequiredFeatures();
                                if (requiredFeatures != null) {
                                    if (supportedFeatures == null) {
                                        initialiseSupportedFeaturesMap();
                                    }
                                    if (requiredFeatures.isEmpty() || !supportedFeatures.containsAll(requiredFeatures)) {
                                    }
                                }
                                Set<String> requiredFormats = svgConditional.getRequiredFormats();
                                if (requiredFormats != null) {
                                    if (!requiredFormats.isEmpty() && fileResolver != null) {
                                        Iterator<String> it = requiredFormats.iterator();
                                        if (it.hasNext()) {
                                            it.next();
                                        }
                                    }
                                }
                                Set<String> requiredFonts = svgConditional.getRequiredFonts();
                                if (requiredFonts != null) {
                                    if (!requiredFonts.isEmpty() && fileResolver != null) {
                                        Iterator<String> it2 = requiredFonts.iterator();
                                        if (it2.hasNext()) {
                                            it2.next();
                                            this.state.style.fontWeight.getClass();
                                            String.valueOf(this.state.style.fontStyle);
                                        }
                                    }
                                }
                                render(svgObject2);
                                break;
                            }
                        }
                    }
                    if (zPushLayer3) {
                        popLayer(r14.boundingBox);
                    }
                    updateParentBoundingBox(r14);
                }
            } else if (svgObject instanceof SVG.Group) {
                SVG.Group group = (SVG.Group) svgObject;
                debug("Group render", new Object[0]);
                updateStyleForElement(this.state, group);
                if (display()) {
                    Matrix matrix3 = group.transform;
                    if (matrix3 != null) {
                        canvas.concat(matrix3);
                    }
                    checkForClipPath(group, group.boundingBox);
                    boolean zPushLayer4 = pushLayer();
                    renderChildren(group, true);
                    if (zPushLayer4) {
                        popLayer(group.boundingBox);
                    }
                    updateParentBoundingBox(group);
                }
            } else if (svgObject instanceof SVG.Image) {
                SVG.Image image = (SVG.Image) svgObject;
                debug("Image render", new Object[0]);
                SVG.Length length8 = image.width;
                if (length8 != null && !length8.isZero() && (length = image.height) != null && !length.isZero() && (str = image.href) != null) {
                    PreserveAspectRatio preserveAspectRatio2 = image.preserveAspectRatio;
                    if (preserveAspectRatio2 == null) {
                        preserveAspectRatio2 = PreserveAspectRatio.LETTERBOX;
                    }
                    if (str.startsWith("data:") && str.length() >= 14 && (iIndexOf = str.indexOf(44)) >= 12 && ";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
                        try {
                            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
                            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                        } catch (Exception e2) {
                            Log.e(TAG, "Could not decode bad Data URL", e2);
                            bitmapDecodeByteArray = null;
                        }
                    } else {
                        bitmapDecodeByteArray = null;
                    }
                    if (bitmapDecodeByteArray != null) {
                        bitmap = bitmapDecodeByteArray;
                    } else if (SVG.getFileResolver() != null) {
                    }
                    if (bitmap == null) {
                        error("Could not locate image '%s'", image.href);
                    } else {
                        SVG.Box box4 = new SVG.Box(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
                        updateStyleForElement(this.state, image);
                        if (display() && visible()) {
                            Matrix matrix4 = image.transform;
                            if (matrix4 != null) {
                                canvas.concat(matrix4);
                            }
                            SVG.Length length9 = image.f3172x;
                            float fFloatValueX2 = length9 != null ? length9.floatValueX(this) : 0.0f;
                            SVG.Length length10 = image.f3173y;
                            float fFloatValueY2 = length10 != null ? length10.floatValueY(this) : 0.0f;
                            float fFloatValueX3 = image.width.floatValueX(this);
                            float fFloatValueX4 = image.height.floatValueX(this);
                            RendererState rendererState2 = this.state;
                            rendererState2.viewPort = new SVG.Box(fFloatValueX2, fFloatValueY2, fFloatValueX3, fFloatValueX4);
                            if (!rendererState2.style.overflow.booleanValue()) {
                                SVG.Box box5 = this.state.viewPort;
                                setClipRect(box5.minX, box5.minY, box5.width, box5.height);
                            }
                            image.boundingBox = this.state.viewPort;
                            updateParentBoundingBox(image);
                            checkForClipPath(image, image.boundingBox);
                            boolean zPushLayer5 = pushLayer();
                            viewportFill();
                            canvas.save();
                            canvas.concat(calculateViewBoxTransform(this.state.viewPort, box4, preserveAspectRatio2));
                            canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(this.state.style.imageRendering != SVG.Style.RenderQuality.optimizeSpeed ? 2 : 0));
                            canvas.restore();
                            if (zPushLayer5) {
                                popLayer(image.boundingBox);
                            }
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Path) {
                SVG.Path path = (SVG.Path) svgObject;
                debug("Path render", new Object[0]);
                if (path.f3174d != null) {
                    updateStyleForElement(this.state, path);
                    if (display() && visible()) {
                        RendererState rendererState3 = this.state;
                        if (rendererState3.hasStroke || rendererState3.hasFill) {
                            Matrix matrix5 = path.transform;
                            if (matrix5 != null) {
                                canvas.concat(matrix5);
                            }
                            PathConverter pathConverter = new PathConverter(path.f3174d);
                            SVG.Box box6 = path.boundingBox;
                            Path path2 = pathConverter.path;
                            if (box6 == null) {
                                path.boundingBox = calculatePathBounds(path2);
                            }
                            updateParentBoundingBox(path);
                            checkForGradientsAndPatterns(path);
                            checkForClipPath(path, path.boundingBox);
                            boolean zPushLayer6 = pushLayer();
                            RendererState rendererState4 = this.state;
                            if (rendererState4.hasFill) {
                                SVG.Style.FillRule fillRule = rendererState4.style.fillRule;
                                path2.setFillType((fillRule == null || fillRule != SVG.Style.FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                doFilledPath(path, path2);
                            }
                            if (this.state.hasStroke) {
                                doStroke(path2);
                            }
                            renderMarkers(path);
                            if (zPushLayer6) {
                                popLayer(path.boundingBox);
                            }
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Rect) {
                SVG.Rect rect = (SVG.Rect) svgObject;
                debug("Rect render", new Object[0]);
                SVG.Length length11 = rect.width;
                if (length11 != null && rect.height != null && !length11.isZero() && !rect.height.isZero()) {
                    updateStyleForElement(this.state, rect);
                    if (display() && visible()) {
                        Matrix matrix6 = rect.transform;
                        if (matrix6 != null) {
                            canvas.concat(matrix6);
                        }
                        Path pathMakePathAndBoundingBox = makePathAndBoundingBox(rect);
                        updateParentBoundingBox(rect);
                        checkForGradientsAndPatterns(rect);
                        checkForClipPath(rect, rect.boundingBox);
                        boolean zPushLayer7 = pushLayer();
                        if (this.state.hasFill) {
                            doFilledPath(rect, pathMakePathAndBoundingBox);
                        }
                        if (this.state.hasStroke) {
                            doStroke(pathMakePathAndBoundingBox);
                        }
                        if (zPushLayer7) {
                            popLayer(rect.boundingBox);
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Circle) {
                SVG.Circle circle = (SVG.Circle) svgObject;
                debug("Circle render", new Object[0]);
                SVG.Length length12 = circle.f3171r;
                if (length12 != null && !length12.isZero()) {
                    updateStyleForElement(this.state, circle);
                    if (display() && visible()) {
                        Matrix matrix7 = circle.transform;
                        if (matrix7 != null) {
                            canvas.concat(matrix7);
                        }
                        Path pathMakePathAndBoundingBox2 = makePathAndBoundingBox(circle);
                        updateParentBoundingBox(circle);
                        checkForGradientsAndPatterns(circle);
                        checkForClipPath(circle, circle.boundingBox);
                        boolean zPushLayer8 = pushLayer();
                        if (this.state.hasFill) {
                            doFilledPath(circle, pathMakePathAndBoundingBox2);
                        }
                        if (this.state.hasStroke) {
                            doStroke(pathMakePathAndBoundingBox2);
                        }
                        if (zPushLayer8) {
                            popLayer(circle.boundingBox);
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Ellipse) {
                SVG.Ellipse ellipse = (SVG.Ellipse) svgObject;
                debug("Ellipse render", new Object[0]);
                SVG.Length length13 = ellipse.rx;
                if (length13 != null && ellipse.ry != null && !length13.isZero() && !ellipse.ry.isZero()) {
                    updateStyleForElement(this.state, ellipse);
                    if (display() && visible()) {
                        Matrix matrix8 = ellipse.transform;
                        if (matrix8 != null) {
                            canvas.concat(matrix8);
                        }
                        Path pathMakePathAndBoundingBox3 = makePathAndBoundingBox(ellipse);
                        updateParentBoundingBox(ellipse);
                        checkForGradientsAndPatterns(ellipse);
                        checkForClipPath(ellipse, ellipse.boundingBox);
                        boolean zPushLayer9 = pushLayer();
                        if (this.state.hasFill) {
                            doFilledPath(ellipse, pathMakePathAndBoundingBox3);
                        }
                        if (this.state.hasStroke) {
                            doStroke(pathMakePathAndBoundingBox3);
                        }
                        if (zPushLayer9) {
                            popLayer(ellipse.boundingBox);
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Line) {
                SVG.Line line = (SVG.Line) svgObject;
                debug("Line render", new Object[0]);
                updateStyleForElement(this.state, line);
                if (display() && visible() && this.state.hasStroke) {
                    Matrix matrix9 = line.transform;
                    if (matrix9 != null) {
                        canvas.concat(matrix9);
                    }
                    SVG.Length length14 = line.x1;
                    float fFloatValueX5 = length14 == null ? 0.0f : length14.floatValueX(this);
                    SVG.Length length15 = line.y1;
                    float fFloatValueY3 = length15 == null ? 0.0f : length15.floatValueY(this);
                    SVG.Length length16 = line.x2;
                    float fFloatValueX6 = length16 == null ? 0.0f : length16.floatValueX(this);
                    SVG.Length length17 = line.y2;
                    fFloatValueY = length17 != null ? length17.floatValueY(this) : 0.0f;
                    if (line.boundingBox == null) {
                        line.boundingBox = new SVG.Box(Math.min(fFloatValueX5, fFloatValueX6), Math.min(fFloatValueY3, fFloatValueY), Math.abs(fFloatValueX6 - fFloatValueX5), Math.abs(fFloatValueY - fFloatValueY3));
                    }
                    Path path3 = new Path();
                    path3.moveTo(fFloatValueX5, fFloatValueY3);
                    path3.lineTo(fFloatValueX6, fFloatValueY);
                    updateParentBoundingBox(line);
                    checkForGradientsAndPatterns(line);
                    checkForClipPath(line, line.boundingBox);
                    boolean zPushLayer10 = pushLayer();
                    doStroke(path3);
                    renderMarkers(line);
                    if (zPushLayer10) {
                        popLayer(line.boundingBox);
                    }
                }
            } else if (svgObject instanceof SVG.Polygon) {
                SVG.Polygon polygon = (SVG.Polygon) svgObject;
                debug("Polygon render", new Object[0]);
                updateStyleForElement(this.state, polygon);
                if (display() && visible()) {
                    RendererState rendererState5 = this.state;
                    if (rendererState5.hasStroke || rendererState5.hasFill) {
                        Matrix matrix10 = polygon.transform;
                        if (matrix10 != null) {
                            canvas.concat(matrix10);
                        }
                        if (polygon.points.length >= 2) {
                            Path pathMakePathAndBoundingBox4 = makePathAndBoundingBox(polygon);
                            updateParentBoundingBox(polygon);
                            checkForGradientsAndPatterns(polygon);
                            checkForClipPath(polygon, polygon.boundingBox);
                            boolean zPushLayer11 = pushLayer();
                            if (this.state.hasFill) {
                                doFilledPath(polygon, pathMakePathAndBoundingBox4);
                            }
                            if (this.state.hasStroke) {
                                doStroke(pathMakePathAndBoundingBox4);
                            }
                            renderMarkers(polygon);
                            if (zPushLayer11) {
                                popLayer(polygon.boundingBox);
                            }
                        }
                    }
                }
            } else if (svgObject instanceof SVG.PolyLine) {
                SVG.PolyLine polyLine = (SVG.PolyLine) svgObject;
                debug("PolyLine render", new Object[0]);
                updateStyleForElement(this.state, polyLine);
                if (display() && visible()) {
                    RendererState rendererState6 = this.state;
                    if (rendererState6.hasStroke || rendererState6.hasFill) {
                        Matrix matrix11 = polyLine.transform;
                        if (matrix11 != null) {
                            canvas.concat(matrix11);
                        }
                        if (polyLine.points.length >= 2) {
                            Path pathMakePathAndBoundingBox5 = makePathAndBoundingBox(polyLine);
                            updateParentBoundingBox(polyLine);
                            SVG.Style.FillRule fillRule2 = this.state.style.fillRule;
                            pathMakePathAndBoundingBox5.setFillType((fillRule2 == null || fillRule2 != SVG.Style.FillRule.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            checkForGradientsAndPatterns(polyLine);
                            checkForClipPath(polyLine, polyLine.boundingBox);
                            boolean zPushLayer12 = pushLayer();
                            if (this.state.hasFill) {
                                doFilledPath(polyLine, pathMakePathAndBoundingBox5);
                            }
                            if (this.state.hasStroke) {
                                doStroke(pathMakePathAndBoundingBox5);
                            }
                            renderMarkers(polyLine);
                            if (zPushLayer12) {
                                popLayer(polyLine.boundingBox);
                            }
                        }
                    }
                }
            } else if (svgObject instanceof SVG.Text) {
                SVG.Text text = (SVG.Text) svgObject;
                debug("Text render", new Object[0]);
                updateStyleForElement(this.state, text);
                if (display()) {
                    Matrix matrix12 = text.transform;
                    if (matrix12 != null) {
                        canvas.concat(matrix12);
                    }
                    List<SVG.Length> list = text.f3182x;
                    float fFloatValueX7 = (list == null || list.size() == 0) ? 0.0f : text.f3182x.get(0).floatValueX(this);
                    List<SVG.Length> list2 = text.f3183y;
                    float fFloatValueY4 = (list2 == null || list2.size() == 0) ? 0.0f : text.f3183y.get(0).floatValueY(this);
                    List<SVG.Length> list3 = text.dx;
                    float fFloatValueX8 = (list3 == null || list3.size() == 0) ? 0.0f : text.dx.get(0).floatValueX(this);
                    List<SVG.Length> list4 = text.dy;
                    if (list4 != null && list4.size() != 0) {
                        fFloatValueY = text.dy.get(0).floatValueY(this);
                    }
                    SVG.Style.TextAnchor anchorPosition = getAnchorPosition();
                    if (anchorPosition != SVG.Style.TextAnchor.Start) {
                        float fCalculateTextWidth = calculateTextWidth(text);
                        if (anchorPosition == SVG.Style.TextAnchor.Middle) {
                            fCalculateTextWidth /= 2.0f;
                        }
                        fFloatValueX7 -= fCalculateTextWidth;
                    }
                    if (text.boundingBox == null) {
                        TextBoundsCalculator textBoundsCalculator = new TextBoundsCalculator(fFloatValueX7, fFloatValueY4);
                        enumerateTextSpans(text, textBoundsCalculator);
                        RectF rectF = textBoundsCalculator.bbox;
                        text.boundingBox = new SVG.Box(rectF.left, rectF.top, rectF.width(), textBoundsCalculator.bbox.height());
                    }
                    updateParentBoundingBox(text);
                    checkForGradientsAndPatterns(text);
                    checkForClipPath(text, text.boundingBox);
                    boolean zPushLayer13 = pushLayer();
                    enumerateTextSpans(text, new PlainTextDrawer(fFloatValueX7 + fFloatValueX8, fFloatValueY4 + fFloatValueY));
                    if (zPushLayer13) {
                        popLayer(text.boundingBox);
                    }
                }
            }
        }
        statePop();
    }

    public final void renderChildren(SVG.SvgConditionalContainer svgConditionalContainer, boolean z2) {
        if (z2) {
            this.parentStack.push(svgConditionalContainer);
            this.matrixStack.push(this.canvas.getMatrix());
        }
        Iterator<SVG.SvgObject> it = svgConditionalContainer.children.iterator();
        while (it.hasNext()) {
            render(it.next());
        }
        if (z2) {
            this.parentStack.pop();
            this.matrixStack.pop();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    public final void renderDocument(SVG svg, RenderOptions renderOptions) {
        boolean z2;
        this.document = svg;
        SVG.Svg svg2 = svg.rootElement;
        CSSParser.Ruleset ruleset = svg.cssRules;
        boolean z3 = false;
        if (svg2 == null) {
            warn("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        SVG.Box box = svg2.viewBox;
        PreserveAspectRatio preserveAspectRatio = svg2.preserveAspectRatio;
        CSSParser.Ruleset ruleset2 = renderOptions.css;
        if (ruleset2 == null) {
            z2 = false;
        } else {
            ArrayList arrayList = ruleset2.rules;
            if ((arrayList != null ? arrayList.size() : 0) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (z2) {
            ruleset.addAll(renderOptions.css);
        }
        this.state = new RendererState();
        this.stateStack = new Stack<>();
        updateStyle(this.state, SVG.Style.getDefaultStyle());
        RendererState rendererState = this.state;
        rendererState.viewPort = null;
        rendererState.spacePreserve = false;
        this.stateStack.push(new RendererState(rendererState));
        this.matrixStack = new Stack<>();
        this.parentStack = new Stack<>();
        Boolean bool = svg2.spacePreserve;
        if (bool != null) {
            this.state.spacePreserve = bool.booleanValue();
        }
        statePush();
        SVG.Box box2 = new SVG.Box(renderOptions.viewPort);
        SVG.Length length = svg2.width;
        if (length != null) {
            box2.width = length.floatValue(this, box2.width);
        }
        SVG.Length length2 = svg2.height;
        if (length2 != null) {
            box2.height = length2.floatValue(this, box2.height);
        }
        render(svg2, box2, box, preserveAspectRatio);
        statePop();
        CSSParser.Ruleset ruleset3 = renderOptions.css;
        if (ruleset3 != null) {
            ArrayList arrayList2 = ruleset3.rules;
            if ((arrayList2 != null ? arrayList2.size() : 0) > 0) {
                z3 = true;
            }
        }
        if (z3) {
            CSSParser.Source source = CSSParser.Source.RenderOptions;
            ArrayList arrayList3 = ruleset.rules;
            if (arrayList3 == null) {
                return;
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                if (((CSSParser.Rule) it.next()).source == source) {
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f7, code lost:
    
        if (r8 != 8) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void renderMarker(com.caverock.androidsvg.SVG.Marker r13, com.caverock.androidsvg.SVGAndroidRenderer.MarkerVector r14) {
        /*
            Method dump skipped, instruction units count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVGAndroidRenderer.renderMarker(com.caverock.androidsvg.SVG$Marker, com.caverock.androidsvg.SVGAndroidRenderer$MarkerVector):void");
    }

    public final void renderMarkers(SVG.GraphicsElement graphicsElement) {
        SVG.Marker marker;
        SVG.Marker marker2;
        SVG.Marker marker3;
        int i2;
        float f2;
        float f3;
        float f4;
        ArrayList arrayList;
        int size;
        SVG.Style style = this.state.style;
        String str = style.markerStart;
        if (str == null && style.markerMid == null && style.markerEnd == null) {
            return;
        }
        if (str == null) {
            marker = null;
        } else {
            SVG.SvgElementBase svgElementBaseResolveIRI = graphicsElement.document.resolveIRI(str);
            if (svgElementBaseResolveIRI != null) {
                marker = (SVG.Marker) svgElementBaseResolveIRI;
            } else {
                error("Marker reference '%s' not found", this.state.style.markerStart);
                marker = null;
            }
        }
        String str2 = this.state.style.markerMid;
        if (str2 == null) {
            marker2 = null;
        } else {
            SVG.SvgElementBase svgElementBaseResolveIRI2 = graphicsElement.document.resolveIRI(str2);
            if (svgElementBaseResolveIRI2 != null) {
                marker2 = (SVG.Marker) svgElementBaseResolveIRI2;
            } else {
                error("Marker reference '%s' not found", this.state.style.markerMid);
                marker2 = null;
            }
        }
        String str3 = this.state.style.markerEnd;
        if (str3 == null) {
            marker3 = null;
        } else {
            SVG.SvgElementBase svgElementBaseResolveIRI3 = graphicsElement.document.resolveIRI(str3);
            if (svgElementBaseResolveIRI3 != null) {
                marker3 = (SVG.Marker) svgElementBaseResolveIRI3;
            } else {
                error("Marker reference '%s' not found", this.state.style.markerEnd);
                marker3 = null;
            }
        }
        float f5 = 0.0f;
        if (graphicsElement instanceof SVG.Path) {
            arrayList = new MarkerPositionCalculator(this, ((SVG.Path) graphicsElement).f3174d).markers;
            f3 = 0.0f;
            i2 = 1;
        } else if (graphicsElement instanceof SVG.Line) {
            SVG.Line line = (SVG.Line) graphicsElement;
            SVG.Length length = line.x1;
            float fFloatValueX = length != null ? length.floatValueX(this) : 0.0f;
            SVG.Length length2 = line.y1;
            float fFloatValueY = length2 != null ? length2.floatValueY(this) : 0.0f;
            SVG.Length length3 = line.x2;
            float fFloatValueX2 = length3 != null ? length3.floatValueX(this) : 0.0f;
            SVG.Length length4 = line.y2;
            float fFloatValueY2 = length4 != null ? length4.floatValueY(this) : 0.0f;
            ArrayList arrayList2 = new ArrayList(2);
            float f6 = fFloatValueX2 - fFloatValueX;
            i2 = 1;
            float f7 = fFloatValueY2 - fFloatValueY;
            arrayList2.add(new MarkerVector(fFloatValueX, fFloatValueY, f6, f7));
            arrayList2.add(new MarkerVector(fFloatValueX2, fFloatValueY2, f6, f7));
            f3 = 0.0f;
            arrayList = arrayList2;
        } else {
            i2 = 1;
            SVG.PolyLine polyLine = (SVG.PolyLine) graphicsElement;
            int length5 = polyLine.points.length;
            if (length5 < 2) {
                arrayList = null;
                f3 = 0.0f;
            } else {
                ArrayList arrayList3 = new ArrayList();
                float[] fArr = polyLine.points;
                MarkerVector markerVector = new MarkerVector(fArr[0], fArr[1], 0.0f, 0.0f);
                int i3 = 2;
                float f8 = 0.0f;
                float f9 = 0.0f;
                while (true) {
                    f2 = markerVector.f3187y;
                    f3 = f5;
                    f4 = markerVector.f3186x;
                    if (i3 >= length5) {
                        break;
                    }
                    float[] fArr2 = polyLine.points;
                    float f10 = fArr2[i3];
                    float f11 = fArr2[i3 + 1];
                    markerVector.add(f10, f11);
                    arrayList3.add(markerVector);
                    markerVector = new MarkerVector(f10, f11, f10 - f4, f11 - f2);
                    i3 += 2;
                    f9 = f11;
                    f8 = f10;
                    f5 = f3;
                }
                if (polyLine instanceof SVG.Polygon) {
                    float[] fArr3 = polyLine.points;
                    float f12 = fArr3[0];
                    if (f8 != f12) {
                        float f13 = fArr3[1];
                        if (f9 != f13) {
                            markerVector.add(f12, f13);
                            arrayList3.add(markerVector);
                            MarkerVector markerVector2 = new MarkerVector(f12, f13, f12 - f4, f13 - f2);
                            markerVector2.add((MarkerVector) arrayList3.get(0));
                            arrayList3.add(markerVector2);
                            arrayList3.set(0, markerVector2);
                        }
                    }
                } else {
                    arrayList3.add(markerVector);
                }
                arrayList = arrayList3;
            }
        }
        if (arrayList == null || (size = arrayList.size()) == 0) {
            return;
        }
        SVG.Style style2 = this.state.style;
        style2.markerEnd = null;
        style2.markerMid = null;
        style2.markerStart = null;
        if (marker != null) {
            renderMarker(marker, (MarkerVector) arrayList.get(0));
        }
        if (marker2 != null && arrayList.size() > 2) {
            MarkerVector markerVector3 = (MarkerVector) arrayList.get(0);
            MarkerVector markerVector4 = (MarkerVector) arrayList.get(i2);
            int i4 = 1;
            while (i4 < size - 1) {
                i4++;
                MarkerVector markerVector5 = (MarkerVector) arrayList.get(i4);
                if (markerVector4.isAmbiguous) {
                    float f14 = markerVector4.dx;
                    float f15 = markerVector4.dy;
                    float f16 = markerVector4.f3186x;
                    float f17 = f16 - markerVector3.f3186x;
                    float f18 = markerVector4.f3187y;
                    float f19 = ((f18 - markerVector3.f3187y) * f15) + (f17 * f14);
                    if (f19 == f3) {
                        f19 = ((markerVector5.f3186x - f16) * f14) + ((markerVector5.f3187y - f18) * f15);
                    }
                    if (f19 <= f3 && (f19 != f3 || (f14 <= f3 && f15 < f3))) {
                        markerVector4.dx = -f14;
                        markerVector4.dy = -f15;
                    }
                }
                renderMarker(marker2, markerVector4);
                markerVector3 = markerVector4;
                markerVector4 = markerVector5;
            }
        }
        if (marker3 != null) {
            renderMarker(marker3, (MarkerVector) arrayList.get(size - 1));
        }
    }

    public final void renderMask(SVG.Mask mask, SVG.Box box) {
        float fFloatValueX;
        float fFloatValueY;
        debug("Mask render", new Object[0]);
        Boolean bool = mask.maskUnitsAreUser;
        if (bool == null || !bool.booleanValue()) {
            SVG.Length length = mask.width;
            float fFloatValue = length != null ? length.floatValue(this, 1.0f) : 1.2f;
            SVG.Length length2 = mask.height;
            float fFloatValue2 = length2 != null ? length2.floatValue(this, 1.0f) : 1.2f;
            fFloatValueX = fFloatValue * box.width;
            fFloatValueY = fFloatValue2 * box.height;
        } else {
            SVG.Length length3 = mask.width;
            fFloatValueX = length3 != null ? length3.floatValueX(this) : box.width;
            SVG.Length length4 = mask.height;
            fFloatValueY = length4 != null ? length4.floatValueY(this) : box.height;
        }
        if (fFloatValueX == 0.0f || fFloatValueY == 0.0f) {
            return;
        }
        statePush();
        RendererState rendererStateFindInheritFromAncestorState = findInheritFromAncestorState(mask);
        this.state = rendererStateFindInheritFromAncestorState;
        rendererStateFindInheritFromAncestorState.style.opacity = Float.valueOf(1.0f);
        boolean zPushLayer = pushLayer();
        Canvas canvas = this.canvas;
        canvas.save();
        Boolean bool2 = mask.maskContentUnitsAreUser;
        if (bool2 != null && !bool2.booleanValue()) {
            canvas.translate(box.minX, box.minY);
            canvas.scale(box.width, box.height);
        }
        renderChildren(mask, false);
        canvas.restore();
        if (zPushLayer) {
            popLayer(box);
        }
        statePop();
    }

    public final void setClipRect(float f2, float f3, float f4, float f5) {
        float fFloatValueX = f4 + f2;
        float fFloatValueY = f5 + f3;
        SVG.CSSClipRect cSSClipRect = this.state.style.clip;
        if (cSSClipRect != null) {
            f2 += cSSClipRect.left.floatValueX(this);
            f3 += this.state.style.clip.top.floatValueY(this);
            fFloatValueX -= this.state.style.clip.right.floatValueX(this);
            fFloatValueY -= this.state.style.clip.bottom.floatValueY(this);
        }
        this.canvas.clipRect(f2, f3, fFloatValueX, fFloatValueY);
    }

    public final void statePop() {
        this.canvas.restore();
        this.state = this.stateStack.pop();
    }

    public final void statePush() {
        this.canvas.save();
        this.stateStack.push(this.state);
        this.state = new RendererState(this.state);
    }

    public final String textXMLSpaceTransform(String str, boolean z2, boolean z3) {
        if (this.state.spacePreserve) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z2) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z3) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    public final void updateParentBoundingBox(SVG.SvgElement svgElement) {
        if (svgElement.parent == null || svgElement.boundingBox == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (this.matrixStack.peek().invert(matrix)) {
            SVG.Box box = svgElement.boundingBox;
            float f2 = box.minX;
            float f3 = box.minY;
            float fMaxX = box.maxX();
            SVG.Box box2 = svgElement.boundingBox;
            float f4 = box2.minY;
            float fMaxX2 = box2.maxX();
            float fMaxY = svgElement.boundingBox.maxY();
            SVG.Box box3 = svgElement.boundingBox;
            float[] fArr = {f2, f3, fMaxX, f4, fMaxX2, fMaxY, box3.minX, box3.maxY()};
            matrix.preConcat(this.canvas.getMatrix());
            matrix.mapPoints(fArr);
            float f5 = fArr[0];
            float f6 = fArr[1];
            RectF rectF = new RectF(f5, f6, f5, f6);
            for (int i2 = 2; i2 <= 6; i2 += 2) {
                float f7 = fArr[i2];
                if (f7 < rectF.left) {
                    rectF.left = f7;
                }
                if (f7 > rectF.right) {
                    rectF.right = f7;
                }
                float f8 = fArr[i2 + 1];
                if (f8 < rectF.top) {
                    rectF.top = f8;
                }
                if (f8 > rectF.bottom) {
                    rectF.bottom = f8;
                }
            }
            SVG.SvgElement svgElement2 = (SVG.SvgElement) this.parentStack.peek();
            SVG.Box box4 = svgElement2.boundingBox;
            if (box4 == null) {
                svgElement2.boundingBox = SVG.Box.fromLimits(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            SVG.Box boxFromLimits = SVG.Box.fromLimits(rectF.left, rectF.top, rectF.right, rectF.bottom);
            box4.getClass();
            float f9 = boxFromLimits.minX;
            if (f9 < box4.minX) {
                box4.minX = f9;
            }
            float f10 = boxFromLimits.minY;
            if (f10 < box4.minY) {
                box4.minY = f10;
            }
            if (boxFromLimits.maxX() > box4.maxX()) {
                box4.width = boxFromLimits.maxX() - box4.minX;
            }
            if (boxFromLimits.maxY() > box4.maxY()) {
                box4.height = boxFromLimits.maxY() - box4.minY;
            }
        }
    }

    public final void updateStyle(RendererState rendererState, SVG.Style style) {
        if (isSpecified(style, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM)) {
            rendererState.style.color = style.color;
        }
        if (isSpecified(style, 2048L)) {
            rendererState.style.opacity = style.opacity;
        }
        if (isSpecified(style, 1L)) {
            rendererState.style.fill = style.fill;
            SVG.SvgPaint svgPaint = style.fill;
            rendererState.hasFill = (svgPaint == null || svgPaint == SVG.Colour.TRANSPARENT) ? false : true;
        }
        if (isSpecified(style, 4L)) {
            rendererState.style.fillOpacity = style.fillOpacity;
        }
        if (isSpecified(style, 6149L)) {
            setPaintColour(rendererState, true, rendererState.style.fill);
        }
        if (isSpecified(style, 2L)) {
            rendererState.style.fillRule = style.fillRule;
        }
        if (isSpecified(style, 8L)) {
            rendererState.style.stroke = style.stroke;
            SVG.SvgPaint svgPaint2 = style.stroke;
            rendererState.hasStroke = (svgPaint2 == null || svgPaint2 == SVG.Colour.TRANSPARENT) ? false : true;
        }
        if (isSpecified(style, 16L)) {
            rendererState.style.strokeOpacity = style.strokeOpacity;
        }
        if (isSpecified(style, 6168L)) {
            setPaintColour(rendererState, false, rendererState.style.stroke);
        }
        if (isSpecified(style, 34359738368L)) {
            rendererState.style.vectorEffect = style.vectorEffect;
        }
        if (isSpecified(style, 32L)) {
            SVG.Style style2 = rendererState.style;
            SVG.Length length = style.strokeWidth;
            style2.strokeWidth = length;
            rendererState.strokePaint.setStrokeWidth(length.floatValue(this));
        }
        if (isSpecified(style, 64L)) {
            SVG.Style style3 = rendererState.style;
            Paint paint = rendererState.strokePaint;
            style3.strokeLineCap = style.strokeLineCap;
            int i2 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVG$Style$LineCap[style.strokeLineCap.ordinal()];
            if (i2 == 1) {
                paint.setStrokeCap(Paint.Cap.BUTT);
            } else if (i2 == 2) {
                paint.setStrokeCap(Paint.Cap.ROUND);
            } else if (i2 == 3) {
                paint.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (isSpecified(style, 128L)) {
            SVG.Style style4 = rendererState.style;
            Paint paint2 = rendererState.strokePaint;
            style4.strokeLineJoin = style.strokeLineJoin;
            int i3 = AnonymousClass1.$SwitchMap$com$caverock$androidsvg$SVG$Style$LineJoin[style.strokeLineJoin.ordinal()];
            if (i3 == 1) {
                paint2.setStrokeJoin(Paint.Join.MITER);
            } else if (i3 == 2) {
                paint2.setStrokeJoin(Paint.Join.ROUND);
            } else if (i3 == 3) {
                paint2.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (isSpecified(style, 256L)) {
            rendererState.style.strokeMiterLimit = style.strokeMiterLimit;
            rendererState.strokePaint.setStrokeMiter(style.strokeMiterLimit.floatValue());
        }
        if (isSpecified(style, 512L)) {
            rendererState.style.strokeDashArray = style.strokeDashArray;
        }
        if (isSpecified(style, 1024L)) {
            rendererState.style.strokeDashOffset = style.strokeDashOffset;
        }
        Typeface typefaceCheckGenericFont = null;
        if (isSpecified(style, 1536L)) {
            SVG.Style style5 = rendererState.style;
            Paint paint3 = rendererState.strokePaint;
            SVG.Length[] lengthArr = style5.strokeDashArray;
            if (lengthArr == null) {
                paint3.setPathEffect(null);
            } else {
                int length2 = lengthArr.length;
                int i4 = length2 % 2 == 0 ? length2 : length2 * 2;
                float[] fArr = new float[i4];
                float f2 = 0.0f;
                for (int i5 = 0; i5 < i4; i5++) {
                    float fFloatValue = style5.strokeDashArray[i5 % length2].floatValue(this);
                    fArr[i5] = fFloatValue;
                    f2 += fFloatValue;
                }
                if (f2 == 0.0f) {
                    paint3.setPathEffect(null);
                } else {
                    float fFloatValue2 = style5.strokeDashOffset.floatValue(this);
                    if (fFloatValue2 < 0.0f) {
                        fFloatValue2 = (fFloatValue2 % f2) + f2;
                    }
                    paint3.setPathEffect(new DashPathEffect(fArr, fFloatValue2));
                }
            }
        }
        if (isSpecified(style, 16384L)) {
            float textSize = this.state.fillPaint.getTextSize();
            rendererState.style.fontSize = style.fontSize;
            rendererState.fillPaint.setTextSize(style.fontSize.floatValue(this, textSize));
            rendererState.strokePaint.setTextSize(style.fontSize.floatValue(this, textSize));
        }
        if (isSpecified(style, PlaybackStateCompat.ACTION_PLAY_FROM_URI)) {
            rendererState.style.fontFamily = style.fontFamily;
        }
        if (isSpecified(style, PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID)) {
            if (style.fontWeight.intValue() == -1 && rendererState.style.fontWeight.intValue() > 100) {
                SVG.Style style6 = rendererState.style;
                style6.fontWeight = Integer.valueOf(style6.fontWeight.intValue() - 100);
            } else if (style.fontWeight.intValue() != 1 || rendererState.style.fontWeight.intValue() >= 900) {
                rendererState.style.fontWeight = style.fontWeight;
            } else {
                SVG.Style style7 = rendererState.style;
                style7.fontWeight = Integer.valueOf(style7.fontWeight.intValue() + 100);
            }
        }
        if (isSpecified(style, PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH)) {
            rendererState.style.fontStyle = style.fontStyle;
        }
        if (isSpecified(style, 106496L)) {
            SVG.Style style8 = rendererState.style;
            if (style8.fontFamily != null && this.document != null) {
                SVGExternalFileResolver fileResolver = SVG.getFileResolver();
                Iterator<String> it = style8.fontFamily.iterator();
                Typeface typefaceCheckGenericFont2 = null;
                while (it.hasNext()) {
                    typefaceCheckGenericFont2 = checkGenericFont(it.next(), style8.fontWeight, style8.fontStyle);
                    if (typefaceCheckGenericFont2 == null && fileResolver != null) {
                        style8.fontWeight.getClass();
                        String.valueOf(style8.fontStyle);
                        typefaceCheckGenericFont2 = null;
                    }
                    if (typefaceCheckGenericFont2 != null) {
                        break;
                    }
                }
                typefaceCheckGenericFont = typefaceCheckGenericFont2;
            }
            if (typefaceCheckGenericFont == null) {
                typefaceCheckGenericFont = checkGenericFont("serif", style8.fontWeight, style8.fontStyle);
            }
            rendererState.fillPaint.setTypeface(typefaceCheckGenericFont);
            rendererState.strokePaint.setTypeface(typefaceCheckGenericFont);
        }
        if (isSpecified(style, PlaybackStateCompat.ACTION_PREPARE_FROM_URI)) {
            SVG.Style style9 = rendererState.style;
            Paint paint4 = rendererState.strokePaint;
            Paint paint5 = rendererState.fillPaint;
            style9.textDecoration = style.textDecoration;
            SVG.Style.TextDecoration textDecoration = style.textDecoration;
            SVG.Style.TextDecoration textDecoration2 = SVG.Style.TextDecoration.LineThrough;
            paint5.setStrikeThruText(textDecoration == textDecoration2);
            SVG.Style.TextDecoration textDecoration3 = style.textDecoration;
            SVG.Style.TextDecoration textDecoration4 = SVG.Style.TextDecoration.Underline;
            paint5.setUnderlineText(textDecoration3 == textDecoration4);
            paint4.setStrikeThruText(style.textDecoration == textDecoration2);
            paint4.setUnderlineText(style.textDecoration == textDecoration4);
        }
        if (isSpecified(style, 68719476736L)) {
            rendererState.style.direction = style.direction;
        }
        if (isSpecified(style, PlaybackStateCompat.ACTION_SET_REPEAT_MODE)) {
            rendererState.style.textAnchor = style.textAnchor;
        }
        if (isSpecified(style, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED)) {
            rendererState.style.overflow = style.overflow;
        }
        if (isSpecified(style, 2097152L)) {
            rendererState.style.markerStart = style.markerStart;
        }
        if (isSpecified(style, 4194304L)) {
            rendererState.style.markerMid = style.markerMid;
        }
        if (isSpecified(style, 8388608L)) {
            rendererState.style.markerEnd = style.markerEnd;
        }
        if (isSpecified(style, CxxInspectorPackagerConnection.MAX_QUEUE_SIZE)) {
            rendererState.style.display = style.display;
        }
        if (isSpecified(style, 33554432L)) {
            rendererState.style.visibility = style.visibility;
        }
        if (isSpecified(style, 1048576L)) {
            rendererState.style.clip = style.clip;
        }
        if (isSpecified(style, 268435456L)) {
            rendererState.style.clipPath = style.clipPath;
        }
        if (isSpecified(style, 536870912L)) {
            rendererState.style.clipRule = style.clipRule;
        }
        if (isSpecified(style, Constants.GB)) {
            rendererState.style.mask = style.mask;
        }
        if (isSpecified(style, 67108864L)) {
            rendererState.style.stopColor = style.stopColor;
        }
        if (isSpecified(style, 134217728L)) {
            rendererState.style.stopOpacity = style.stopOpacity;
        }
        if (isSpecified(style, 8589934592L)) {
            rendererState.style.viewportFill = style.viewportFill;
        }
        if (isSpecified(style, 17179869184L)) {
            rendererState.style.viewportFillOpacity = style.viewportFillOpacity;
        }
        if (isSpecified(style, 137438953472L)) {
            rendererState.style.imageRendering = style.imageRendering;
        }
    }

    public final void updateStyleForElement(RendererState rendererState, SVG.SvgElementBase svgElementBase) {
        boolean z2 = svgElementBase.parent == null;
        SVG.Style style = rendererState.style;
        Float fValueOf = Float.valueOf(1.0f);
        Boolean bool = Boolean.TRUE;
        style.display = bool;
        if (!z2) {
            bool = Boolean.FALSE;
        }
        style.overflow = bool;
        style.clip = null;
        style.clipPath = null;
        style.opacity = fValueOf;
        style.stopColor = SVG.Colour.BLACK;
        style.stopOpacity = fValueOf;
        style.mask = null;
        style.solidColor = null;
        style.solidOpacity = fValueOf;
        style.viewportFill = null;
        style.viewportFillOpacity = fValueOf;
        style.vectorEffect = SVG.Style.VectorEffect.None;
        SVG.Style style2 = svgElementBase.baseStyle;
        if (style2 != null) {
            updateStyle(rendererState, style2);
        }
        ArrayList arrayList = this.document.cssRules.rules;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (CSSParser.Rule rule : this.document.cssRules.rules) {
                if (CSSParser.ruleMatch(null, rule.selector, svgElementBase)) {
                    updateStyle(rendererState, rule.style);
                }
            }
        }
        SVG.Style style3 = svgElementBase.style;
        if (style3 != null) {
            updateStyle(rendererState, style3);
        }
    }

    public final void viewportFill() {
        int iColourWithOpacity;
        SVG.Style style = this.state.style;
        SVG.SvgPaint svgPaint = style.viewportFill;
        if (svgPaint instanceof SVG.Colour) {
            iColourWithOpacity = ((SVG.Colour) svgPaint).colour;
        } else if (!(svgPaint instanceof SVG.CurrentColor)) {
            return;
        } else {
            iColourWithOpacity = style.color.colour;
        }
        Float f2 = style.viewportFillOpacity;
        if (f2 != null) {
            iColourWithOpacity = colourWithOpacity(iColourWithOpacity, f2.floatValue());
        }
        this.canvas.drawColor(iColourWithOpacity);
    }

    public final boolean visible() {
        Boolean bool = this.state.style.visibility;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
