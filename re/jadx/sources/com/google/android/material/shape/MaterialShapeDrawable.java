package com.google.android.material.shape;

import a.Z$$ExternalSyntheticOutline0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.collection.ScatterMapKt;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.util.ObjectsCompat;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.google.android.material.R$attr;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButton$$ExternalSyntheticLambda0;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.math.MathUtils;
import com.google.android.material.shadow.ShadowRenderer;
import java.util.BitSet;

/* JADX INFO: loaded from: classes12.dex */
public class MaterialShapeDrawable extends Drawable implements TintAwareDrawable, Shapeable {
    private static final SpringAnimatedCornerSizeProperty[] CORNER_SIZES_IN_PX;
    static final ShapeAppearanceModel DEFAULT_INTERPOLATION_START_SHAPE_APPEARANCE_MODEL;
    public static final int SHADOW_COMPAT_MODE_ALWAYS = 2;
    public static final int SHADOW_COMPAT_MODE_DEFAULT = 0;
    public static final int SHADOW_COMPAT_MODE_NEVER = 1;
    private static final float SHADOW_OFFSET_MULTIPLIER = 0.25f;
    private static final float SHADOW_RADIUS_MULTIPLIER = 0.75f;
    private static final String TAG = "MaterialShapeDrawable";
    private static final Paint clearPaint;
    public boolean boundsIsEmpty;
    public final BitSet containsIncompatibleShadowOp;
    public final ShapePath.ShadowCompatOperation[] cornerShadowOperation;

    @NonNull
    public final SpringAnimation[] cornerSpringAnimations;

    @Nullable
    public SpringForce cornerSpringForce;
    public MaterialShapeDrawableState drawableState;
    public final ShapePath.ShadowCompatOperation[] edgeShadowOperation;
    public final Paint fillPaint;
    public final RectF insetRectF;
    public final Matrix matrix;

    @Nullable
    public OnCornerSizeChangeListener onCornerSizeChangeListener;
    public final Path path;

    @NonNull
    public final RectF pathBounds;
    public boolean pathDirty;
    public final Path pathInsetByStroke;
    public final ShapeAppearancePathProvider pathProvider;

    @NonNull
    public final AnonymousClass2 pathShadowListener;
    public final RectF rectF;
    public int resolvedTintColor;
    public final Region scratchRegion;
    public boolean shadowBitmapDrawingEnable;
    public final ShadowRenderer shadowRenderer;

    @Nullable
    public float[] springAnimatedCornerSizes;

    @Nullable
    public float[] springAnimatedStrokeCornerSizes;
    public final AnonymousClass1 strokeInsetCornerSizeUnaryOperator;
    public final Paint strokePaint;
    public boolean strokePathDirty;

    @NonNull
    public ShapeAppearanceModel strokeShapeAppearanceModel;

    @Nullable
    public PorterDuffColorFilter strokeTintFilter;

    @Nullable
    public PorterDuffColorFilter tintFilter;
    public final Region transparentRegion;

    /* JADX INFO: renamed from: com.google.android.material.shape.MaterialShapeDrawable$1, reason: invalid class name */
    public class AnonymousClass1 {
        public AnonymousClass1() {
        }

        @NonNull
        public final CornerSize apply(@NonNull CornerSize cornerSize) {
            return cornerSize instanceof RelativeCornerSize ? cornerSize : new AdjustedCornerSize(-MaterialShapeDrawable.this.getStrokeInsetLength(), cornerSize);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.shape.MaterialShapeDrawable$2, reason: invalid class name */
    public class AnonymousClass2 {
        public AnonymousClass2() {
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static class MaterialShapeDrawableState extends Drawable.ConstantState {
        public int alpha;
        public float elevation;

        @Nullable
        public ElevationOverlayProvider elevationOverlayProvider;

        @Nullable
        public ColorStateList fillColor;
        public float interpolation;

        @Nullable
        public Rect padding;
        public Paint.Style paintStyle;
        public float parentAbsoluteElevation;
        public final float scale;
        public int shadowCompatMode;
        public int shadowCompatOffset;
        public int shadowCompatRadius;

        @NonNull
        public ShapeAppearanceModel shapeAppearanceModel;

        @Nullable
        public StateListShapeAppearanceModel stateListShapeAppearanceModel;

        @Nullable
        public ColorStateList strokeColor;
        public float strokeWidth;

        @Nullable
        public ColorStateList tintList;

        @Nullable
        public PorterDuff.Mode tintMode;

        public MaterialShapeDrawableState(@NonNull MaterialShapeDrawableState materialShapeDrawableState) {
            this.fillColor = null;
            this.strokeColor = null;
            this.tintList = null;
            this.tintMode = PorterDuff.Mode.SRC_IN;
            this.padding = null;
            this.scale = 1.0f;
            this.interpolation = 1.0f;
            this.alpha = 255;
            this.parentAbsoluteElevation = 0.0f;
            this.elevation = 0.0f;
            this.shadowCompatMode = 0;
            this.shadowCompatRadius = 0;
            this.shadowCompatOffset = 0;
            this.paintStyle = Paint.Style.FILL_AND_STROKE;
            this.shapeAppearanceModel = materialShapeDrawableState.shapeAppearanceModel;
            this.stateListShapeAppearanceModel = materialShapeDrawableState.stateListShapeAppearanceModel;
            this.elevationOverlayProvider = materialShapeDrawableState.elevationOverlayProvider;
            this.strokeWidth = materialShapeDrawableState.strokeWidth;
            this.fillColor = materialShapeDrawableState.fillColor;
            this.strokeColor = materialShapeDrawableState.strokeColor;
            this.tintMode = materialShapeDrawableState.tintMode;
            this.tintList = materialShapeDrawableState.tintList;
            this.alpha = materialShapeDrawableState.alpha;
            this.scale = materialShapeDrawableState.scale;
            this.shadowCompatOffset = materialShapeDrawableState.shadowCompatOffset;
            this.shadowCompatMode = materialShapeDrawableState.shadowCompatMode;
            this.interpolation = materialShapeDrawableState.interpolation;
            this.parentAbsoluteElevation = materialShapeDrawableState.parentAbsoluteElevation;
            this.elevation = materialShapeDrawableState.elevation;
            this.shadowCompatRadius = materialShapeDrawableState.shadowCompatRadius;
            this.paintStyle = materialShapeDrawableState.paintStyle;
            if (materialShapeDrawableState.padding != null) {
                this.padding = new Rect(materialShapeDrawableState.padding);
            }
        }

        public MaterialShapeDrawableState(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
            this.fillColor = null;
            this.strokeColor = null;
            this.tintList = null;
            this.tintMode = PorterDuff.Mode.SRC_IN;
            this.padding = null;
            this.scale = 1.0f;
            this.interpolation = 1.0f;
            this.alpha = 255;
            this.parentAbsoluteElevation = 0.0f;
            this.elevation = 0.0f;
            this.shadowCompatMode = 0;
            this.shadowCompatRadius = 0;
            this.shadowCompatOffset = 0;
            this.paintStyle = Paint.Style.FILL_AND_STROKE;
            this.shapeAppearanceModel = shapeAppearanceModel;
            this.elevationOverlayProvider = null;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public final int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(this);
            materialShapeDrawable.pathDirty = true;
            materialShapeDrawable.strokePathDirty = true;
            return materialShapeDrawable;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public interface OnCornerSizeChangeListener {
    }

    public static class SpringAnimatedCornerSizeProperty extends FloatPropertyCompat<MaterialShapeDrawable> {
        public final int index;

        public SpringAnimatedCornerSizeProperty(int i2) {
            super(j$a$$ExternalSyntheticOutline1.m(i2, "cornerSizeAtIndex"));
            this.index = i2;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final float getValue(@NonNull MaterialShapeDrawable materialShapeDrawable) {
            MaterialShapeDrawable materialShapeDrawable2 = materialShapeDrawable;
            if (materialShapeDrawable2.springAnimatedCornerSizes != null) {
                return materialShapeDrawable2.springAnimatedCornerSizes[this.index];
            }
            return 0.0f;
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public final void setValue(@NonNull MaterialShapeDrawable materialShapeDrawable, float f2) {
            MaterialShapeDrawable materialShapeDrawable2 = materialShapeDrawable;
            if (materialShapeDrawable2.springAnimatedCornerSizes != null) {
                float[] fArr = materialShapeDrawable2.springAnimatedCornerSizes;
                int i2 = this.index;
                if (fArr[i2] != f2) {
                    materialShapeDrawable2.springAnimatedCornerSizes[i2] = f2;
                    if (materialShapeDrawable2.onCornerSizeChangeListener != null) {
                        OnCornerSizeChangeListener onCornerSizeChangeListener = materialShapeDrawable2.onCornerSizeChangeListener;
                        float cornerSizeDiffX = materialShapeDrawable2.getCornerSizeDiffX();
                        MaterialButton materialButton = ((MaterialButton$$ExternalSyntheticLambda0) onCornerSizeChangeListener).f$0;
                        int i3 = (int) (cornerSizeDiffX * 0.11f);
                        if (materialButton.opticalCenterShift != i3) {
                            materialButton.opticalCenterShift = i3;
                            materialButton.updatePaddingsAndSizeForWidthAnimation();
                            materialButton.invalidate();
                        }
                    }
                    materialShapeDrawable2.invalidateSelf();
                }
            }
        }
    }

    static {
        ShapeAppearanceModel.Builder builder = ShapeAppearanceModel.builder();
        builder.getClass();
        int i2 = 0;
        CornerTreatment cornerTreatmentCreateCornerTreatment = MaterialShapeUtils.createCornerTreatment(0);
        builder.setTopLeftCorner(cornerTreatmentCreateCornerTreatment);
        builder.setTopRightCorner(cornerTreatmentCreateCornerTreatment);
        builder.setBottomRightCorner(cornerTreatmentCreateCornerTreatment);
        builder.setBottomLeftCorner(cornerTreatmentCreateCornerTreatment);
        builder.setAllCornerSizes(0.0f);
        DEFAULT_INTERPOLATION_START_SHAPE_APPEARANCE_MODEL = builder.build();
        Paint paint = new Paint(1);
        clearPaint = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        CORNER_SIZES_IN_PX = new SpringAnimatedCornerSizeProperty[4];
        while (true) {
            SpringAnimatedCornerSizeProperty[] springAnimatedCornerSizePropertyArr = CORNER_SIZES_IN_PX;
            if (i2 >= springAnimatedCornerSizePropertyArr.length) {
                return;
            }
            springAnimatedCornerSizePropertyArr[i2] = new SpringAnimatedCornerSizeProperty(i2);
            i2++;
        }
    }

    public MaterialShapeDrawable() {
        this(new ShapeAppearanceModel());
    }

    public MaterialShapeDrawable(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i2, @StyleRes int i3) {
        this(ShapeAppearanceModel.builder(context, attributeSet, i2, i3).build());
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public MaterialShapeDrawable(@NonNull MaterialShapeDrawableState materialShapeDrawableState) {
        this.strokeInsetCornerSizeUnaryOperator = new AnonymousClass1();
        this.cornerShadowOperation = new ShapePath.ShadowCompatOperation[4];
        this.edgeShadowOperation = new ShapePath.ShadowCompatOperation[4];
        this.containsIncompatibleShadowOp = new BitSet(8);
        this.matrix = new Matrix();
        this.path = new Path();
        this.pathInsetByStroke = new Path();
        this.rectF = new RectF();
        this.insetRectF = new RectF();
        this.transparentRegion = new Region();
        this.scratchRegion = new Region();
        Paint paint = new Paint(1);
        this.fillPaint = paint;
        Paint paint2 = new Paint(1);
        this.strokePaint = paint2;
        this.shadowRenderer = new ShadowRenderer();
        this.pathProvider = Looper.getMainLooper().getThread() == Thread.currentThread() ? ShapeAppearancePathProvider.getInstance() : new ShapeAppearancePathProvider();
        this.pathBounds = new RectF();
        this.shadowBitmapDrawingEnable = true;
        this.boundsIsEmpty = true;
        this.cornerSpringAnimations = new SpringAnimation[4];
        this.drawableState = materialShapeDrawableState;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        updateTintFilter();
        updateColorsForState(getState());
        this.pathShadowListener = new AnonymousClass2();
    }

    public MaterialShapeDrawable(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        this(new MaterialShapeDrawableState(shapeAppearanceModel));
    }

    public static float calculateRoundRectCornerSize(@NonNull RectF rectF, @NonNull ShapeAppearanceModel shapeAppearanceModel, @Nullable float[] fArr) {
        if (fArr == null) {
            if (shapeAppearanceModel.isRoundRect(rectF)) {
                return shapeAppearanceModel.topLeftCornerSize.getCornerSize(rectF);
            }
            return -1.0f;
        }
        if (MathUtils.areAllElementsEqual(fArr) && shapeAppearanceModel.hasRoundedCorners()) {
            return fArr[0];
        }
        return -1.0f;
    }

    @NonNull
    public static MaterialShapeDrawable createWithElevationOverlay(Context context) {
        return createWithElevationOverlay(context, 0.0f);
    }

    @NonNull
    public static MaterialShapeDrawable createWithElevationOverlay(@NonNull Context context, float f2) {
        return createWithElevationOverlay(context, f2, null);
    }

    @NonNull
    public static MaterialShapeDrawable createWithElevationOverlay(@NonNull Context context, float f2, @Nullable ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(MaterialColors.getColor(context, R$attr.colorSurface, "MaterialShapeDrawable"));
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        materialShapeDrawable.initializeElevationOverlay(context);
        materialShapeDrawable.setFillColor(colorStateList);
        materialShapeDrawable.setElevation(f2);
        return materialShapeDrawable;
    }

    private static int modulateAlpha(int i2, int i3) {
        return ((i3 + (i3 >>> 7)) * i2) >>> 8;
    }

    public final void calculatePath(@NonNull Path path, @NonNull RectF rectF) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        this.pathProvider.calculatePath(materialShapeDrawableState.shapeAppearanceModel, this.springAnimatedCornerSizes, materialShapeDrawableState.interpolation, rectF, this.pathShadowListener, path);
        if (this.drawableState.scale != 1.0f) {
            Matrix matrix = this.matrix;
            matrix.reset();
            float f2 = this.drawableState.scale;
            matrix.setScale(f2, f2, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.pathBounds, true);
    }

    @ColorInt
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final int compositeElevationOverlayIfNeeded(@ColorInt int i2) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        float f2 = materialShapeDrawableState.elevation + 0.0f + materialShapeDrawableState.parentAbsoluteElevation;
        ElevationOverlayProvider elevationOverlayProvider = materialShapeDrawableState.elevationOverlayProvider;
        return elevationOverlayProvider != null ? elevationOverlayProvider.compositeOverlayIfNeeded(f2, i2) : i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Paint paint;
        PorterDuffColorFilter porterDuffColorFilter = this.tintFilter;
        Paint paint2 = this.fillPaint;
        paint2.setColorFilter(porterDuffColorFilter);
        int alpha = paint2.getAlpha();
        paint2.setAlpha(modulateAlpha(alpha, this.drawableState.alpha));
        PorterDuffColorFilter porterDuffColorFilter2 = this.strokeTintFilter;
        Paint paint3 = this.strokePaint;
        paint3.setColorFilter(porterDuffColorFilter2);
        paint3.setStrokeWidth(this.drawableState.strokeWidth);
        int alpha2 = paint3.getAlpha();
        paint3.setAlpha(modulateAlpha(alpha2, this.drawableState.alpha));
        Paint.Style style = this.drawableState.paintStyle;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            boolean z2 = this.pathDirty;
            paint = paint2;
            Path path = this.path;
            if (z2) {
                calculatePath(path, getBoundsAsRectF$1());
                this.pathDirty = false;
            }
            MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
            int i2 = materialShapeDrawableState.shadowCompatMode;
            if (i2 != 1 && materialShapeDrawableState.shadowCompatRadius > 0) {
                if (i2 == 2) {
                    canvas.save();
                    canvas.translate((int) (Math.sin(Math.toRadians(0)) * ((double) this.drawableState.shadowCompatOffset)), getShadowOffsetY());
                    if (this.shadowBitmapDrawingEnable) {
                        RectF rectF = this.pathBounds;
                        int iWidth = (int) (rectF.width() - getBounds().width());
                        int iHeight = (int) (rectF.height() - getBounds().height());
                        if (iWidth < 0 || iHeight < 0) {
                            throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Z$$ExternalSyntheticOutline0.m$1(this.drawableState.shadowCompatRadius, 2, (int) rectF.width(), iWidth), Z$$ExternalSyntheticOutline0.m$1(this.drawableState.shadowCompatRadius, 2, (int) rectF.height(), iHeight), Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                        float f2 = (getBounds().left - this.drawableState.shadowCompatRadius) - iWidth;
                        float f3 = (getBounds().top - this.drawableState.shadowCompatRadius) - iHeight;
                        canvas2.translate(-f2, -f3);
                        drawCompatShadow(canvas2);
                        canvas.drawBitmap(bitmapCreateBitmap, f2, f3, (Paint) null);
                        bitmapCreateBitmap.recycle();
                        canvas.restore();
                    } else {
                        drawCompatShadow(canvas);
                        canvas.restore();
                    }
                } else if (!isRoundRect()) {
                    path.isConvex();
                }
            }
            drawShape(canvas, paint, path, this.drawableState.shapeAppearanceModel, this.springAnimatedCornerSizes, getBoundsAsRectF$1());
        } else {
            paint = paint2;
        }
        if (hasStroke()) {
            if (this.strokePathDirty) {
                ShapeAppearanceModel shapeAppearanceModel = this.drawableState.shapeAppearanceModel;
                ShapeAppearanceModel.Builder builder = shapeAppearanceModel.toBuilder();
                CornerSize cornerSize = shapeAppearanceModel.topLeftCornerSize;
                AnonymousClass1 anonymousClass1 = this.strokeInsetCornerSizeUnaryOperator;
                builder.topLeftCornerSize = anonymousClass1.apply(cornerSize);
                builder.topRightCornerSize = anonymousClass1.apply(shapeAppearanceModel.topRightCornerSize);
                builder.bottomLeftCornerSize = anonymousClass1.apply(shapeAppearanceModel.bottomLeftCornerSize);
                builder.bottomRightCornerSize = anonymousClass1.apply(shapeAppearanceModel.bottomRightCornerSize);
                this.strokeShapeAppearanceModel = builder.build();
                float[] fArr = this.springAnimatedCornerSizes;
                if (fArr != null) {
                    if (this.springAnimatedStrokeCornerSizes == null) {
                        this.springAnimatedStrokeCornerSizes = new float[fArr.length];
                    }
                    float strokeInsetLength = getStrokeInsetLength();
                    int i3 = 0;
                    while (true) {
                        float[] fArr2 = this.springAnimatedCornerSizes;
                        if (i3 >= fArr2.length) {
                            break;
                        }
                        this.springAnimatedStrokeCornerSizes[i3] = Math.max(0.0f, fArr2[i3] - strokeInsetLength);
                        i3++;
                    }
                } else {
                    this.springAnimatedStrokeCornerSizes = null;
                }
                ShapeAppearanceModel shapeAppearanceModel2 = this.strokeShapeAppearanceModel;
                float[] fArr3 = this.springAnimatedStrokeCornerSizes;
                float f4 = this.drawableState.interpolation;
                RectF boundsAsRectF$1 = getBoundsAsRectF$1();
                RectF rectF2 = this.insetRectF;
                rectF2.set(boundsAsRectF$1);
                float strokeInsetLength2 = getStrokeInsetLength();
                rectF2.inset(strokeInsetLength2, strokeInsetLength2);
                this.pathProvider.calculatePath(shapeAppearanceModel2, fArr3, f4, rectF2, null, this.pathInsetByStroke);
                this.strokePathDirty = false;
            }
            drawStrokeShape(canvas);
        }
        paint.setAlpha(alpha);
        paint3.setAlpha(alpha2);
    }

    public final void drawCompatShadow(@NonNull Canvas canvas) {
        if (this.containsIncompatibleShadowOp.cardinality() > 0) {
            Log.w(TAG, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i2 = this.drawableState.shadowCompatOffset;
        Path path = this.path;
        ShadowRenderer shadowRenderer = this.shadowRenderer;
        if (i2 != 0) {
            canvas.drawPath(path, shadowRenderer.shadowPaint);
        }
        for (int i3 = 0; i3 < 4; i3++) {
            ShapePath.ShadowCompatOperation shadowCompatOperation = this.cornerShadowOperation[i3];
            int i4 = this.drawableState.shadowCompatRadius;
            Matrix matrix = ShapePath.ShadowCompatOperation.IDENTITY_MATRIX;
            shadowCompatOperation.draw(matrix, shadowRenderer, i4, canvas);
            this.edgeShadowOperation[i3].draw(matrix, shadowRenderer, this.drawableState.shadowCompatRadius, canvas);
        }
        if (this.shadowBitmapDrawingEnable) {
            int iSin = (int) (Math.sin(Math.toRadians(0)) * ((double) this.drawableState.shadowCompatOffset));
            int shadowOffsetY = getShadowOffsetY();
            canvas.translate(-iSin, -shadowOffsetY);
            canvas.drawPath(path, clearPaint);
            canvas.translate(iSin, shadowOffsetY);
        }
    }

    public final void drawShape(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull ShapeAppearanceModel shapeAppearanceModel, @Nullable float[] fArr, @NonNull RectF rectF) {
        float fCalculateRoundRectCornerSize = calculateRoundRectCornerSize(rectF, shapeAppearanceModel, fArr);
        if (fCalculateRoundRectCornerSize < 0.0f) {
            canvas.drawPath(path, paint);
        } else {
            float f2 = fCalculateRoundRectCornerSize * this.drawableState.interpolation;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void drawStrokeShape(@NonNull Canvas canvas) {
        ShapeAppearanceModel shapeAppearanceModel = this.strokeShapeAppearanceModel;
        float[] fArr = this.springAnimatedStrokeCornerSizes;
        RectF boundsAsRectF$1 = getBoundsAsRectF$1();
        RectF rectF = this.insetRectF;
        rectF.set(boundsAsRectF$1);
        float strokeInsetLength = getStrokeInsetLength();
        rectF.inset(strokeInsetLength, strokeInsetLength);
        drawShape(canvas, this.strokePaint, this.pathInsetByStroke, shapeAppearanceModel, fArr, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.drawableState.alpha;
    }

    @NonNull
    public final RectF getBoundsAsRectF$1() {
        Rect bounds = getBounds();
        RectF rectF = this.rectF;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public final Drawable.ConstantState getConstantState() {
        return this.drawableState;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final float getCornerSizeDiffX() {
        float[] fArr = this.springAnimatedCornerSizes;
        if (fArr != null) {
            return (((fArr[3] + fArr[2]) - fArr[1]) - fArr[0]) / 2.0f;
        }
        RectF boundsAsRectF$1 = getBoundsAsRectF$1();
        ShapeAppearanceModel shapeAppearanceModel = this.drawableState.shapeAppearanceModel;
        ShapeAppearancePathProvider shapeAppearancePathProvider = this.pathProvider;
        shapeAppearancePathProvider.getClass();
        float cornerSize = shapeAppearanceModel.topLeftCornerSize.getCornerSize(boundsAsRectF$1);
        ShapeAppearanceModel shapeAppearanceModel2 = this.drawableState.shapeAppearanceModel;
        shapeAppearancePathProvider.getClass();
        float cornerSize2 = shapeAppearanceModel2.bottomLeftCornerSize.getCornerSize(boundsAsRectF$1) + cornerSize;
        ShapeAppearanceModel shapeAppearanceModel3 = this.drawableState.shapeAppearanceModel;
        shapeAppearancePathProvider.getClass();
        float cornerSize3 = cornerSize2 - shapeAppearanceModel3.bottomRightCornerSize.getCornerSize(boundsAsRectF$1);
        ShapeAppearanceModel shapeAppearanceModel4 = this.drawableState.shapeAppearanceModel;
        shapeAppearancePathProvider.getClass();
        return (cornerSize3 - shapeAppearanceModel4.topRightCornerSize.getCornerSize(boundsAsRectF$1)) / 2.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline outline) {
        if (this.drawableState.shadowCompatMode == 2) {
            return;
        }
        RectF boundsAsRectF$1 = getBoundsAsRectF$1();
        if (boundsAsRectF$1.isEmpty()) {
            return;
        }
        float fCalculateRoundRectCornerSize = calculateRoundRectCornerSize(boundsAsRectF$1, this.drawableState.shapeAppearanceModel, this.springAnimatedCornerSizes);
        if (fCalculateRoundRectCornerSize >= 0.0f) {
            outline.setRoundRect(getBounds(), fCalculateRoundRectCornerSize * this.drawableState.interpolation);
            return;
        }
        boolean z2 = this.pathDirty;
        Path path = this.path;
        if (z2) {
            calculatePath(path, boundsAsRectF$1);
            this.pathDirty = false;
        }
        DrawableUtils.setOutlineToPath(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.drawableState.padding;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    public final int getShadowOffsetY() {
        return (int) (Math.cos(Math.toRadians(0)) * ((double) this.drawableState.shadowCompatOffset));
    }

    public final float getStrokeInsetLength() {
        if (hasStroke()) {
            return this.strokePaint.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    public final float getTopLeftCornerResolvedSize() {
        float[] fArr = this.springAnimatedCornerSizes;
        return fArr != null ? fArr[3] : this.drawableState.shapeAppearanceModel.topLeftCornerSize.getCornerSize(getBoundsAsRectF$1());
    }

    public final float getTopRightCornerResolvedSize() {
        float[] fArr = this.springAnimatedCornerSizes;
        return fArr != null ? fArr[0] : this.drawableState.shapeAppearanceModel.topRightCornerSize.getCornerSize(getBoundsAsRectF$1());
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.transparentRegion;
        region.set(bounds);
        RectF boundsAsRectF$1 = getBoundsAsRectF$1();
        Path path = this.path;
        calculatePath(path, boundsAsRectF$1);
        Region region2 = this.scratchRegion;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final boolean hasStroke() {
        Paint.Style style = this.drawableState.paintStyle;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.strokePaint.getStrokeWidth() > 0.0f;
    }

    public final void initializeElevationOverlay(Context context) {
        this.drawableState.elevationOverlayProvider = new ElevationOverlayProvider(context);
        updateZ();
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.pathDirty = true;
        this.strokePathDirty = true;
        super.invalidateSelf();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final boolean isRoundRect() {
        if (this.drawableState.shapeAppearanceModel.isRoundRect(getBoundsAsRectF$1())) {
            return true;
        }
        float[] fArr = this.springAnimatedCornerSizes;
        return fArr != null && MathUtils.areAllElementsEqual(fArr) && this.drawableState.shapeAppearanceModel.hasRoundedCorners();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.drawableState.tintList;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.drawableState.getClass();
        ColorStateList colorStateList2 = this.drawableState.strokeColor;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.drawableState.fillColor;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        StateListShapeAppearanceModel stateListShapeAppearanceModel = this.drawableState.stateListShapeAppearanceModel;
        return stateListShapeAppearanceModel != null && stateListShapeAppearanceModel.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.drawableState = new MaterialShapeDrawableState(this.drawableState);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.pathDirty = true;
        this.strokePathDirty = true;
        super.onBoundsChange(rect);
        if (this.drawableState.stateListShapeAppearanceModel != null && !rect.isEmpty()) {
            updateShape(getState(), this.boundsIsEmpty);
        }
        this.boundsIsEmpty = rect.isEmpty();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] iArr) {
        if (this.drawableState.stateListShapeAppearanceModel != null) {
            updateShape(iArr, false);
        }
        boolean z2 = updateColorsForState(iArr) || updateTintFilter();
        if (z2) {
            invalidateSelf();
        }
        return z2;
    }

    public void onTextSizeChange() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, to = ScatterMapKt.Sentinel) int i2) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.alpha != i2) {
            materialShapeDrawableState.alpha = i2;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        this.drawableState.getClass();
        super.invalidateSelf();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void setCornerSpringForce(@NonNull SpringForce springForce) {
        if (this.cornerSpringForce == springForce) {
            return;
        }
        this.cornerSpringForce = springForce;
        int i2 = 0;
        while (true) {
            SpringAnimation[] springAnimationArr = this.cornerSpringAnimations;
            if (i2 >= springAnimationArr.length) {
                updateShape(getState(), true);
                invalidateSelf();
                return;
            } else {
                if (springAnimationArr[i2] == null) {
                    springAnimationArr[i2] = new SpringAnimation(this, CORNER_SIZES_IN_PX[i2]);
                }
                springAnimationArr[i2].setSpring(new SpringForce().setDampingRatio(springForce.getDampingRatio()).setStiffness(springForce.getStiffness()));
                i2++;
            }
        }
    }

    public final void setElevation(float f2) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.elevation != f2) {
            materialShapeDrawableState.elevation = f2;
            updateZ();
        }
    }

    public final void setFillColor(@Nullable ColorStateList colorStateList) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.fillColor != colorStateList) {
            materialShapeDrawableState.fillColor = colorStateList;
            onStateChange(getState());
        }
    }

    public final void setInterpolation(float f2) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.interpolation != f2) {
            materialShapeDrawableState.interpolation = f2;
            this.pathDirty = true;
            this.strokePathDirty = true;
            invalidateSelf();
        }
    }

    public final void setPaintStyle() {
        this.drawableState.paintStyle = Paint.Style.FILL;
        super.invalidateSelf();
    }

    public final void setShadowColor() {
        this.shadowRenderer.setShadowColor(-12303292);
        this.drawableState.getClass();
        super.invalidateSelf();
    }

    public final void setShadowCompatibilityMode(int i2) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.shadowCompatMode != i2) {
            materialShapeDrawableState.shadowCompatMode = i2;
            super.invalidateSelf();
        }
    }

    @Override // com.google.android.material.shape.Shapeable
    public final void setShapeAppearanceModel(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        materialShapeDrawableState.shapeAppearanceModel = shapeAppearanceModel;
        materialShapeDrawableState.stateListShapeAppearanceModel = null;
        this.springAnimatedCornerSizes = null;
        this.springAnimatedStrokeCornerSizes = null;
        invalidateSelf();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final void setStateListShapeAppearanceModel(@NonNull StateListShapeAppearanceModel stateListShapeAppearanceModel) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.stateListShapeAppearanceModel != stateListShapeAppearanceModel) {
            materialShapeDrawableState.stateListShapeAppearanceModel = stateListShapeAppearanceModel;
            updateShape(getState(), true);
            invalidateSelf();
        }
    }

    public final void setStrokeColor(@Nullable ColorStateList colorStateList) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.strokeColor != colorStateList) {
            materialShapeDrawableState.strokeColor = colorStateList;
            onStateChange(getState());
        }
    }

    public final void setStrokeWidth(float f2) {
        this.drawableState.strokeWidth = f2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public final void setTint(@ColorInt int i2) {
        setTintList(ColorStateList.valueOf(i2));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(@Nullable ColorStateList colorStateList) {
        this.drawableState.tintList = colorStateList;
        updateTintFilter();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(@Nullable PorterDuff.Mode mode) {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        if (materialShapeDrawableState.tintMode != mode) {
            materialShapeDrawableState.tintMode = mode;
            updateTintFilter();
            super.invalidateSelf();
        }
    }

    public final boolean updateColorsForState(int[] iArr) {
        boolean z2;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.drawableState.fillColor == null || color2 == (colorForState2 = this.drawableState.fillColor.getColorForState(iArr, (color2 = (paint2 = this.fillPaint).getColor())))) {
            z2 = false;
        } else {
            paint2.setColor(colorForState2);
            z2 = true;
        }
        if (this.drawableState.strokeColor == null || color == (colorForState = this.drawableState.strokeColor.getColorForState(iArr, (color = (paint = this.strokePaint).getColor())))) {
            return z2;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final void updateShape(int[] iArr, boolean z2) {
        ShapeAppearanceModel shapeAppearanceModelBuild;
        CornerSize cornerSize;
        int i2;
        RectF boundsAsRectF$1 = getBoundsAsRectF$1();
        if (this.drawableState.stateListShapeAppearanceModel == null || boundsAsRectF$1.isEmpty()) {
            return;
        }
        boolean z3 = z2 | (this.cornerSpringForce == null);
        if (this.springAnimatedCornerSizes == null) {
            this.springAnimatedCornerSizes = new float[4];
        }
        StateListShapeAppearanceModel stateListShapeAppearanceModel = this.drawableState.stateListShapeAppearanceModel;
        ShapeAppearanceModel[] shapeAppearanceModelArr = stateListShapeAppearanceModel.shapeAppearanceModels;
        int i3 = stateListShapeAppearanceModel.stateCount;
        int[][] iArr2 = stateListShapeAppearanceModel.stateSpecs;
        StateListCornerSize stateListCornerSize = stateListShapeAppearanceModel.bottomRightCornerSizeOverride;
        StateListCornerSize stateListCornerSize2 = stateListShapeAppearanceModel.bottomLeftCornerSizeOverride;
        StateListCornerSize stateListCornerSize3 = stateListShapeAppearanceModel.topRightCornerSizeOverride;
        StateListCornerSize stateListCornerSize4 = stateListShapeAppearanceModel.topLeftCornerSizeOverride;
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                i4 = -1;
                break;
            } else if (StateSet.stateSetMatches(iArr2[i4], iArr)) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            int i5 = 0;
            while (true) {
                if (i5 >= i3) {
                    i2 = -1;
                    break;
                } else {
                    if (StateSet.stateSetMatches(iArr2[i5], iArr3)) {
                        i2 = i5;
                        break;
                    }
                    i5++;
                }
            }
            i4 = i2;
        }
        if (stateListCornerSize4 == null && stateListCornerSize3 == null && stateListCornerSize2 == null && stateListCornerSize == null) {
            shapeAppearanceModelBuild = shapeAppearanceModelArr[i4];
        } else {
            ShapeAppearanceModel.Builder builder = shapeAppearanceModelArr[i4].toBuilder();
            if (stateListCornerSize4 != null) {
                builder.topLeftCornerSize = stateListCornerSize4.getCornerSizeForState(iArr);
            }
            if (stateListCornerSize3 != null) {
                builder.topRightCornerSize = stateListCornerSize3.getCornerSizeForState(iArr);
            }
            if (stateListCornerSize2 != null) {
                builder.bottomLeftCornerSize = stateListCornerSize2.getCornerSizeForState(iArr);
            }
            if (stateListCornerSize != null) {
                builder.bottomRightCornerSize = stateListCornerSize.getCornerSizeForState(iArr);
            }
            shapeAppearanceModelBuild = builder.build();
        }
        int i6 = 0;
        while (i6 < 4) {
            this.pathProvider.getClass();
            if (i6 == 1) {
                cornerSize = shapeAppearanceModelBuild.bottomRightCornerSize;
            } else if (i6 != 2) {
                cornerSize = i6 != 3 ? shapeAppearanceModelBuild.topRightCornerSize : shapeAppearanceModelBuild.topLeftCornerSize;
            } else {
                cornerSize = shapeAppearanceModelBuild.bottomLeftCornerSize;
            }
            float cornerSize2 = cornerSize.getCornerSize(boundsAsRectF$1);
            if (z3) {
                this.springAnimatedCornerSizes[i6] = cornerSize2;
            }
            SpringAnimation[] springAnimationArr = this.cornerSpringAnimations;
            SpringAnimation springAnimation = springAnimationArr[i6];
            if (springAnimation != null) {
                springAnimation.animateToFinalPosition(cornerSize2);
                if (z3) {
                    springAnimationArr[i6].skipToEnd();
                }
            }
            i6++;
        }
        if (z3) {
            invalidateSelf();
        }
    }

    public final boolean updateTintFilter() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.tintFilter;
        PorterDuffColorFilter porterDuffColorFilter3 = this.strokeTintFilter;
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        ColorStateList colorStateList = materialShapeDrawableState.tintList;
        PorterDuff.Mode mode = materialShapeDrawableState.tintMode;
        if (colorStateList == null || mode == null) {
            int color = this.fillPaint.getColor();
            int iCompositeElevationOverlayIfNeeded = compositeElevationOverlayIfNeeded(color);
            this.resolvedTintColor = iCompositeElevationOverlayIfNeeded;
            porterDuffColorFilter = iCompositeElevationOverlayIfNeeded != color ? new PorterDuffColorFilter(iCompositeElevationOverlayIfNeeded, PorterDuff.Mode.SRC_IN) : null;
        } else {
            int iCompositeElevationOverlayIfNeeded2 = compositeElevationOverlayIfNeeded(colorStateList.getColorForState(getState(), 0));
            this.resolvedTintColor = iCompositeElevationOverlayIfNeeded2;
            porterDuffColorFilter = new PorterDuffColorFilter(iCompositeElevationOverlayIfNeeded2, mode);
        }
        this.tintFilter = porterDuffColorFilter;
        this.drawableState.getClass();
        this.strokeTintFilter = null;
        this.drawableState.getClass();
        return (ObjectsCompat.equals(porterDuffColorFilter2, this.tintFilter) && ObjectsCompat.equals(porterDuffColorFilter3, this.strokeTintFilter)) ? false : true;
    }

    public final void updateZ() {
        MaterialShapeDrawableState materialShapeDrawableState = this.drawableState;
        float f2 = materialShapeDrawableState.elevation + 0.0f;
        materialShapeDrawableState.shadowCompatRadius = (int) Math.ceil(0.75f * f2);
        this.drawableState.shadowCompatOffset = (int) Math.ceil(f2 * 0.25f);
        updateTintFilter();
        super.invalidateSelf();
    }
}
