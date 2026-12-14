package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FlexboxLayout extends ViewGroup implements FlexContainer {
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    private int mAlignContent;
    private int mAlignItems;

    @Nullable
    private Drawable mDividerDrawableHorizontal;

    @Nullable
    private Drawable mDividerDrawableVertical;
    private int mDividerHorizontalHeight;
    private int mDividerVerticalWidth;
    private int mFlexDirection;
    private List<FlexLine> mFlexLines;
    private FlexboxHelper.FlexLinesResult mFlexLinesResult;
    private int mFlexWrap;
    private FlexboxHelper mFlexboxHelper;
    private int mJustifyContent;
    private int mMaxLine;
    private SparseIntArray mOrderCache;
    private int[] mReorderedIndices;
    private int mShowDividerHorizontal;
    private int mShowDividerVertical;

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() { // from class: com.google.android.flexbox.FlexboxLayout.LayoutParams.1
            @Override // android.os.Parcelable.Creator
            public final LayoutParams createFromParcel(Parcel parcel) {
                LayoutParams layoutParams = new LayoutParams(0, 0);
                layoutParams.mOrder = 1;
                layoutParams.mFlexGrow = 0.0f;
                layoutParams.mFlexShrink = 1.0f;
                layoutParams.mAlignSelf = -1;
                layoutParams.mFlexBasisPercent = -1.0f;
                layoutParams.mMaxWidth = 16777215;
                layoutParams.mMaxHeight = 16777215;
                layoutParams.mOrder = parcel.readInt();
                layoutParams.mFlexGrow = parcel.readFloat();
                layoutParams.mFlexShrink = parcel.readFloat();
                layoutParams.mAlignSelf = parcel.readInt();
                layoutParams.mFlexBasisPercent = parcel.readFloat();
                layoutParams.mMinWidth = parcel.readInt();
                layoutParams.mMinHeight = parcel.readInt();
                layoutParams.mMaxWidth = parcel.readInt();
                layoutParams.mMaxHeight = parcel.readInt();
                layoutParams.mWrapBefore = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) layoutParams).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) layoutParams).width = parcel.readInt();
                return layoutParams;
            }

            @Override // android.os.Parcelable.Creator
            public final LayoutParams[] newArray(int i2) {
                return new LayoutParams[i2];
            }
        };
        public int mAlignSelf;
        public float mFlexBasisPercent;
        public float mFlexGrow;
        public float mFlexShrink;
        public int mMaxHeight;
        public int mMaxWidth;
        public int mMinHeight;
        public int mMinWidth;
        public int mOrder;
        public boolean mWrapBefore;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mOrder = 1;
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = 16777215;
            this.mMaxHeight = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout_Layout);
            this.mOrder = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_order, 1);
            this.mFlexGrow = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0f);
            this.mFlexShrink = typedArrayObtainStyledAttributes.getFloat(R$styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0f);
            this.mAlignSelf = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
            this.mFlexBasisPercent = typedArrayObtainStyledAttributes.getFraction(R$styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0f);
            this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minWidth, 0);
            this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_minHeight, 0);
            this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxWidth, 16777215);
            this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.FlexboxLayout_Layout_layout_maxHeight, 16777215);
            this.mWrapBefore = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getAlignSelf() {
            return this.mAlignSelf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float getFlexGrow() {
            return this.mFlexGrow;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final float getFlexShrink() {
            return this.mFlexShrink;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMaxHeight() {
            return this.mMaxHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMaxWidth() {
            return this.mMaxWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMinHeight() {
            return this.mMinHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getMinWidth() {
            return this.mMinWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getOrder() {
            return this.mOrder;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public final boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.mOrder);
            parcel.writeFloat(this.mFlexGrow);
            parcel.writeFloat(this.mFlexShrink);
            parcel.writeInt(this.mAlignSelf);
            parcel.writeFloat(this.mFlexBasisPercent);
            parcel.writeInt(this.mMinWidth);
            parcel.writeInt(this.mMinHeight);
            parcel.writeInt(this.mMaxWidth);
            parcel.writeInt(this.mMaxHeight);
            parcel.writeByte(this.mWrapBefore ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mMaxLine = -1;
        this.mFlexboxHelper = new FlexboxHelper(this);
        this.mFlexLines = new ArrayList();
        this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FlexboxLayout, i2, 0);
        this.mFlexDirection = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexDirection, 0);
        this.mFlexWrap = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_flexWrap, 0);
        this.mJustifyContent = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_justifyContent, 0);
        this.mAlignItems = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignItems, 4);
        this.mAlignContent = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_alignContent, 5);
        this.mMaxLine = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_maxLine, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawable);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawableHorizontal);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.FlexboxLayout_dividerDrawableVertical);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i3 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDivider, 0);
        if (i3 != 0) {
            this.mShowDividerVertical = i3;
            this.mShowDividerHorizontal = i3;
        }
        int i4 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerVertical, 0);
        if (i4 != 0) {
            this.mShowDividerVertical = i4;
        }
        int i5 = typedArrayObtainStyledAttributes.getInt(R$styleable.FlexboxLayout_showDividerHorizontal, 0);
        if (i5 != 0) {
            this.mShowDividerHorizontal = i5;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private boolean allFlexLinesAreDummyBefore(int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.mFlexLines.get(i3).getItemCountNotGone() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean allViewsAreGoneBefore(int i2, int i3) {
        for (int i4 = 1; i4 <= i3; i4++) {
            View reorderedChildAt = getReorderedChildAt(i2 - i4);
            if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private void drawDividersHorizontal(Canvas canvas, boolean z2, boolean z3) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.mFlexLines.size();
        for (int i2 = 0; i2 < size; i2++) {
            FlexLine flexLine = this.mFlexLines.get(i2);
            for (int i3 = 0; i3 < flexLine.mItemCount; i3++) {
                int i4 = flexLine.mFirstIndex + i3;
                View reorderedChildAt = getReorderedChildAt(i4);
                if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                    if (hasDividerBeforeChildAtAlongMainAxis(i4, i3)) {
                        drawVerticalDivider(canvas, z2 ? reorderedChildAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (reorderedChildAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.mDividerVerticalWidth, flexLine.mTop, flexLine.mCrossSize);
                    }
                    if (i3 == flexLine.mItemCount - 1 && (this.mShowDividerVertical & 4) > 0) {
                        drawVerticalDivider(canvas, z2 ? (reorderedChildAt.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.mDividerVerticalWidth : reorderedChildAt.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, flexLine.mTop, flexLine.mCrossSize);
                    }
                }
            }
            if (hasDividerBeforeFlexLine(i2)) {
                drawHorizontalDivider(canvas, paddingLeft, z3 ? flexLine.mBottom : flexLine.mTop - this.mDividerHorizontalHeight, iMax);
            }
            if (hasEndDividerAfterFlexLine(i2) && (this.mShowDividerHorizontal & 4) > 0) {
                drawHorizontalDivider(canvas, paddingLeft, z3 ? flexLine.mTop - this.mDividerHorizontalHeight : flexLine.mBottom, iMax);
            }
        }
    }

    private void drawDividersVertical(Canvas canvas, boolean z2, boolean z3) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.mFlexLines.size();
        for (int i2 = 0; i2 < size; i2++) {
            FlexLine flexLine = this.mFlexLines.get(i2);
            for (int i3 = 0; i3 < flexLine.mItemCount; i3++) {
                int i4 = flexLine.mFirstIndex + i3;
                View reorderedChildAt = getReorderedChildAt(i4);
                if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                    if (hasDividerBeforeChildAtAlongMainAxis(i4, i3)) {
                        drawHorizontalDivider(canvas, flexLine.mLeft, z3 ? reorderedChildAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (reorderedChildAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.mDividerHorizontalHeight, flexLine.mCrossSize);
                    }
                    if (i3 == flexLine.mItemCount - 1 && (this.mShowDividerHorizontal & 4) > 0) {
                        drawHorizontalDivider(canvas, flexLine.mLeft, z3 ? (reorderedChildAt.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.mDividerHorizontalHeight : reorderedChildAt.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, flexLine.mCrossSize);
                    }
                }
            }
            if (hasDividerBeforeFlexLine(i2)) {
                drawVerticalDivider(canvas, z2 ? flexLine.mRight : flexLine.mLeft - this.mDividerVerticalWidth, paddingTop, iMax);
            }
            if (hasEndDividerAfterFlexLine(i2) && (this.mShowDividerVertical & 4) > 0) {
                drawVerticalDivider(canvas, z2 ? flexLine.mLeft - this.mDividerVerticalWidth : flexLine.mRight, paddingTop, iMax);
            }
        }
    }

    private void drawHorizontalDivider(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.mDividerDrawableHorizontal;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i2, i3, i4 + i2, this.mDividerHorizontalHeight + i3);
        this.mDividerDrawableHorizontal.draw(canvas);
    }

    private void drawVerticalDivider(Canvas canvas, int i2, int i3, int i4) {
        Drawable drawable = this.mDividerDrawableVertical;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i2, i3, this.mDividerVerticalWidth + i2, i4 + i3);
        this.mDividerDrawableVertical.draw(canvas);
    }

    private boolean hasDividerBeforeChildAtAlongMainAxis(int i2, int i3) {
        if (allViewsAreGoneBefore(i2, i3)) {
            if (isMainAxisDirectionHorizontal()) {
                return (this.mShowDividerVertical & 1) != 0;
            }
            return (this.mShowDividerHorizontal & 1) != 0;
        }
        if (isMainAxisDirectionHorizontal()) {
            return (this.mShowDividerVertical & 2) != 0;
        }
        return (this.mShowDividerHorizontal & 2) != 0;
    }

    private boolean hasDividerBeforeFlexLine(int i2) {
        if (i2 >= 0 && i2 < this.mFlexLines.size()) {
            if (allFlexLinesAreDummyBefore(i2)) {
                if (isMainAxisDirectionHorizontal()) {
                    return (this.mShowDividerHorizontal & 1) != 0;
                }
                return (this.mShowDividerVertical & 1) != 0;
            }
            if (isMainAxisDirectionHorizontal()) {
                return (this.mShowDividerHorizontal & 2) != 0;
            }
            if ((this.mShowDividerVertical & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean hasEndDividerAfterFlexLine(int i2) {
        if (i2 >= 0 && i2 < this.mFlexLines.size()) {
            for (int i3 = i2 + 1; i3 < this.mFlexLines.size(); i3++) {
                if (this.mFlexLines.get(i3).getItemCountNotGone() > 0) {
                    return false;
                }
            }
            if (isMainAxisDirectionHorizontal()) {
                return (this.mShowDividerHorizontal & 4) != 0;
            }
            if ((this.mShowDividerVertical & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:57:0x0126  */
    /* JADX WARN: Code duplicated, block: B:60:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0156  */
    /* JADX WARN: Code duplicated, block: B:64:0x017a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0188  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:72:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f2  */
    private void layoutHorizontal(boolean z2, int i2, int i3, int i4, int i5) {
        float measuredWidth;
        float f2;
        float f3;
        float fMax;
        int i6;
        int i7;
        View reorderedChildAt;
        boolean z3;
        int i8;
        int i9;
        float f4;
        float f5;
        int i10;
        float f6;
        int i11;
        View view;
        FlexLine flexLine;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i12 = i4 - i2;
        int paddingBottom = (i5 - i3) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.mFlexLines.size();
        for (int i13 = 0; i13 < size; i13++) {
            FlexLine flexLine2 = this.mFlexLines.get(i13);
            if (hasDividerBeforeFlexLine(i13)) {
                int i14 = this.mDividerHorizontalHeight;
                paddingBottom -= i14;
                paddingTop += i14;
            }
            int i15 = paddingBottom;
            int i16 = this.mJustifyContent;
            char c2 = 4;
            int i17 = 2;
            boolean z4 = true;
            if (i16 == 0) {
                measuredWidth = paddingLeft;
                f2 = i12 - paddingRight;
            } else if (i16 != 1) {
                if (i16 == 2) {
                    int i18 = flexLine2.mMainSize;
                    measuredWidth = paddingLeft + ((i12 - i18) / 2.0f);
                    f2 = (i12 - paddingRight) - ((i12 - i18) / 2.0f);
                } else if (i16 == 3) {
                    measuredWidth = paddingLeft;
                    int itemCountNotGone = flexLine2.getItemCountNotGone();
                    f3 = (i12 - flexLine2.mMainSize) / (itemCountNotGone != 1 ? itemCountNotGone - 1 : 1.0f);
                    f2 = i12 - paddingRight;
                } else if (i16 == 4) {
                    int itemCountNotGone2 = flexLine2.getItemCountNotGone();
                    float f7 = itemCountNotGone2 != 0 ? (i12 - flexLine2.mMainSize) / itemCountNotGone2 : 0.0f;
                    float f8 = f7 / 2.0f;
                    measuredWidth = paddingLeft + f8;
                    float f9 = (i12 - paddingRight) - f8;
                    f3 = f7;
                    f2 = f9;
                } else {
                    if (i16 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.mJustifyContent);
                    }
                    int itemCountNotGone3 = flexLine2.getItemCountNotGone();
                    f3 = itemCountNotGone3 != 0 ? (i12 - flexLine2.mMainSize) / (itemCountNotGone3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f3;
                    f2 = (i12 - paddingRight) - f3;
                }
                fMax = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < flexLine2.mItemCount) {
                    i7 = flexLine2.mFirstIndex + i6;
                    reorderedChildAt = getReorderedChildAt(i7);
                    char c3 = c2;
                    if (reorderedChildAt != null) {
                        z3 = z4;
                        if (reorderedChildAt.getVisibility() == 8) {
                            z3 = z3;
                        } else {
                            LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                            f4 = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                            f5 = f2 - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                            if (hasDividerBeforeChildAtAlongMainAxis(i7, i6)) {
                                int i19 = this.mDividerVerticalWidth;
                                float f10 = i19;
                                f4 += f10;
                                f5 -= f10;
                                i10 = i19;
                            } else {
                                i10 = 0;
                            }
                            f6 = f5;
                            if (i6 == flexLine2.mItemCount - 1 || (this.mShowDividerVertical & 4) <= 0) {
                                i11 = 0;
                            } else {
                                i11 = this.mDividerVerticalWidth;
                            }
                            if (this.mFlexWrap == i17) {
                                if (z2) {
                                    i9 = i17;
                                    view = reorderedChildAt;
                                    this.mFlexboxHelper.layoutSingleChildHorizontal(view, flexLine2, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), i15 - reorderedChildAt.getMeasuredHeight(), Math.round(f6), i15);
                                } else {
                                    view = reorderedChildAt;
                                    i9 = i17;
                                    this.mFlexboxHelper.layoutSingleChildHorizontal(view, flexLine2, Math.round(f4), i15 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f4), i15);
                                }
                                i8 = i15;
                            } else {
                                i6 = i6;
                                view = reorderedChildAt;
                                z3 = z3;
                                i9 = i17;
                                i8 = i15;
                                if (z2) {
                                    this.mFlexboxHelper.layoutSingleChildHorizontal(view, flexLine2, Math.round(f6) - view.getMeasuredWidth(), paddingTop, Math.round(f6), view.getMeasuredHeight() + paddingTop);
                                } else {
                                    int i20 = paddingTop;
                                    this.mFlexboxHelper.layoutSingleChildHorizontal(view, flexLine2, Math.round(f4), i20, view.getMeasuredWidth() + Math.round(f4), view.getMeasuredHeight() + i20);
                                    paddingTop = i20;
                                }
                            }
                            measuredWidth = f4 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
                            float measuredWidth2 = f6 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin);
                            if (z2) {
                                flexLine = flexLine2;
                                flexLine.updatePositionFromView(view, i11, 0, i10, 0);
                            } else {
                                flexLine = flexLine2;
                                flexLine.updatePositionFromView(view, i10, 0, i11, 0);
                            }
                            flexLine2 = flexLine;
                            f2 = measuredWidth2;
                        }
                        i6++;
                        c2 = c3;
                        i17 = i9;
                        z4 = z3;
                        i15 = i8;
                    } else {
                        z3 = z4;
                    }
                    i9 = i17;
                    i6 = i6;
                    i8 = i15;
                    i6++;
                    c2 = c3;
                    i17 = i9;
                    z4 = z3;
                    i15 = i8;
                }
                int i21 = flexLine2.mCrossSize;
                paddingTop += i21;
                paddingBottom = i15 - i21;
            } else {
                int i22 = flexLine2.mMainSize;
                f2 = i22 - paddingLeft;
                measuredWidth = (i12 - i22) + paddingRight;
            }
            f3 = 0.0f;
            fMax = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < flexLine2.mItemCount) {
                i7 = flexLine2.mFirstIndex + i6;
                reorderedChildAt = getReorderedChildAt(i7);
                char c4 = c2;
                if (reorderedChildAt != null) {
                    z3 = z4;
                    if (reorderedChildAt.getVisibility() == 8) {
                        z3 = z3;
                    } else {
                        LayoutParams layoutParams2 = (LayoutParams) reorderedChildAt.getLayoutParams();
                        f4 = measuredWidth + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                        f5 = f2 - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        if (hasDividerBeforeChildAtAlongMainAxis(i7, i6)) {
                            int i110 = this.mDividerVerticalWidth;
                            float f11 = i110;
                            f4 += f11;
                            f5 -= f11;
                            i10 = i110;
                        } else {
                            i10 = 0;
                        }
                        f6 = f5;
                        if (i6 == flexLine2.mItemCount - 1) {
                            i11 = 0;
                        } else {
                            i11 = 0;
                        }
                        if (this.mFlexWrap == i17) {
                            if (z2) {
                                i9 = i17;
                                view = reorderedChildAt;
                                this.mFlexboxHelper.layoutSingleChildHorizontal(view, flexLine2, Math.round(f6) - reorderedChildAt.getMeasuredWidth(), i15 - reorderedChildAt.getMeasuredHeight(), Math.round(f6), i15);
                            } else {
                                view = reorderedChildAt;
                                i9 = i17;
                                this.mFlexboxHelper.layoutSingleChildHorizontal(view, flexLine2, Math.round(f4), i15 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f4), i15);
                            }
                            i8 = i15;
                        } else {
                            i6 = i6;
                            view = reorderedChildAt;
                            z3 = z3;
                            i9 = i17;
                            i8 = i15;
                            if (z2) {
                                this.mFlexboxHelper.layoutSingleChildHorizontal(view, flexLine2, Math.round(f6) - view.getMeasuredWidth(), paddingTop, Math.round(f6), view.getMeasuredHeight() + paddingTop);
                            } else {
                                int i23 = paddingTop;
                                this.mFlexboxHelper.layoutSingleChildHorizontal(view, flexLine2, Math.round(f4), i23, view.getMeasuredWidth() + Math.round(f4), view.getMeasuredHeight() + i23);
                                paddingTop = i23;
                            }
                        }
                        measuredWidth = f4 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        float measuredWidth3 = f6 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin);
                        if (z2) {
                            flexLine = flexLine2;
                            flexLine.updatePositionFromView(view, i11, 0, i10, 0);
                        } else {
                            flexLine = flexLine2;
                            flexLine.updatePositionFromView(view, i10, 0, i11, 0);
                        }
                        flexLine2 = flexLine;
                        f2 = measuredWidth3;
                    }
                    i6++;
                    c2 = c4;
                    i17 = i9;
                    z4 = z3;
                    i15 = i8;
                } else {
                    z3 = z4;
                }
                i9 = i17;
                i6 = i6;
                i8 = i15;
                i6++;
                c2 = c4;
                i17 = i9;
                z4 = z3;
                i15 = i8;
            }
            int i24 = flexLine2.mCrossSize;
            paddingTop += i24;
            paddingBottom = i15 - i24;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:48:0x0106  */
    /* JADX WARN: Code duplicated, block: B:50:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0120  */
    /* JADX WARN: Code duplicated, block: B:58:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    /* JADX WARN: Code duplicated, block: B:61:0x014a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0169  */
    /* JADX WARN: Code duplicated, block: B:64:0x0171  */
    /* JADX WARN: Code duplicated, block: B:65:0x018d  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:72:0x01dc  */
    private void layoutVertical(boolean z2, boolean z3, int i2, int i3, int i4, int i5) {
        float measuredHeight;
        float f2;
        float f3;
        float fMax;
        int i6;
        int i7;
        int i8;
        View reorderedChildAt;
        char c2;
        int i9;
        int i10;
        float f4;
        float f5;
        int i11;
        float f6;
        int i12;
        FlexLine flexLine;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i13 = i5 - i3;
        int i14 = (i4 - i2) - paddingRight;
        int size = this.mFlexLines.size();
        for (int i15 = 0; i15 < size; i15++) {
            FlexLine flexLine2 = this.mFlexLines.get(i15);
            if (hasDividerBeforeFlexLine(i15)) {
                int i16 = this.mDividerVerticalWidth;
                paddingLeft += i16;
                i14 -= i16;
            }
            int i17 = i14;
            int i18 = this.mJustifyContent;
            char c3 = 4;
            int i19 = 1;
            if (i18 == 0) {
                measuredHeight = paddingTop;
                f2 = i13 - paddingBottom;
            } else if (i18 != 1) {
                if (i18 == 2) {
                    int i20 = flexLine2.mMainSize;
                    measuredHeight = paddingTop + ((i13 - i20) / 2.0f);
                    f2 = (i13 - paddingBottom) - ((i13 - i20) / 2.0f);
                } else if (i18 == 3) {
                    measuredHeight = paddingTop;
                    int itemCountNotGone = flexLine2.getItemCountNotGone();
                    f3 = (i13 - flexLine2.mMainSize) / (itemCountNotGone != 1 ? itemCountNotGone - 1 : 1.0f);
                    f2 = i13 - paddingBottom;
                } else if (i18 == 4) {
                    int itemCountNotGone2 = flexLine2.getItemCountNotGone();
                    f3 = itemCountNotGone2 != 0 ? (i13 - flexLine2.mMainSize) / itemCountNotGone2 : 0.0f;
                    float f7 = f3 / 2.0f;
                    measuredHeight = paddingTop + f7;
                    f2 = (i13 - paddingBottom) - f7;
                } else {
                    if (i18 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.mJustifyContent);
                    }
                    int itemCountNotGone3 = flexLine2.getItemCountNotGone();
                    f3 = itemCountNotGone3 != 0 ? (i13 - flexLine2.mMainSize) / (itemCountNotGone3 + 1) : 0.0f;
                    measuredHeight = paddingTop + f3;
                    f2 = (i13 - paddingBottom) - f3;
                }
                fMax = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < flexLine2.mItemCount) {
                    i7 = flexLine2.mFirstIndex + i6;
                    i8 = i19;
                    reorderedChildAt = getReorderedChildAt(i7);
                    if (reorderedChildAt != null) {
                        c2 = c3;
                        if (reorderedChildAt.getVisibility() == 8) {
                            LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                            f4 = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                            f5 = f2 - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            if (hasDividerBeforeChildAtAlongMainAxis(i7, i6)) {
                                i11 = this.mDividerHorizontalHeight;
                                float f8 = i11;
                                f4 += f8;
                                f5 -= f8;
                            } else {
                                i11 = 0;
                            }
                            f6 = f5;
                            if (i6 == flexLine2.mItemCount - i8 || (this.mShowDividerHorizontal & 4) <= 0) {
                                i12 = 0;
                            } else {
                                i12 = this.mDividerHorizontalHeight;
                            }
                            if (z2) {
                                if (z3) {
                                    i10 = i6;
                                    this.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine2, true, i17 - reorderedChildAt.getMeasuredWidth(), Math.round(f6) - reorderedChildAt.getMeasuredHeight(), i17, Math.round(f6));
                                } else {
                                    i10 = i6;
                                    this.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine2, true, i17 - reorderedChildAt.getMeasuredWidth(), Math.round(f4), i17, reorderedChildAt.getMeasuredHeight() + Math.round(f4));
                                }
                                i9 = i17;
                            } else {
                                i10 = i6;
                                i8 = i8;
                                i9 = i17;
                                if (z3) {
                                    this.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine2, false, paddingLeft, Math.round(f6) - reorderedChildAt.getMeasuredHeight(), reorderedChildAt.getMeasuredWidth() + paddingLeft, Math.round(f6));
                                } else {
                                    int i21 = paddingLeft;
                                    this.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine2, false, i21, Math.round(f4), reorderedChildAt.getMeasuredWidth() + i21, reorderedChildAt.getMeasuredHeight() + Math.round(f4));
                                    paddingLeft = i21;
                                }
                            }
                            measuredHeight = f4 + reorderedChildAt.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            float measuredHeight2 = f6 - ((reorderedChildAt.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin);
                            if (z3) {
                                flexLine = flexLine2;
                                flexLine.updatePositionFromView(reorderedChildAt, 0, i12, 0, i11);
                            } else {
                                flexLine = flexLine2;
                                flexLine.updatePositionFromView(reorderedChildAt, 0, i11, 0, i12);
                            }
                            flexLine2 = flexLine;
                            f2 = measuredHeight2;
                        }
                        i6 = i10 + 1;
                        c3 = c2;
                        i19 = i8;
                        i17 = i9;
                    } else {
                        c2 = c3;
                    }
                    i10 = i6;
                    i8 = i8;
                    i9 = i17;
                    i6 = i10 + 1;
                    c3 = c2;
                    i19 = i8;
                    i17 = i9;
                }
                int i22 = flexLine2.mCrossSize;
                paddingLeft += i22;
                i14 = i17 - i22;
            } else {
                int i23 = flexLine2.mMainSize;
                f2 = i23 - paddingTop;
                measuredHeight = (i13 - i23) + paddingBottom;
            }
            f3 = 0.0f;
            fMax = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < flexLine2.mItemCount) {
                i7 = flexLine2.mFirstIndex + i6;
                i8 = i19;
                reorderedChildAt = getReorderedChildAt(i7);
                if (reorderedChildAt != null) {
                    c2 = c3;
                    if (reorderedChildAt.getVisibility() == 8) {
                        LayoutParams layoutParams2 = (LayoutParams) reorderedChildAt.getLayoutParams();
                        f4 = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                        f5 = f2 - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        if (hasDividerBeforeChildAtAlongMainAxis(i7, i6)) {
                            i11 = this.mDividerHorizontalHeight;
                            float f9 = i11;
                            f4 += f9;
                            f5 -= f9;
                        } else {
                            i11 = 0;
                        }
                        f6 = f5;
                        if (i6 == flexLine2.mItemCount - i8) {
                            i12 = 0;
                        } else {
                            i12 = 0;
                        }
                        if (z2) {
                            if (z3) {
                                i10 = i6;
                                this.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine2, true, i17 - reorderedChildAt.getMeasuredWidth(), Math.round(f6) - reorderedChildAt.getMeasuredHeight(), i17, Math.round(f6));
                            } else {
                                i10 = i6;
                                this.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine2, true, i17 - reorderedChildAt.getMeasuredWidth(), Math.round(f4), i17, reorderedChildAt.getMeasuredHeight() + Math.round(f4));
                            }
                            i9 = i17;
                        } else {
                            i10 = i6;
                            i8 = i8;
                            i9 = i17;
                            if (z3) {
                                this.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine2, false, paddingLeft, Math.round(f6) - reorderedChildAt.getMeasuredHeight(), reorderedChildAt.getMeasuredWidth() + paddingLeft, Math.round(f6));
                            } else {
                                int i24 = paddingLeft;
                                this.mFlexboxHelper.layoutSingleChildVertical(reorderedChildAt, flexLine2, false, i24, Math.round(f4), reorderedChildAt.getMeasuredWidth() + i24, reorderedChildAt.getMeasuredHeight() + Math.round(f4));
                                paddingLeft = i24;
                            }
                        }
                        measuredHeight = f4 + reorderedChildAt.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        float measuredHeight3 = f6 - ((reorderedChildAt.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin);
                        if (z3) {
                            flexLine = flexLine2;
                            flexLine.updatePositionFromView(reorderedChildAt, 0, i12, 0, i11);
                        } else {
                            flexLine = flexLine2;
                            flexLine.updatePositionFromView(reorderedChildAt, 0, i11, 0, i12);
                        }
                        flexLine2 = flexLine;
                        f2 = measuredHeight3;
                    }
                    i6 = i10 + 1;
                    c3 = c2;
                    i19 = i8;
                    i17 = i9;
                } else {
                    c2 = c3;
                }
                i10 = i6;
                i8 = i8;
                i9 = i17;
                i6 = i10 + 1;
                c3 = c2;
                i19 = i8;
                i17 = i9;
            }
            int i25 = flexLine2.mCrossSize;
            paddingLeft += i25;
            i14 = i17 - i25;
        }
    }

    private void measureHorizontal(int i2, int i3) {
        this.mFlexLines.clear();
        FlexboxHelper.FlexLinesResult flexLinesResult = this.mFlexLinesResult;
        flexLinesResult.mFlexLines = null;
        flexLinesResult.mChildState = 0;
        this.mFlexboxHelper.calculateFlexLines(flexLinesResult, i2, i3, Integer.MAX_VALUE, 0, -1, null);
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(i2, i3, 0);
        if (this.mAlignItems == 3) {
            for (FlexLine flexLine : this.mFlexLines) {
                int iMax = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < flexLine.mItemCount; i4++) {
                    View reorderedChildAt = getReorderedChildAt(flexLine.mFirstIndex + i4);
                    if (reorderedChildAt != null && reorderedChildAt.getVisibility() != 8) {
                        LayoutParams layoutParams = (LayoutParams) reorderedChildAt.getLayoutParams();
                        iMax = this.mFlexWrap != 2 ? Math.max(iMax, reorderedChildAt.getMeasuredHeight() + Math.max(flexLine.mMaxBaseline - reorderedChildAt.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, reorderedChildAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max(reorderedChildAt.getBaseline() + (flexLine.mMaxBaseline - reorderedChildAt.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                    }
                }
                flexLine.mCrossSize = iMax;
            }
        }
        this.mFlexboxHelper.determineCrossSize(i2, i3, getPaddingBottom() + getPaddingTop());
        this.mFlexboxHelper.stretchViews(0);
        setMeasuredDimensionForFlex(this.mFlexDirection, i2, i3, this.mFlexLinesResult.mChildState);
    }

    private void measureVertical(int i2, int i3) {
        this.mFlexLines.clear();
        FlexboxHelper.FlexLinesResult flexLinesResult = this.mFlexLinesResult;
        flexLinesResult.mFlexLines = null;
        flexLinesResult.mChildState = 0;
        this.mFlexboxHelper.calculateFlexLines(flexLinesResult, i3, i2, Integer.MAX_VALUE, 0, -1, null);
        this.mFlexLines = this.mFlexLinesResult.mFlexLines;
        this.mFlexboxHelper.determineMainSize(i2, i3, 0);
        this.mFlexboxHelper.determineCrossSize(i2, i3, getPaddingRight() + getPaddingLeft());
        this.mFlexboxHelper.stretchViews(0);
        setMeasuredDimensionForFlex(this.mFlexDirection, i2, i3, this.mFlexLinesResult.mChildState);
    }

    private void setMeasuredDimensionForFlex(int i2, int i3, int i4, int i5) {
        int paddingBottom;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        if (i2 == 0 || i2 == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i2 != 2 && i2 != 3) {
                throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Invalid flex direction: "));
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i5 = View.combineMeasuredStates(i5, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i3, i5);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i3, i5);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException(j$a$$ExternalSyntheticOutline1.m(mode, "Unknown width mode is set: "));
            }
            if (size < largestMainSize) {
                i5 = View.combineMeasuredStates(i5, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i3, i5);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < paddingBottom) {
                i5 = View.combineMeasuredStates(i5, 256);
            } else {
                size2 = paddingBottom;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i4, i5);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i4, i5);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException(j$a$$ExternalSyntheticOutline1.m(mode2, "Unknown height mode is set: "));
            }
            if (size2 < paddingBottom) {
                i5 = View.combineMeasuredStates(i5, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i4, i5);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    private void setWillNotDrawFlag() {
        if (this.mDividerDrawableHorizontal == null && this.mDividerDrawableVertical == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (this.mOrderCache == null) {
            this.mOrderCache = new SparseIntArray(getChildCount());
        }
        FlexboxHelper flexboxHelper = this.mFlexboxHelper;
        SparseIntArray sparseIntArray = this.mOrderCache;
        FlexContainer flexContainer = flexboxHelper.mFlexContainer;
        int flexItemCount = flexContainer.getFlexItemCount();
        ArrayList arrayListCreateOrders = flexboxHelper.createOrders(flexItemCount);
        FlexboxHelper.Order order = new FlexboxHelper.Order(0);
        if (view == null || !(layoutParams instanceof FlexItem)) {
            order.order = 1;
        } else {
            order.order = ((FlexItem) layoutParams).getOrder();
        }
        if (i2 == -1 || i2 == flexItemCount || i2 >= flexContainer.getFlexItemCount()) {
            order.index = flexItemCount;
        } else {
            order.index = i2;
            for (int i3 = i2; i3 < flexItemCount; i3++) {
                ((FlexboxHelper.Order) arrayListCreateOrders.get(i3)).index++;
            }
        }
        arrayListCreateOrders.add(order);
        this.mReorderedIndices = FlexboxHelper.sortOrdersIntoReorderedIndices(flexItemCount + 1, arrayListCreateOrders, sparseIntArray);
        super.addView(view, i2, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams)) {
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                LayoutParams layoutParams2 = new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
                layoutParams2.mOrder = 1;
                layoutParams2.mFlexGrow = 0.0f;
                layoutParams2.mFlexShrink = 1.0f;
                layoutParams2.mAlignSelf = -1;
                layoutParams2.mFlexBasisPercent = -1.0f;
                layoutParams2.mMaxWidth = 16777215;
                layoutParams2.mMaxHeight = 16777215;
                return layoutParams2;
            }
            LayoutParams layoutParams3 = new LayoutParams(layoutParams);
            layoutParams3.mOrder = 1;
            layoutParams3.mFlexGrow = 0.0f;
            layoutParams3.mFlexShrink = 1.0f;
            layoutParams3.mAlignSelf = -1;
            layoutParams3.mFlexBasisPercent = -1.0f;
            layoutParams3.mMaxWidth = 16777215;
            layoutParams3.mMaxHeight = 16777215;
            return layoutParams3;
        }
        LayoutParams layoutParams4 = (LayoutParams) layoutParams;
        LayoutParams layoutParams5 = new LayoutParams(layoutParams4);
        layoutParams5.mOrder = 1;
        layoutParams5.mFlexGrow = 0.0f;
        layoutParams5.mFlexShrink = 1.0f;
        layoutParams5.mAlignSelf = -1;
        layoutParams5.mFlexBasisPercent = -1.0f;
        layoutParams5.mMaxWidth = 16777215;
        layoutParams5.mMaxHeight = 16777215;
        layoutParams5.mOrder = layoutParams4.mOrder;
        layoutParams5.mFlexGrow = layoutParams4.mFlexGrow;
        layoutParams5.mFlexShrink = layoutParams4.mFlexShrink;
        layoutParams5.mAlignSelf = layoutParams4.mAlignSelf;
        layoutParams5.mFlexBasisPercent = layoutParams4.mFlexBasisPercent;
        layoutParams5.mMinWidth = layoutParams4.mMinWidth;
        layoutParams5.mMinHeight = layoutParams4.mMinHeight;
        layoutParams5.mMaxWidth = layoutParams4.mMaxWidth;
        layoutParams5.mMaxHeight = layoutParams4.mMaxHeight;
        layoutParams5.mWrapBefore = layoutParams4.mWrapBefore;
        return layoutParams5;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignContent() {
        return this.mAlignContent;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignItems() {
        return this.mAlignItems;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildHeightMeasureSpec(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildWidthMeasureSpec(int i2, int i3, int i4) {
        return ViewGroup.getChildMeasureSpec(i2, i3, i4);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthCrossAxis(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthMainAxis(View view, int i2, int i3) {
        int i4;
        int i5;
        if (isMainAxisDirectionHorizontal()) {
            i4 = hasDividerBeforeChildAtAlongMainAxis(i2, i3) ? this.mDividerVerticalWidth : 0;
            if ((this.mShowDividerVertical & 4) <= 0) {
                return i4;
            }
            i5 = this.mDividerVerticalWidth;
        } else {
            i4 = hasDividerBeforeChildAtAlongMainAxis(i2, i3) ? this.mDividerHorizontalHeight : 0;
            if ((this.mShowDividerHorizontal & 4) <= 0) {
                return i4;
            }
            i5 = this.mDividerHorizontalHeight;
        }
        return i4 + i5;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.mDividerDrawableHorizontal;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.mDividerDrawableVertical;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexDirection() {
        return this.mFlexDirection;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getFlexItemAt(int i2) {
        return getChildAt(i2);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<FlexLine> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.mFlexLines.size());
        for (FlexLine flexLine : this.mFlexLines) {
            if (flexLine.getItemCountNotGone() != 0) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List<FlexLine> getFlexLinesInternal() {
        return this.mFlexLines;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexWrap() {
        return this.mFlexWrap;
    }

    public int getJustifyContent() {
        return this.mJustifyContent;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getLargestMainSize() {
        Iterator<FlexLine> it = this.mFlexLines.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().mMainSize);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getMaxLine() {
        return this.mMaxLine;
    }

    public View getReorderedChildAt(int i2) {
        if (i2 < 0) {
            return null;
        }
        int[] iArr = this.mReorderedIndices;
        if (i2 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i2]);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getReorderedFlexItemAt(int i2) {
        return getReorderedChildAt(i2);
    }

    public int getShowDividerHorizontal() {
        return this.mShowDividerHorizontal;
    }

    public int getShowDividerVertical() {
        return this.mShowDividerVertical;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getSumOfCrossSize() {
        int size = this.mFlexLines.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            FlexLine flexLine = this.mFlexLines.get(i3);
            if (hasDividerBeforeFlexLine(i3)) {
                i2 += isMainAxisDirectionHorizontal() ? this.mDividerHorizontalHeight : this.mDividerVerticalWidth;
            }
            if (hasEndDividerAfterFlexLine(i3)) {
                i2 += isMainAxisDirectionHorizontal() ? this.mDividerHorizontalHeight : this.mDividerVerticalWidth;
            }
            i2 += flexLine.mCrossSize;
        }
        return i2;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public boolean isMainAxisDirectionHorizontal() {
        int i2 = this.mFlexDirection;
        return i2 == 0 || i2 == 1;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mDividerDrawableVertical == null && this.mDividerDrawableHorizontal == null) {
            return;
        }
        if (this.mShowDividerHorizontal == 0 && this.mShowDividerVertical == 0) {
            return;
        }
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i2 = this.mFlexDirection;
        if (i2 == 0) {
            drawDividersHorizontal(canvas, layoutDirection == 1, this.mFlexWrap == 2);
            return;
        }
        if (i2 == 1) {
            drawDividersHorizontal(canvas, layoutDirection != 1, this.mFlexWrap == 2);
            return;
        }
        if (i2 == 2) {
            boolean z2 = layoutDirection == 1;
            if (this.mFlexWrap == 2) {
                z2 = !z2;
            }
            drawDividersVertical(canvas, z2, false);
            return;
        }
        if (i2 != 3) {
            return;
        }
        boolean z3 = layoutDirection == 1;
        if (this.mFlexWrap == 2) {
            z3 = !z3;
        }
        drawDividersVertical(canvas, z3, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        boolean z3;
        int layoutDirection = ViewCompat.getLayoutDirection(this);
        int i6 = this.mFlexDirection;
        if (i6 == 0) {
            layoutHorizontal(layoutDirection == 1, i2, i3, i4, i5);
            return;
        }
        if (i6 == 1) {
            layoutHorizontal(layoutDirection != 1, i2, i3, i4, i5);
            return;
        }
        if (i6 == 2) {
            z3 = layoutDirection == 1;
            if (this.mFlexWrap == 2) {
                z3 = !z3;
            }
            layoutVertical(z3, false, i2, i3, i4, i5);
            return;
        }
        if (i6 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.mFlexDirection);
        }
        z3 = layoutDirection == 1;
        if (this.mFlexWrap == 2) {
            z3 = !z3;
        }
        layoutVertical(z3, true, i2, i3, i4, i5);
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.mOrderCache == null) {
            this.mOrderCache = new SparseIntArray(getChildCount());
        }
        FlexboxHelper flexboxHelper = this.mFlexboxHelper;
        SparseIntArray sparseIntArray = this.mOrderCache;
        FlexContainer flexContainer = flexboxHelper.mFlexContainer;
        int flexItemCount = flexContainer.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            FlexboxHelper flexboxHelper2 = this.mFlexboxHelper;
            SparseIntArray sparseIntArray2 = this.mOrderCache;
            int flexItemCount2 = flexboxHelper2.mFlexContainer.getFlexItemCount();
            this.mReorderedIndices = FlexboxHelper.sortOrdersIntoReorderedIndices(flexItemCount2, flexboxHelper2.createOrders(flexItemCount2), sparseIntArray2);
            break;
        }
        for (int i4 = 0; i4 < flexItemCount; i4++) {
            View flexItemAt = flexContainer.getFlexItemAt(i4);
            if (flexItemAt != null && ((FlexItem) flexItemAt.getLayoutParams()).getOrder() != sparseIntArray.get(i4)) {
                FlexboxHelper flexboxHelper3 = this.mFlexboxHelper;
                SparseIntArray sparseIntArray3 = this.mOrderCache;
                int flexItemCount3 = flexboxHelper3.mFlexContainer.getFlexItemCount();
                this.mReorderedIndices = FlexboxHelper.sortOrdersIntoReorderedIndices(flexItemCount3, flexboxHelper3.createOrders(flexItemCount3), sparseIntArray3);
                break;
            }
        }
        int i5 = this.mFlexDirection;
        if (i5 == 0 || i5 == 1) {
            measureHorizontal(i2, i3);
        } else {
            if (i5 != 2 && i5 != 3) {
                throw new IllegalStateException("Invalid value for the flex direction is set: " + this.mFlexDirection);
            }
            measureVertical(i2, i3);
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexItemAdded(View view, int i2, int i3, FlexLine flexLine) {
        if (hasDividerBeforeChildAtAlongMainAxis(i2, i3)) {
            if (isMainAxisDirectionHorizontal()) {
                int i4 = flexLine.mMainSize;
                int i5 = this.mDividerVerticalWidth;
                flexLine.mMainSize = i4 + i5;
                flexLine.mDividerLengthInMainSize += i5;
                return;
            }
            int i6 = flexLine.mMainSize;
            int i7 = this.mDividerHorizontalHeight;
            flexLine.mMainSize = i6 + i7;
            flexLine.mDividerLengthInMainSize += i7;
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexLineAdded(FlexLine flexLine) {
        if (isMainAxisDirectionHorizontal()) {
            if ((this.mShowDividerVertical & 4) > 0) {
                int i2 = flexLine.mMainSize;
                int i3 = this.mDividerVerticalWidth;
                flexLine.mMainSize = i2 + i3;
                flexLine.mDividerLengthInMainSize += i3;
                return;
            }
            return;
        }
        if ((this.mShowDividerHorizontal & 4) > 0) {
            int i4 = flexLine.mMainSize;
            int i5 = this.mDividerHorizontalHeight;
            flexLine.mMainSize = i4 + i5;
            flexLine.mDividerLengthInMainSize += i5;
        }
    }

    public void setAlignContent(int i2) {
        if (this.mAlignContent != i2) {
            this.mAlignContent = i2;
            requestLayout();
        }
    }

    public void setAlignItems(int i2) {
        if (this.mAlignItems != i2) {
            this.mAlignItems = i2;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable == this.mDividerDrawableHorizontal) {
            return;
        }
        this.mDividerDrawableHorizontal = drawable;
        if (drawable != null) {
            this.mDividerHorizontalHeight = drawable.getIntrinsicHeight();
        } else {
            this.mDividerHorizontalHeight = 0;
        }
        setWillNotDrawFlag();
        requestLayout();
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable == this.mDividerDrawableVertical) {
            return;
        }
        this.mDividerDrawableVertical = drawable;
        if (drawable != null) {
            this.mDividerVerticalWidth = drawable.getIntrinsicWidth();
        } else {
            this.mDividerVerticalWidth = 0;
        }
        setWillNotDrawFlag();
        requestLayout();
    }

    public void setFlexDirection(int i2) {
        if (this.mFlexDirection != i2) {
            this.mFlexDirection = i2;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexLines(List<FlexLine> list) {
        this.mFlexLines = list;
    }

    public void setFlexWrap(int i2) {
        if (this.mFlexWrap != i2) {
            this.mFlexWrap = i2;
            requestLayout();
        }
    }

    public void setJustifyContent(int i2) {
        if (this.mJustifyContent != i2) {
            this.mJustifyContent = i2;
            requestLayout();
        }
    }

    public void setMaxLine(int i2) {
        if (this.mMaxLine != i2) {
            this.mMaxLine = i2;
            requestLayout();
        }
    }

    public void setShowDivider(int i2) {
        setShowDividerVertical(i2);
        setShowDividerHorizontal(i2);
    }

    public void setShowDividerHorizontal(int i2) {
        if (i2 != this.mShowDividerHorizontal) {
            this.mShowDividerHorizontal = i2;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i2) {
        if (i2 != this.mShowDividerVertical) {
            this.mShowDividerVertical = i2;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void updateViewCache(int i2, View view) {
    }
}
