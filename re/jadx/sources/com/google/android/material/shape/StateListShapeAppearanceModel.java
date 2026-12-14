package com.google.android.material.shape;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleableRes;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import java.io.IOException;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class StateListShapeAppearanceModel {
    public static final int CORNER_BOTTOM_LEFT = 4;
    public static final int CORNER_BOTTOM_RIGHT = 8;
    public static final int CORNER_TOP_LEFT = 1;
    public static final int CORNER_TOP_RIGHT = 2;
    private static final int INITIAL_CAPACITY = 10;

    @Nullable
    public final StateListCornerSize bottomLeftCornerSizeOverride;

    @Nullable
    public final StateListCornerSize bottomRightCornerSizeOverride;

    @NonNull
    public final ShapeAppearanceModel defaultShape;

    @NonNull
    public final ShapeAppearanceModel[] shapeAppearanceModels;
    public final int stateCount;

    @NonNull
    public final int[][] stateSpecs;

    @Nullable
    public final StateListCornerSize topLeftCornerSizeOverride;

    @Nullable
    public final StateListCornerSize topRightCornerSizeOverride;

    public static final class Builder {

        @Nullable
        public StateListCornerSize bottomLeftCornerSizeOverride;

        @Nullable
        public StateListCornerSize bottomRightCornerSizeOverride;

        @NonNull
        public ShapeAppearanceModel defaultShape;

        @NonNull
        public ShapeAppearanceModel[] shapeAppearanceModels;
        public int stateCount;

        @NonNull
        public int[][] stateSpecs;

        @Nullable
        public StateListCornerSize topLeftCornerSizeOverride;

        @Nullable
        public StateListCornerSize topRightCornerSizeOverride;

        public Builder(@NonNull ShapeAppearanceModel shapeAppearanceModel) {
            initialize();
            addStateShapeAppearanceModel(StateSet.WILD_CARD, shapeAppearanceModel);
        }

        @NonNull
        public final void addStateShapeAppearanceModel(@NonNull int[] iArr, @NonNull ShapeAppearanceModel shapeAppearanceModel) {
            int i2 = this.stateCount;
            if (i2 == 0 || iArr.length == 0) {
                this.defaultShape = shapeAppearanceModel;
            }
            int[][] iArr2 = this.stateSpecs;
            if (i2 >= iArr2.length) {
                int i3 = i2 + 10;
                int[][] iArr3 = new int[i3][];
                System.arraycopy(iArr2, 0, iArr3, 0, i2);
                this.stateSpecs = iArr3;
                ShapeAppearanceModel[] shapeAppearanceModelArr = new ShapeAppearanceModel[i3];
                System.arraycopy(this.shapeAppearanceModels, 0, shapeAppearanceModelArr, 0, i2);
                this.shapeAppearanceModels = shapeAppearanceModelArr;
            }
            int[][] iArr4 = this.stateSpecs;
            int i4 = this.stateCount;
            iArr4[i4] = iArr;
            this.shapeAppearanceModels[i4] = shapeAppearanceModel;
            this.stateCount = i4 + 1;
        }

        public final void initialize() {
            this.defaultShape = new ShapeAppearanceModel();
            this.stateSpecs = new int[10][];
            this.shapeAppearanceModels = new ShapeAppearanceModel[10];
        }
    }

    public StateListShapeAppearanceModel(Builder builder) {
        this.stateCount = builder.stateCount;
        this.defaultShape = builder.defaultShape;
        this.stateSpecs = builder.stateSpecs;
        this.shapeAppearanceModels = builder.shapeAppearanceModels;
        this.topLeftCornerSizeOverride = builder.topLeftCornerSizeOverride;
        this.topRightCornerSizeOverride = builder.topRightCornerSizeOverride;
        this.bottomLeftCornerSizeOverride = builder.bottomLeftCornerSizeOverride;
        this.bottomRightCornerSizeOverride = builder.bottomRightCornerSizeOverride;
    }

    @Nullable
    public static StateListShapeAppearanceModel create(@NonNull Context context, @NonNull TypedArray typedArray, @StyleableRes int i2) {
        int next;
        int resourceId = typedArray.getResourceId(i2, 0);
        if (resourceId == 0 || !Objects.equals(context.getResources().getResourceTypeName(resourceId), "xml")) {
            return null;
        }
        Builder builder = new Builder();
        builder.initialize();
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (xml.getName().equals("selector")) {
                    loadShapeAppearanceModelsFromItems(builder, context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                if (builder.stateCount == 0) {
                    return null;
                }
                return new StateListShapeAppearanceModel(builder);
            } catch (Throwable th) {
                if (xml != null) {
                    try {
                        xml.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            builder.initialize();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loadShapeAppearanceModelsFromItems(@NonNull Builder builder, @NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, R$styleable.MaterialShape) : theme.obtainStyledAttributes(attributeSet, R$styleable.MaterialShape, 0, 0);
                ShapeAppearanceModel shapeAppearanceModelBuild = ShapeAppearanceModel.builder(context, typedArrayObtainAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearance, 0), typedArrayObtainAttributes.getResourceId(R$styleable.MaterialShape_shapeAppearanceOverlay, 0)).build();
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i2 = 0;
                for (int i3 = 0; i3 < attributeCount; i3++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i3);
                    if (attributeNameResource != R$attr.shapeAppearance && attributeNameResource != R$attr.shapeAppearanceOverlay) {
                        int i4 = i2 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i3, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i2] = attributeNameResource;
                        i2 = i4;
                    }
                }
                builder.addStateShapeAppearanceModel(StateSet.trimStateSet(iArr, i2), shapeAppearanceModelBuild);
            }
        }
    }

    public static int swapCornerPositionRtl(int i2) {
        int i3 = i2 & 5;
        return ((i2 & 10) >> 1) | (i3 << 1);
    }

    @NonNull
    public final ShapeAppearanceModel getDefaultShape() {
        ShapeAppearanceModel shapeAppearanceModel = this.defaultShape;
        StateListCornerSize stateListCornerSize = this.bottomRightCornerSizeOverride;
        StateListCornerSize stateListCornerSize2 = this.bottomLeftCornerSizeOverride;
        StateListCornerSize stateListCornerSize3 = this.topRightCornerSizeOverride;
        StateListCornerSize stateListCornerSize4 = this.topLeftCornerSizeOverride;
        if (stateListCornerSize4 == null && stateListCornerSize3 == null && stateListCornerSize2 == null && stateListCornerSize == null) {
            return shapeAppearanceModel;
        }
        ShapeAppearanceModel.Builder builder = shapeAppearanceModel.toBuilder();
        if (stateListCornerSize4 != null) {
            builder.topLeftCornerSize = stateListCornerSize4.defaultCornerSize;
        }
        if (stateListCornerSize3 != null) {
            builder.topRightCornerSize = stateListCornerSize3.defaultCornerSize;
        }
        if (stateListCornerSize2 != null) {
            builder.bottomLeftCornerSize = stateListCornerSize2.defaultCornerSize;
        }
        if (stateListCornerSize != null) {
            builder.bottomRightCornerSize = stateListCornerSize.defaultCornerSize;
        }
        return builder.build();
    }

    public final boolean isStateful() {
        StateListCornerSize stateListCornerSize;
        StateListCornerSize stateListCornerSize2;
        StateListCornerSize stateListCornerSize3;
        StateListCornerSize stateListCornerSize4;
        return this.stateCount > 1 || ((stateListCornerSize = this.topLeftCornerSizeOverride) != null && stateListCornerSize.stateCount > 1) || (((stateListCornerSize2 = this.topRightCornerSizeOverride) != null && stateListCornerSize2.stateCount > 1) || (((stateListCornerSize3 = this.bottomLeftCornerSizeOverride) != null && stateListCornerSize3.stateCount > 1) || ((stateListCornerSize4 = this.bottomRightCornerSizeOverride) != null && stateListCornerSize4.stateCount > 1)));
    }
}
