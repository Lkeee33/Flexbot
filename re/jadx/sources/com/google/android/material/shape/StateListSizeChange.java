package com.google.android.material.shape;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleableRes;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class StateListSizeChange {
    private static final int INITIAL_CAPACITY = 10;

    @NonNull
    public SizeChange defaultSizeChange;
    public int stateCount;

    @NonNull
    public int[][] stateSpecs = new int[10][];

    @NonNull
    public SizeChange[] sizeChanges = new SizeChange[10];

    public static class SizeChange {

        @Nullable
        public SizeChangeAmount widthChange;
    }

    public static class SizeChangeAmount {
        public final float amount;
        public final SizeChangeType type;

        public SizeChangeAmount(SizeChangeType sizeChangeType, float f2) {
            this.type = sizeChangeType;
            this.amount = f2;
        }
    }

    public enum SizeChangeType {
        PERCENT,
        PIXELS
    }

    @Nullable
    public static StateListSizeChange create(@NonNull Context context, @NonNull TypedArray typedArray, @StyleableRes int i2) {
        int next;
        int resourceId = typedArray.getResourceId(i2, 0);
        if (resourceId == 0 || !context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            return null;
        }
        try {
            XmlResourceParser xml = context.getResources().getXml(resourceId);
            try {
                StateListSizeChange stateListSizeChange = new StateListSizeChange();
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
                    stateListSizeChange.loadSizeChangeFromItems(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                xml.close();
                return stateListSizeChange;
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
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    public final void loadSizeChangeFromItems(@NonNull Context context, @NonNull XmlResourceParser xmlResourceParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) throws XmlPullParserException, IOException {
        SizeChangeAmount sizeChangeAmount;
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                TypedArray typedArrayObtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, R$styleable.StateListSizeChange) : theme.obtainStyledAttributes(attributeSet, R$styleable.StateListSizeChange, 0, 0);
                TypedValue typedValuePeekValue = typedArrayObtainAttributes.peekValue(R$styleable.StateListSizeChange_widthChange);
                if (typedValuePeekValue != null) {
                    int i2 = typedValuePeekValue.type;
                    if (i2 == 5) {
                        sizeChangeAmount = new SizeChangeAmount(SizeChangeType.PIXELS, TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArrayObtainAttributes.getResources().getDisplayMetrics()));
                    } else if (i2 == 6) {
                        sizeChangeAmount = new SizeChangeAmount(SizeChangeType.PERCENT, typedValuePeekValue.getFraction(1.0f, 1.0f));
                    } else {
                        sizeChangeAmount = null;
                    }
                } else {
                    sizeChangeAmount = null;
                }
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i3 = 0;
                for (int i4 = 0; i4 < attributeCount; i4++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i4);
                    if (attributeNameResource != R$attr.widthChange) {
                        int i5 = i3 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i4, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i3] = attributeNameResource;
                        i3 = i5;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr, i3);
                SizeChange sizeChange = new SizeChange();
                sizeChange.widthChange = sizeChangeAmount;
                int i6 = this.stateCount;
                if (i6 == 0 || iArrTrimStateSet.length == 0) {
                    this.defaultSizeChange = sizeChange;
                }
                int[][] iArr2 = this.stateSpecs;
                if (i6 >= iArr2.length) {
                    int i7 = i6 + 10;
                    int[][] iArr3 = new int[i7][];
                    System.arraycopy(iArr2, 0, iArr3, 0, i6);
                    this.stateSpecs = iArr3;
                    SizeChange[] sizeChangeArr = new SizeChange[i7];
                    System.arraycopy(this.sizeChanges, 0, sizeChangeArr, 0, i6);
                    this.sizeChanges = sizeChangeArr;
                }
                int[][] iArr4 = this.stateSpecs;
                int i8 = this.stateCount;
                iArr4[i8] = iArrTrimStateSet;
                this.sizeChanges[i8] = sizeChange;
                this.stateCount = i8 + 1;
            }
        }
    }
}
