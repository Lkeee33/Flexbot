package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.PerformanceTracker;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.DrawingContent;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.MaskKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.KeyPathElement;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.MeanCalculator;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.ScaleXY;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public abstract class BaseLayer implements DrawingContent, BaseKeyframeAnimation.AnimationListener, KeyPathElement {
    private static final int CLIP_SAVE_FLAG = 2;
    private static final int CLIP_TO_LAYER_SAVE_FLAG = 16;
    private static final int MATRIX_SAVE_FLAG = 1;
    private static final int SAVE_FLAGS = 19;
    public final ArrayList animations;
    public final Matrix boundsMatrix;
    public final LPaint clearPaint;
    public final String drawTraceName;
    public final LPaint dstInPaint;
    public final LPaint dstOutPaint;
    public final Layer layerModel;
    public final LottieDrawable lottieDrawable;

    @Nullable
    public final MaskKeyframeAnimation mask;
    public final RectF maskBoundsRect;
    public final RectF matteBoundsRect;

    @Nullable
    public BaseLayer matteLayer;
    public final LPaint mattePaint;

    @Nullable
    public BaseLayer parentLayer;
    public List<BaseLayer> parentLayers;
    public final RectF rect;
    public final RectF tempMaskBoundsRect;
    public final TransformKeyframeAnimation transform;
    public boolean visible;
    public final Path path = new Path();
    public final Matrix matrix = new Matrix();
    public final LPaint contentPaint = new LPaint(1);

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.BaseLayer$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode;
        static final /* synthetic */ int[] $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public BaseLayer(LottieDrawable lottieDrawable, Layer layer) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.dstInPaint = new LPaint(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.dstOutPaint = new LPaint(mode2);
        LPaint lPaint = new LPaint(1);
        this.mattePaint = lPaint;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        LPaint lPaint2 = new LPaint();
        lPaint2.setXfermode(new PorterDuffXfermode(mode3));
        this.clearPaint = lPaint2;
        this.rect = new RectF();
        this.maskBoundsRect = new RectF();
        this.matteBoundsRect = new RectF();
        this.tempMaskBoundsRect = new RectF();
        this.boundsMatrix = new Matrix();
        this.animations = new ArrayList();
        this.visible = true;
        this.lottieDrawable = lottieDrawable;
        this.layerModel = layer;
        String str = layer.layerName;
        List<Mask> list = layer.masks;
        this.drawTraceName = str.concat("#draw");
        if (layer.matteType == Layer.MatteType.INVERT) {
            lPaint.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            lPaint.setXfermode(new PorterDuffXfermode(mode));
        }
        AnimatableTransform animatableTransform = layer.transform;
        animatableTransform.getClass();
        TransformKeyframeAnimation transformKeyframeAnimation = new TransformKeyframeAnimation(animatableTransform);
        this.transform = transformKeyframeAnimation;
        transformKeyframeAnimation.addListener(this);
        if (list != null && !list.isEmpty()) {
            MaskKeyframeAnimation maskKeyframeAnimation = new MaskKeyframeAnimation(list);
            this.mask = maskKeyframeAnimation;
            Iterator it = maskKeyframeAnimation.maskAnimations.iterator();
            while (it.hasNext()) {
                ((BaseKeyframeAnimation) it.next()).addUpdateListener(this);
            }
            for (BaseKeyframeAnimation<?, ?> baseKeyframeAnimation : this.mask.opacityAnimations) {
                addAnimation(baseKeyframeAnimation);
                baseKeyframeAnimation.addUpdateListener(this);
            }
        }
        Layer layer2 = this.layerModel;
        if (layer2.inOutKeyframes.isEmpty()) {
            if (true != this.visible) {
                this.visible = true;
                this.lottieDrawable.invalidateSelf();
                return;
            }
            return;
        }
        final FloatKeyframeAnimation floatKeyframeAnimation = new FloatKeyframeAnimation(layer2.inOutKeyframes);
        floatKeyframeAnimation.isDiscrete = true;
        floatKeyframeAnimation.addUpdateListener(new BaseKeyframeAnimation.AnimationListener() { // from class: com.airbnb.lottie.model.layer.BaseLayer.1
            @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
            public final void onValueChanged() {
                BaseLayer.access$000(BaseLayer.this, floatKeyframeAnimation.getFloatValue() == 1.0f);
            }
        });
        boolean z2 = floatKeyframeAnimation.getValue().floatValue() == 1.0f;
        if (z2 != this.visible) {
            this.visible = z2;
            this.lottieDrawable.invalidateSelf();
        }
        addAnimation(floatKeyframeAnimation);
    }

    public static void access$000(BaseLayer baseLayer, boolean z2) {
        if (z2 != baseLayer.visible) {
            baseLayer.visible = z2;
            baseLayer.lottieDrawable.invalidateSelf();
        }
    }

    @Nullable
    public static BaseLayer forModel(Layer layer, LottieDrawable lottieDrawable, LottieComposition lottieComposition) {
        switch (AnonymousClass2.$SwitchMap$com$airbnb$lottie$model$layer$Layer$LayerType[layer.layerType.ordinal()]) {
            case 1:
                return new ShapeLayer(lottieDrawable, layer);
            case 2:
                return new CompositionLayer(lottieDrawable, layer, (List) lottieComposition.precomps.get(layer.refId), lottieComposition);
            case 3:
                return new SolidLayer(lottieDrawable, layer);
            case 4:
                return new ImageLayer(lottieDrawable, layer);
            case 5:
                return new NullLayer(lottieDrawable, layer);
            case 6:
                return new TextLayer(lottieDrawable, layer);
            default:
                Logger.warning("Unknown layer type " + layer.layerType);
                return null;
        }
    }

    public final void addAnimation(@Nullable BaseKeyframeAnimation<?, ?> baseKeyframeAnimation) {
        if (baseKeyframeAnimation == null) {
            return;
        }
        this.animations.add(baseKeyframeAnimation);
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    @CallSuper
    public void addValueCallback(@Nullable LottieValueCallback lottieValueCallback, Object obj) {
        this.transform.applyValueCallback(lottieValueCallback, obj);
    }

    public final void buildParentLayerListIfNeeded() {
        if (this.parentLayers != null) {
            return;
        }
        if (this.parentLayer == null) {
            this.parentLayers = Collections.EMPTY_LIST;
            return;
        }
        this.parentLayers = new ArrayList();
        for (BaseLayer baseLayer = this.parentLayer; baseLayer != null; baseLayer = baseLayer.parentLayer) {
            this.parentLayers.add(baseLayer);
        }
    }

    public final void clearCanvas(Canvas canvas) {
        L.beginSection("Layer#clearLayer");
        RectF rectF = this.rect;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.clearPaint);
        L.endSection("Layer#clearLayer");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x032e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0334  */
    /* JADX WARN: Code duplicated, block: B:112:0x0322 A[EDGE_INSN: B:112:0x0322->B:101:0x0322 BREAK  A[LOOP:1: B:65:0x01b9->B:100:0x0319], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0311 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0179  */
    /* JADX WARN: Code duplicated, block: B:62:0x0185  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:76:0x0200 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0202  */
    /* JADX WARN: Code duplicated, block: B:78:0x022c  */
    /* JADX WARN: Code duplicated, block: B:79:0x024d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0250  */
    /* JADX WARN: Code duplicated, block: B:82:0x027a  */
    /* JADX WARN: Code duplicated, block: B:83:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:85:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:87:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:88:0x02df  */
    /* JADX WARN: Code duplicated, block: B:89:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:92:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:98:0x030d A[LOOP:2: B:93:0x02f9->B:98:0x030d, LOOP_END] */
    @Override // com.airbnb.lottie.animation.content.DrawingContent
    public final void draw(Canvas canvas, Matrix matrix, int i2) {
        String str;
        String str2;
        float f2;
        String str3;
        LPaint lPaint;
        String str4;
        LPaint lPaint2;
        int i3;
        List<Mask> list;
        ArrayList arrayList;
        List<Mask> list2;
        BaseKeyframeAnimation baseKeyframeAnimation;
        BaseKeyframeAnimation baseKeyframeAnimation2;
        boolean z2;
        int i4;
        int i5;
        char c2;
        LPaint lPaint3;
        String str5 = this.drawTraceName;
        L.beginSection(str5);
        if (this.visible) {
            Layer layer = this.layerModel;
            if (!layer.hidden) {
                buildParentLayerListIfNeeded();
                L.beginSection("Layer#parentMatrix");
                Matrix matrix2 = this.matrix;
                matrix2.reset();
                matrix2.set(matrix);
                for (int size = this.parentLayers.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(this.parentLayers.get(size).transform.getMatrix());
                }
                L.endSection("Layer#parentMatrix");
                TransformKeyframeAnimation transformKeyframeAnimation = this.transform;
                BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation3 = transformKeyframeAnimation.opacity;
                int iIntValue = (int) ((((i2 / 255.0f) * (baseKeyframeAnimation3 == null ? 100 : baseKeyframeAnimation3.getValue().intValue())) / 100.0f) * 255.0f);
                if (this.matteLayer == null && !hasMasksOnThisLayer()) {
                    matrix2.preConcat(transformKeyframeAnimation.getMatrix());
                    L.beginSection("Layer#drawLayer");
                    drawLayer(canvas, matrix2, iIntValue);
                    L.endSection("Layer#drawLayer");
                    recordRenderTime(L.endSection(str5));
                    return;
                }
                String str6 = "Layer#computeBounds";
                L.beginSection("Layer#computeBounds");
                RectF rectF = this.rect;
                getBounds(rectF, matrix2, false);
                if (this.matteLayer != null && layer.matteType != Layer.MatteType.INVERT) {
                    RectF rectF2 = this.matteBoundsRect;
                    rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                    this.matteLayer.getBounds(rectF2, matrix, true);
                    if (!rectF.intersect(rectF2)) {
                        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                }
                matrix2.preConcat(transformKeyframeAnimation.getMatrix());
                RectF rectF3 = this.maskBoundsRect;
                rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                boolean zHasMasksOnThisLayer = hasMasksOnThisLayer();
                MaskKeyframeAnimation maskKeyframeAnimation = this.mask;
                Path path = this.path;
                if (zHasMasksOnThisLayer) {
                    int size2 = maskKeyframeAnimation.masks.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 < size2) {
                            Mask mask = maskKeyframeAnimation.masks.get(i6);
                            path.set((Path) ((BaseKeyframeAnimation) maskKeyframeAnimation.maskAnimations.get(i6)).getValue());
                            path.transform(matrix2);
                            str = str5;
                            int i7 = AnonymousClass2.$SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode[mask.maskMode.ordinal()];
                            if (i7 != 1 && i7 != 2 && ((i7 != 3 && i7 != 4) || !mask.inverted)) {
                                RectF rectF4 = this.tempMaskBoundsRect;
                                path.computeBounds(rectF4, false);
                                if (i6 == 0) {
                                    rectF3.set(rectF4);
                                } else {
                                    rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                                }
                                i6++;
                                str5 = str;
                                size2 = size2;
                                str6 = str6;
                            }
                        } else {
                            str = str5;
                            str2 = str6;
                            if (rectF.intersect(rectF3)) {
                                f2 = 0.0f;
                            } else {
                                f2 = 0.0f;
                                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                        }
                        if (!rectF.intersect(f2, f2, canvas.getWidth(), canvas.getHeight())) {
                            rectF.set(f2, f2, f2, f2);
                        }
                        L.endSection(str2);
                        if (!rectF.isEmpty()) {
                            str3 = "Layer#saveLayer";
                            L.beginSection("Layer#saveLayer");
                            lPaint = this.contentPaint;
                            lPaint.setAlpha(255);
                            Utils.saveLayerCompat(canvas, rectF, lPaint);
                            L.endSection("Layer#saveLayer");
                            clearCanvas(canvas);
                            L.beginSection("Layer#drawLayer");
                            drawLayer(canvas, matrix2, iIntValue);
                            L.endSection("Layer#drawLayer");
                            if (hasMasksOnThisLayer()) {
                                L.beginSection("Layer#saveLayer");
                                lPaint2 = this.dstInPaint;
                                Utils.saveLayerCompat(canvas, rectF, lPaint2, 19);
                                L.endSection("Layer#saveLayer");
                                i3 = 0;
                                while (true) {
                                    list = maskKeyframeAnimation.masks;
                                    arrayList = maskKeyframeAnimation.maskAnimations;
                                    list2 = maskKeyframeAnimation.masks;
                                    if (i3 < list.size()) {
                                        break;
                                    }
                                    Mask mask2 = list2.get(i3);
                                    baseKeyframeAnimation = (BaseKeyframeAnimation) arrayList.get(i3);
                                    String str7 = str3;
                                    baseKeyframeAnimation2 = (BaseKeyframeAnimation) maskKeyframeAnimation.opacityAnimations.get(i3);
                                    int[] iArr = AnonymousClass2.$SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode;
                                    Mask.MaskMode maskMode = mask2.maskMode;
                                    z2 = mask2.inverted;
                                    i4 = iArr[maskMode.ordinal()];
                                    if (i4 != 1) {
                                        lPaint3 = this.dstOutPaint;
                                        if (i4 != 2) {
                                            if (i3 == 0) {
                                                lPaint.setColor(-16777216);
                                                lPaint.setAlpha(255);
                                                canvas.drawRect(rectF, lPaint);
                                            }
                                            if (z2) {
                                                Utils.saveLayerCompat(canvas, rectF, lPaint3);
                                                canvas.drawRect(rectF, lPaint);
                                                lPaint3.setAlpha((int) (((Integer) baseKeyframeAnimation2.getValue()).intValue() * 2.55f));
                                                path.set((Path) baseKeyframeAnimation.getValue());
                                                path.transform(matrix2);
                                                canvas.drawPath(path, lPaint3);
                                                canvas.restore();
                                            } else {
                                                path.set((Path) baseKeyframeAnimation.getValue());
                                                path.transform(matrix2);
                                                canvas.drawPath(path, lPaint3);
                                            }
                                        } else if (i4 != 3) {
                                            if (i4 == 4) {
                                                if (z2) {
                                                    Utils.saveLayerCompat(canvas, rectF, lPaint);
                                                    canvas.drawRect(rectF, lPaint);
                                                    path.set((Path) baseKeyframeAnimation.getValue());
                                                    path.transform(matrix2);
                                                    lPaint.setAlpha((int) (((Integer) baseKeyframeAnimation2.getValue()).intValue() * 2.55f));
                                                    canvas.drawPath(path, lPaint3);
                                                    canvas.restore();
                                                } else {
                                                    path.set((Path) baseKeyframeAnimation.getValue());
                                                    path.transform(matrix2);
                                                    lPaint.setAlpha((int) (((Integer) baseKeyframeAnimation2.getValue()).intValue() * 2.55f));
                                                    canvas.drawPath(path, lPaint);
                                                }
                                            }
                                        } else if (z2) {
                                            Utils.saveLayerCompat(canvas, rectF, lPaint2);
                                            canvas.drawRect(rectF, lPaint);
                                            lPaint3.setAlpha((int) (((Integer) baseKeyframeAnimation2.getValue()).intValue() * 2.55f));
                                            path.set((Path) baseKeyframeAnimation.getValue());
                                            path.transform(matrix2);
                                            canvas.drawPath(path, lPaint3);
                                            canvas.restore();
                                        } else {
                                            Utils.saveLayerCompat(canvas, rectF, lPaint2);
                                            path.set((Path) baseKeyframeAnimation.getValue());
                                            path.transform(matrix2);
                                            lPaint.setAlpha((int) (((Integer) baseKeyframeAnimation2.getValue()).intValue() * 2.55f));
                                            canvas.drawPath(path, lPaint);
                                            canvas.restore();
                                        }
                                    } else {
                                        if (arrayList.isEmpty()) {
                                            i5 = 0;
                                            while (true) {
                                                if (i5 < list2.size()) {
                                                    c2 = 255;
                                                    lPaint.setAlpha(255);
                                                    canvas.drawRect(rectF, lPaint);
                                                    break;
                                                } else if (list2.get(i5).maskMode != Mask.MaskMode.MASK_MODE_NONE) {
                                                    i5++;
                                                }
                                            }
                                        }
                                        i3++;
                                        str3 = str7;
                                    }
                                    c2 = 255;
                                    i3++;
                                    str3 = str7;
                                }
                                str4 = str3;
                                L.beginSection("Layer#restoreLayer");
                                canvas.restore();
                                L.endSection("Layer#restoreLayer");
                            } else {
                                str4 = "Layer#saveLayer";
                            }
                            if (this.matteLayer != null) {
                                L.beginSection("Layer#drawMatte");
                                L.beginSection(str4);
                                Utils.saveLayerCompat(canvas, rectF, this.mattePaint, 19);
                                L.endSection(str4);
                                clearCanvas(canvas);
                                this.matteLayer.draw(canvas, matrix, iIntValue);
                                L.beginSection("Layer#restoreLayer");
                                canvas.restore();
                                L.endSection("Layer#restoreLayer");
                                L.endSection("Layer#drawMatte");
                            }
                            L.beginSection("Layer#restoreLayer");
                            canvas.restore();
                            L.endSection("Layer#restoreLayer");
                        }
                        recordRenderTime(L.endSection(str));
                        return;
                    }
                }
                str = str5;
                str2 = str6;
                f2 = 0.0f;
                if (!rectF.intersect(f2, f2, canvas.getWidth(), canvas.getHeight())) {
                    rectF.set(f2, f2, f2, f2);
                }
                L.endSection(str2);
                if (!rectF.isEmpty()) {
                    str3 = "Layer#saveLayer";
                    L.beginSection("Layer#saveLayer");
                    lPaint = this.contentPaint;
                    lPaint.setAlpha(255);
                    Utils.saveLayerCompat(canvas, rectF, lPaint);
                    L.endSection("Layer#saveLayer");
                    clearCanvas(canvas);
                    L.beginSection("Layer#drawLayer");
                    drawLayer(canvas, matrix2, iIntValue);
                    L.endSection("Layer#drawLayer");
                    if (hasMasksOnThisLayer()) {
                        L.beginSection("Layer#saveLayer");
                        lPaint2 = this.dstInPaint;
                        Utils.saveLayerCompat(canvas, rectF, lPaint2, 19);
                        L.endSection("Layer#saveLayer");
                        i3 = 0;
                        while (true) {
                            list = maskKeyframeAnimation.masks;
                            arrayList = maskKeyframeAnimation.maskAnimations;
                            list2 = maskKeyframeAnimation.masks;
                            if (i3 < list.size()) {
                                break;
                                break;
                            }
                            Mask mask3 = list2.get(i3);
                            baseKeyframeAnimation = (BaseKeyframeAnimation) arrayList.get(i3);
                            String str8 = str3;
                            baseKeyframeAnimation2 = (BaseKeyframeAnimation) maskKeyframeAnimation.opacityAnimations.get(i3);
                            int[] iArr2 = AnonymousClass2.$SwitchMap$com$airbnb$lottie$model$content$Mask$MaskMode;
                            Mask.MaskMode maskMode2 = mask3.maskMode;
                            z2 = mask3.inverted;
                            i4 = iArr2[maskMode2.ordinal()];
                            if (i4 != 1) {
                                lPaint3 = this.dstOutPaint;
                                if (i4 != 2) {
                                    if (i3 == 0) {
                                        lPaint.setColor(-16777216);
                                        lPaint.setAlpha(255);
                                        canvas.drawRect(rectF, lPaint);
                                    }
                                    if (z2) {
                                        Utils.saveLayerCompat(canvas, rectF, lPaint3);
                                        canvas.drawRect(rectF, lPaint);
                                        lPaint3.setAlpha((int) (((Integer) baseKeyframeAnimation2.getValue()).intValue() * 2.55f));
                                        path.set((Path) baseKeyframeAnimation.getValue());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, lPaint3);
                                        canvas.restore();
                                    } else {
                                        path.set((Path) baseKeyframeAnimation.getValue());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, lPaint3);
                                    }
                                } else if (i4 != 3) {
                                    if (i4 == 4) {
                                        if (z2) {
                                            Utils.saveLayerCompat(canvas, rectF, lPaint);
                                            canvas.drawRect(rectF, lPaint);
                                            path.set((Path) baseKeyframeAnimation.getValue());
                                            path.transform(matrix2);
                                            lPaint.setAlpha((int) (((Integer) baseKeyframeAnimation2.getValue()).intValue() * 2.55f));
                                            canvas.drawPath(path, lPaint3);
                                            canvas.restore();
                                        } else {
                                            path.set((Path) baseKeyframeAnimation.getValue());
                                            path.transform(matrix2);
                                            lPaint.setAlpha((int) (((Integer) baseKeyframeAnimation2.getValue()).intValue() * 2.55f));
                                            canvas.drawPath(path, lPaint);
                                        }
                                    }
                                } else if (z2) {
                                    Utils.saveLayerCompat(canvas, rectF, lPaint2);
                                    canvas.drawRect(rectF, lPaint);
                                    lPaint3.setAlpha((int) (((Integer) baseKeyframeAnimation2.getValue()).intValue() * 2.55f));
                                    path.set((Path) baseKeyframeAnimation.getValue());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, lPaint3);
                                    canvas.restore();
                                } else {
                                    Utils.saveLayerCompat(canvas, rectF, lPaint2);
                                    path.set((Path) baseKeyframeAnimation.getValue());
                                    path.transform(matrix2);
                                    lPaint.setAlpha((int) (((Integer) baseKeyframeAnimation2.getValue()).intValue() * 2.55f));
                                    canvas.drawPath(path, lPaint);
                                    canvas.restore();
                                }
                            } else {
                                if (arrayList.isEmpty()) {
                                    i5 = 0;
                                    while (true) {
                                        if (i5 < list2.size()) {
                                            c2 = 255;
                                            lPaint.setAlpha(255);
                                            canvas.drawRect(rectF, lPaint);
                                            break;
                                            break;
                                        }
                                        if (list2.get(i5).maskMode != Mask.MaskMode.MASK_MODE_NONE) {
                                            i5++;
                                        }
                                    }
                                }
                                i3++;
                                str3 = str8;
                            }
                            c2 = 255;
                            i3++;
                            str3 = str8;
                        }
                        str4 = str3;
                        L.beginSection("Layer#restoreLayer");
                        canvas.restore();
                        L.endSection("Layer#restoreLayer");
                    } else {
                        str4 = "Layer#saveLayer";
                    }
                    if (this.matteLayer != null) {
                        L.beginSection("Layer#drawMatte");
                        L.beginSection(str4);
                        Utils.saveLayerCompat(canvas, rectF, this.mattePaint, 19);
                        L.endSection(str4);
                        clearCanvas(canvas);
                        this.matteLayer.draw(canvas, matrix, iIntValue);
                        L.beginSection("Layer#restoreLayer");
                        canvas.restore();
                        L.endSection("Layer#restoreLayer");
                        L.endSection("Layer#drawMatte");
                    }
                    L.beginSection("Layer#restoreLayer");
                    canvas.restore();
                    L.endSection("Layer#restoreLayer");
                }
                recordRenderTime(L.endSection(str));
                return;
            }
        }
        L.endSection(str5);
    }

    public abstract void drawLayer(Canvas canvas, Matrix matrix, int i2);

    @Override // com.airbnb.lottie.animation.content.DrawingContent
    @CallSuper
    public void getBounds(RectF rectF, Matrix matrix, boolean z2) {
        this.rect.set(0.0f, 0.0f, 0.0f, 0.0f);
        buildParentLayerListIfNeeded();
        Matrix matrix2 = this.boundsMatrix;
        matrix2.set(matrix);
        if (z2) {
            List<BaseLayer> list = this.parentLayers;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(this.parentLayers.get(size).transform.getMatrix());
                }
            } else {
                BaseLayer baseLayer = this.parentLayer;
                if (baseLayer != null) {
                    matrix2.preConcat(baseLayer.transform.getMatrix());
                }
            }
        }
        matrix2.preConcat(this.transform.getMatrix());
    }

    public final boolean hasMasksOnThisLayer() {
        MaskKeyframeAnimation maskKeyframeAnimation = this.mask;
        return (maskKeyframeAnimation == null || maskKeyframeAnimation.maskAnimations.isEmpty()) ? false : true;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public final void onValueChanged() {
        this.lottieDrawable.invalidateSelf();
    }

    public final void recordRenderTime(float f2) {
        PerformanceTracker performanceTracker = this.lottieDrawable.composition.performanceTracker;
        String str = this.layerModel.layerName;
        HashMap map = performanceTracker.layerRenderTimes;
        if (performanceTracker.enabled) {
            MeanCalculator meanCalculator = (MeanCalculator) map.get(str);
            if (meanCalculator == null) {
                meanCalculator = new MeanCalculator();
                map.put(str, meanCalculator);
            }
            int i2 = meanCalculator.f571n + 1;
            meanCalculator.f571n = i2;
            if (i2 == Integer.MAX_VALUE) {
                meanCalculator.f571n = i2 / 2;
            }
            if (str.equals("__container")) {
                Iterator<E> it = performanceTracker.frameListeners.iterator();
                while (it.hasNext()) {
                    ((PerformanceTracker.FrameListener) it.next()).onFrameRendered();
                }
            }
        }
    }

    public void resolveChildKeyPath(KeyPath keyPath, int i2, ArrayList arrayList, KeyPath keyPath2) {
    }

    @Override // com.airbnb.lottie.model.KeyPathElement
    public final void resolveKeyPath(KeyPath keyPath, int i2, ArrayList arrayList, KeyPath keyPath2) {
        Layer layer = this.layerModel;
        String str = layer.layerName;
        String str2 = layer.layerName;
        if (keyPath.matches(i2, str)) {
            if (!"__container".equals(str2)) {
                KeyPath keyPath3 = new KeyPath(keyPath2);
                keyPath3.keys.add(str2);
                if (keyPath.fullyResolvesTo(i2, str2)) {
                    KeyPath keyPath4 = new KeyPath(keyPath3);
                    keyPath4.resolvedElement = this;
                    arrayList.add(keyPath4);
                }
                keyPath2 = keyPath3;
            }
            if (keyPath.propagateToChildren(i2, str2)) {
                resolveChildKeyPath(keyPath, keyPath.incrementDepthBy(i2, str2) + i2, arrayList, keyPath2);
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public final void setContents(List<Content> list, List<Content> list2) {
    }

    public void setProgress(@FloatRange(from = 0.0d, to = 1.0d) float f2) {
        TransformKeyframeAnimation transformKeyframeAnimation = this.transform;
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = transformKeyframeAnimation.opacity;
        if (baseKeyframeAnimation != null) {
            baseKeyframeAnimation.setProgress(f2);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = transformKeyframeAnimation.startOpacity;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.setProgress(f2);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation3 = transformKeyframeAnimation.endOpacity;
        if (baseKeyframeAnimation3 != null) {
            baseKeyframeAnimation3.setProgress(f2);
        }
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = transformKeyframeAnimation.anchorPoint;
        if (baseKeyframeAnimation4 != null) {
            baseKeyframeAnimation4.setProgress(f2);
        }
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation5 = transformKeyframeAnimation.position;
        if (baseKeyframeAnimation5 != null) {
            baseKeyframeAnimation5.setProgress(f2);
        }
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation6 = transformKeyframeAnimation.scale;
        if (baseKeyframeAnimation6 != null) {
            baseKeyframeAnimation6.setProgress(f2);
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation7 = transformKeyframeAnimation.rotation;
        if (baseKeyframeAnimation7 != null) {
            baseKeyframeAnimation7.setProgress(f2);
        }
        FloatKeyframeAnimation floatKeyframeAnimation = transformKeyframeAnimation.skew;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.setProgress(f2);
        }
        FloatKeyframeAnimation floatKeyframeAnimation2 = transformKeyframeAnimation.skewAngle;
        if (floatKeyframeAnimation2 != null) {
            floatKeyframeAnimation2.setProgress(f2);
        }
        int i2 = 0;
        MaskKeyframeAnimation maskKeyframeAnimation = this.mask;
        if (maskKeyframeAnimation != null) {
            ArrayList arrayList = maskKeyframeAnimation.maskAnimations;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((BaseKeyframeAnimation) arrayList.get(i3)).setProgress(f2);
            }
        }
        float f3 = this.layerModel.timeStretch;
        if (f3 != 0.0f) {
            f2 /= f3;
        }
        BaseLayer baseLayer = this.matteLayer;
        if (baseLayer != null) {
            baseLayer.setProgress(baseLayer.layerModel.timeStretch * f2);
        }
        while (true) {
            ArrayList arrayList2 = this.animations;
            if (i2 >= arrayList2.size()) {
                return;
            }
            ((BaseKeyframeAnimation) arrayList2.get(i2)).setProgress(f2);
            i2++;
        }
    }
}
