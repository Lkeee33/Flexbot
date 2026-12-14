package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes15.dex */
@SuppressLint({"ViewConstructor"})
public class GroupView extends RenderableView {
    public ReadableMap mFont;
    public GlyphContext mGlyphContext;
    public Bitmap mLayerBitmap;
    public Canvas mLayerCanvas;
    public final Paint mLayerPaint;

    public GroupView(ReactContext reactContext) {
        super(reactContext);
        this.mLayerPaint = new Paint(1);
    }

    private static <T> T requireNonNull(T t2) {
        t2.getClass();
        return t2;
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public void draw(Canvas canvas, Paint paint, float f2) {
        setupGlyphContext(canvas);
        clip(canvas, paint);
        drawGroup(canvas, paint, f2);
        renderMarkers(canvas, paint, f2);
    }

    public void drawGroup(Canvas canvas, Paint paint, float f2) {
        pushGlyphContext();
        SvgView svgView = getSvgView();
        RectF rectF = new RectF();
        if (this.mOpacity != 1.0f) {
            Bitmap bitmap = this.mLayerBitmap;
            if (bitmap == null) {
                this.mLayerBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
                this.mLayerCanvas = new Canvas(this.mLayerBitmap);
            } else {
                bitmap.recycle();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
                this.mLayerBitmap = bitmapCreateBitmap;
                this.mLayerCanvas.setBitmap(bitmapCreateBitmap);
            }
            this.mLayerCanvas.save();
            this.mLayerCanvas.setMatrix(canvas.getMatrix());
        } else {
            this.mLayerCanvas = canvas;
        }
        this.elements = new ArrayList<>();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if ((childAt instanceof MaskView) || (childAt instanceof ClipPathView)) {
                ((RenderableView) childAt).mergeProperties(this);
            } else if (childAt instanceof VirtualView) {
                VirtualView virtualView = (VirtualView) childAt;
                if (!"none".equals(virtualView.mDisplay)) {
                    boolean z2 = virtualView instanceof RenderableView;
                    if (z2) {
                        ((RenderableView) virtualView).mergeProperties(this);
                    }
                    int iSaveAndSetupCanvas = virtualView.saveAndSetupCanvas(this.mLayerCanvas, this.mCTM);
                    virtualView.render(this.mLayerCanvas, paint, f2);
                    RectF clientRect = virtualView.getClientRect();
                    if (clientRect != null) {
                        rectF.union(clientRect);
                    }
                    virtualView.restoreCanvas(this.mLayerCanvas, iSaveAndSetupCanvas);
                    if (z2) {
                        ((RenderableView) virtualView).resetProperties();
                    }
                    if (virtualView.isResponsible()) {
                        svgView.enableTouchEvents();
                    }
                    ArrayList<PathElement> arrayList = virtualView.elements;
                    if (arrayList != null) {
                        this.elements.addAll(arrayList);
                    }
                }
            } else if (childAt instanceof SvgView) {
                SvgView svgView2 = (SvgView) childAt;
                if (svgView2.getChildCount() > 0) {
                    View childAt2 = svgView2.getChildAt(0);
                    if (childAt2 instanceof GroupView) {
                        ((GroupView) childAt2).mergeProperties(this);
                    }
                }
                svgView2.drawChildren(canvas);
                if (svgView2.isResponsible()) {
                    svgView.enableTouchEvents();
                }
            }
        }
        if (this.mOpacity != 1.0f) {
            this.mLayerCanvas.restore();
            int iSave = canvas.save();
            canvas.setMatrix(null);
            int i3 = (int) (this.mOpacity * 255.0f);
            Paint paint2 = this.mLayerPaint;
            paint2.setAlpha(i3);
            Bitmap bitmap2 = this.mLayerBitmap;
            if (bitmap2 != null) {
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, paint2);
            }
            canvas.restoreToCount(iSave);
        }
        setClientRect(rectF);
        popGlyphContext();
    }

    public final void drawPath(Canvas canvas, Paint paint, float f2) {
        super.draw(canvas, paint, f2);
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public Path getPath(Canvas canvas, Paint paint) {
        Path path = this.mPath;
        if (path != null) {
            return path;
        }
        this.mPath = new Path();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (!(childAt instanceof MaskView) && (childAt instanceof VirtualView)) {
                VirtualView virtualView = (VirtualView) childAt;
                Matrix matrix = virtualView.mMatrix;
                Path path2 = virtualView.getPath(canvas, paint);
                if (path2 != null) {
                    this.mPath.addPath(path2, matrix);
                }
            }
        }
        return this.mPath;
    }

    public Path getPath$1(Canvas canvas, Paint paint) {
        Region.Op op = Region.Op.UNION;
        Path path = new Path();
        Path.Op opValueOf = Path.Op.valueOf(op.name());
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (!(childAt instanceof MaskView) && (childAt instanceof VirtualView)) {
                VirtualView virtualView = (VirtualView) childAt;
                Matrix matrix = virtualView.mMatrix;
                Path path$1 = virtualView instanceof GroupView ? ((GroupView) virtualView).getPath$1(canvas, paint) : virtualView.getPath(canvas, paint);
                path$1.transform(matrix);
                path.op(path$1, opValueOf);
            }
        }
        return path;
    }

    public final GlyphContext getTextRootGlyphContext() {
        return ((GroupView) requireNonNull(getTextRoot())).mGlyphContext;
    }

    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    public int hitTest(float[] fArr) {
        int iReactTagForTouch;
        VirtualView virtualView;
        int iHitTest;
        if (!this.mInvertible) {
            return -1;
        }
        float[] fArr2 = new float[2];
        this.mInvMatrix.mapPoints(fArr2, fArr);
        int iRound = Math.round(fArr2[0]);
        int iRound2 = Math.round(fArr2[1]);
        Path clipPath = getClipPath();
        if (clipPath != null) {
            if (this.mClipRegionPath != clipPath) {
                this.mClipRegionPath = clipPath;
                RectF rectF = new RectF();
                this.mClipBounds = rectF;
                clipPath.computeBounds(rectF, true);
                this.mClipRegion = getRegion(clipPath, this.mClipBounds);
            }
            if (!this.mClipRegion.contains(iRound, iRound2)) {
                return -1;
            }
        }
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt instanceof VirtualView) {
                if (!(childAt instanceof MaskView) && (iHitTest = (virtualView = (VirtualView) childAt).hitTest(fArr2)) != -1) {
                    return (virtualView.isResponsible() || iHitTest != childAt.getId()) ? iHitTest : getId();
                }
            } else if ((childAt instanceof SvgView) && (iReactTagForTouch = ((SvgView) childAt).reactTagForTouch(fArr2[0], fArr2[1])) != childAt.getId()) {
                return iReactTagForTouch;
            }
        }
        return -1;
    }

    public void popGlyphContext() {
        GlyphContext textRootGlyphContext = getTextRootGlyphContext();
        ArrayList<double[]> arrayList = textRootGlyphContext.mRsContext;
        ArrayList<SVGLength[]> arrayList2 = textRootGlyphContext.mDYsContext;
        ArrayList<SVGLength[]> arrayList3 = textRootGlyphContext.mDXsContext;
        ArrayList<SVGLength[]> arrayList4 = textRootGlyphContext.mYsContext;
        ArrayList<SVGLength[]> arrayList5 = textRootGlyphContext.mXsContext;
        ArrayList<FontData> arrayList6 = textRootGlyphContext.mFontContext;
        arrayList6.remove(textRootGlyphContext.mTop);
        ArrayList<Integer> arrayList7 = textRootGlyphContext.mXsIndices;
        arrayList7.remove(textRootGlyphContext.mTop);
        ArrayList<Integer> arrayList8 = textRootGlyphContext.mYsIndices;
        arrayList8.remove(textRootGlyphContext.mTop);
        ArrayList<Integer> arrayList9 = textRootGlyphContext.mDXsIndices;
        arrayList9.remove(textRootGlyphContext.mTop);
        ArrayList<Integer> arrayList10 = textRootGlyphContext.mDYsIndices;
        arrayList10.remove(textRootGlyphContext.mTop);
        ArrayList<Integer> arrayList11 = textRootGlyphContext.mRsIndices;
        arrayList11.remove(textRootGlyphContext.mTop);
        int i2 = textRootGlyphContext.mTop - 1;
        textRootGlyphContext.mTop = i2;
        int i3 = textRootGlyphContext.mXsIndex;
        int i4 = textRootGlyphContext.mYsIndex;
        int i5 = textRootGlyphContext.mDXsIndex;
        int i6 = textRootGlyphContext.mDYsIndex;
        int i7 = textRootGlyphContext.mRsIndex;
        textRootGlyphContext.topFont = arrayList6.get(i2);
        textRootGlyphContext.mXsIndex = arrayList7.get(textRootGlyphContext.mTop).intValue();
        textRootGlyphContext.mYsIndex = arrayList8.get(textRootGlyphContext.mTop).intValue();
        textRootGlyphContext.mDXsIndex = arrayList9.get(textRootGlyphContext.mTop).intValue();
        textRootGlyphContext.mDYsIndex = arrayList10.get(textRootGlyphContext.mTop).intValue();
        textRootGlyphContext.mRsIndex = arrayList11.get(textRootGlyphContext.mTop).intValue();
        if (i3 != textRootGlyphContext.mXsIndex) {
            arrayList5.remove(i3);
            textRootGlyphContext.mXs = arrayList5.get(textRootGlyphContext.mXsIndex);
            textRootGlyphContext.mXIndex = textRootGlyphContext.mXIndices.get(textRootGlyphContext.mXsIndex).intValue();
        }
        if (i4 != textRootGlyphContext.mYsIndex) {
            arrayList4.remove(i4);
            textRootGlyphContext.mYs = arrayList4.get(textRootGlyphContext.mYsIndex);
            textRootGlyphContext.mYIndex = textRootGlyphContext.mYIndices.get(textRootGlyphContext.mYsIndex).intValue();
        }
        if (i5 != textRootGlyphContext.mDXsIndex) {
            arrayList3.remove(i5);
            textRootGlyphContext.mDXs = arrayList3.get(textRootGlyphContext.mDXsIndex);
            textRootGlyphContext.mDXIndex = textRootGlyphContext.mDXIndices.get(textRootGlyphContext.mDXsIndex).intValue();
        }
        if (i6 != textRootGlyphContext.mDYsIndex) {
            arrayList2.remove(i6);
            textRootGlyphContext.mDYs = arrayList2.get(textRootGlyphContext.mDYsIndex);
            textRootGlyphContext.mDYIndex = textRootGlyphContext.mDYIndices.get(textRootGlyphContext.mDYsIndex).intValue();
        }
        if (i7 != textRootGlyphContext.mRsIndex) {
            arrayList.remove(i7);
            textRootGlyphContext.mRs = arrayList.get(textRootGlyphContext.mRsIndex);
            textRootGlyphContext.mRIndex = textRootGlyphContext.mRIndices.get(textRootGlyphContext.mRsIndex).intValue();
        }
    }

    public void pushGlyphContext() {
        GlyphContext textRootGlyphContext = getTextRootGlyphContext();
        textRootGlyphContext.pushNodeAndFont(this, this.mFont);
        textRootGlyphContext.pushIndices();
    }

    @Override // com.horcrux.svg.RenderableView
    public void resetProperties() {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof RenderableView) {
                ((RenderableView) childAt).resetProperties();
            }
        }
    }

    @Override // com.horcrux.svg.VirtualView
    public void saveDefinition() {
        if (this.mName != null) {
            getSvgView().defineTemplate(this, this.mName);
        }
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof VirtualView) {
                ((VirtualView) childAt).saveDefinition();
            }
        }
    }

    public final void setupGlyphContext(Canvas canvas) {
        RectF rectF = new RectF(canvas.getClipBounds());
        Matrix matrix = this.mMatrix;
        if (matrix != null) {
            matrix.mapRect(rectF);
        }
        this.mGlyphContext = new GlyphContext(this.mScale, rectF.width(), rectF.height());
    }
}
