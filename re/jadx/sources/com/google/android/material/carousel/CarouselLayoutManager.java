package com.google.android.material.carousel;

import a.V$$ExternalSyntheticOutline0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.graphics.ColorUtils;
import androidx.core.math.MathUtils;
import androidx.core.util.Preconditions;
import androidx.recyclerview.R;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
import com.google.android.material.animation.AnimationUtils;
import com.kizitonwose.calendar.view.WeekCalendarView$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import qrcode.color.Colors;

/* JADX INFO: loaded from: classes12.dex */
public class CarouselLayoutManager extends RecyclerView.LayoutManager implements Carousel, RecyclerView.SmoothScroller.ScrollVectorProvider {
    public static final int ALIGNMENT_CENTER = 1;
    public static final int ALIGNMENT_START = 0;
    public static final int HORIZONTAL = 0;
    private static final String TAG = "CarouselLayoutManager";
    public static final int VERTICAL = 1;
    public final int carouselAlignment;

    @NonNull
    public final MultiBrowseCarouselStrategy carouselStrategy;
    public int currentEstimatedPosition;
    public int currentFillStartPosition;

    @Nullable
    public KeylineState currentKeylineState;
    public final DebugItemDecoration debugItemDecoration;

    @Nullable
    public KeylineStateList keylineStateList;

    @Nullable
    public HashMap keylineStatePositionMap;
    public int lastItemCount;

    @VisibleForTesting
    public int maxScroll;

    @VisibleForTesting
    public int minScroll;
    public CarouselOrientationHelper orientationHelper;
    public final View.OnLayoutChangeListener recyclerViewSizeChangeListener;

    @VisibleForTesting
    public int scrollOffset;

    public static class DebugItemDecoration extends RecyclerView.ItemDecoration {
        public List<KeylineState.Keyline> keylines;
        public final Paint linePaint;

        public DebugItemDecoration() {
            Paint paint = new Paint();
            this.linePaint = paint;
            this.keylines = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            Canvas canvas2;
            super.onDrawOver(canvas, recyclerView, state);
            float dimension = recyclerView.getResources().getDimension(R$dimen.m3_carousel_debug_keyline_width);
            Paint paint = this.linePaint;
            paint.setStrokeWidth(dimension);
            for (KeylineState.Keyline keyline : this.keylines) {
                paint.setColor(ColorUtils.blendARGB(-65281, Colors.BLUE, keyline.mask));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).isHorizontal()) {
                    canvas2 = canvas;
                    canvas2.drawLine(keyline.locOffset, CarouselLayoutManager.access$100((CarouselLayoutManager) recyclerView.getLayoutManager()), keyline.locOffset, CarouselLayoutManager.access$200((CarouselLayoutManager) recyclerView.getLayoutManager()), paint);
                } else {
                    canvas2 = canvas;
                    canvas2.drawLine(CarouselLayoutManager.access$300((CarouselLayoutManager) recyclerView.getLayoutManager()), keyline.locOffset, CarouselLayoutManager.access$400((CarouselLayoutManager) recyclerView.getLayoutManager()), keyline.locOffset, paint);
                }
                canvas = canvas2;
            }
        }
    }

    public static class KeylineRange {
        public final KeylineState.Keyline leftOrTop;
        public final KeylineState.Keyline rightOrBottom;

        public KeylineRange(KeylineState.Keyline keyline, KeylineState.Keyline keyline2) {
            Preconditions.checkArgument(keyline.loc <= keyline2.loc);
            this.leftOrTop = keyline;
            this.rightOrBottom = keyline2;
        }
    }

    public CarouselLayoutManager() {
        MultiBrowseCarouselStrategy multiBrowseCarouselStrategy = new MultiBrowseCarouselStrategy();
        this.debugItemDecoration = new DebugItemDecoration();
        this.currentFillStartPosition = 0;
        this.recyclerViewSizeChangeListener = new View.OnLayoutChangeListener() { // from class: com.google.android.material.carousel.CarouselLayoutManager$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                if (i4 - i2 == i8 - i6 && i5 - i3 == i9 - i7) {
                    return;
                }
                view.post(new WeekCalendarView$$ExternalSyntheticLambda0(this.f$0, 2));
            }
        };
        this.currentEstimatedPosition = -1;
        this.carouselAlignment = 0;
        this.carouselStrategy = multiBrowseCarouselStrategy;
        refreshKeylineState();
        setOrientation(0);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        this.debugItemDecoration = new DebugItemDecoration();
        this.currentFillStartPosition = 0;
        this.recyclerViewSizeChangeListener = new View.OnLayoutChangeListener() { // from class: com.google.android.material.carousel.CarouselLayoutManager$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                if (i6 - i4 == i10 - i8 && i7 - i5 == i11 - i9) {
                    return;
                }
                view.post(new WeekCalendarView$$ExternalSyntheticLambda0(this.f$0, 2));
            }
        };
        this.currentEstimatedPosition = -1;
        this.carouselAlignment = 0;
        this.carouselStrategy = new MultiBrowseCarouselStrategy();
        refreshKeylineState();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Carousel);
            this.carouselAlignment = typedArrayObtainStyledAttributes.getInt(R$styleable.Carousel_carousel_alignment, 0);
            refreshKeylineState();
            setOrientation(typedArrayObtainStyledAttributes.getInt(R.styleable.RecyclerView_android_orientation, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int access$100(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.orientationHelper.getParentTop();
    }

    public static int access$200(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.orientationHelper.getParentBottom();
    }

    public static int access$300(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.orientationHelper.getParentLeft();
    }

    public static int access$400(CarouselLayoutManager carouselLayoutManager) {
        return carouselLayoutManager.orientationHelper.getParentRight();
    }

    private static int calculateShouldScrollBy(int i2, int i3, int i4, int i5) {
        int i6 = i3 + i2;
        if (i6 < i4) {
            return i4 - i3;
        }
        return i6 > i5 ? i5 - i3 : i2;
    }

    private static KeylineRange getSurroundingKeylineRange(List<KeylineState.Keyline> list, float f2, boolean z2) {
        float f3 = Float.MAX_VALUE;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        float f4 = -3.4028235E38f;
        float f5 = Float.MAX_VALUE;
        float f6 = Float.MAX_VALUE;
        for (int i6 = 0; i6 < list.size(); i6++) {
            KeylineState.Keyline keyline = list.get(i6);
            float f7 = z2 ? keyline.locOffset : keyline.loc;
            float fAbs = Math.abs(f7 - f2);
            if (f7 <= f2 && fAbs <= f3) {
                i2 = i6;
                f3 = fAbs;
            }
            if (f7 > f2 && fAbs <= f5) {
                i4 = i6;
                f5 = fAbs;
            }
            if (f7 <= f6) {
                i3 = i6;
                f6 = f7;
            }
            if (f7 > f4) {
                i5 = i6;
                f4 = f7;
            }
        }
        if (i2 == -1) {
            i2 = i3;
        }
        if (i4 == -1) {
            i4 = i5;
        }
        return new KeylineRange(list.get(i2), list.get(i4));
    }

    public final float addEnd(float f2, float f3) {
        return isLayoutRtl() ? f2 - f3 : f2 + f3;
    }

    public final void addViewAtPosition(@NonNull RecyclerView.Recycler recycler, int i2, int i3) {
        if (i2 < 0 || i2 >= getItemCount()) {
            return;
        }
        float fCalculateChildStartForFill = calculateChildStartForFill(i2);
        View viewForPosition = recycler.getViewForPosition(i2);
        measureChildWithMargins(viewForPosition, 0, 0);
        float fAddEnd = addEnd(fCalculateChildStartForFill, this.currentKeylineState.itemSize / 2.0f);
        KeylineRange surroundingKeylineRange = getSurroundingKeylineRange(this.currentKeylineState.keylines, fAddEnd, false);
        float fCalculateChildOffsetCenterForLocation = calculateChildOffsetCenterForLocation(fAddEnd, surroundingKeylineRange);
        float f2 = this.currentKeylineState.itemSize / 2.0f;
        addView(viewForPosition, i3);
        measureChildWithMargins(viewForPosition, 0, 0);
        this.orientationHelper.layoutDecoratedWithMargins(viewForPosition, (int) (fCalculateChildOffsetCenterForLocation - f2), (int) (fCalculateChildOffsetCenterForLocation + f2));
        updateChildMaskForLocation(viewForPosition, fAddEnd, surroundingKeylineRange);
    }

    public final void addViewsEnd(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        float fCalculateChildStartForFill = calculateChildStartForFill(i2);
        while (i2 < state.getItemCount()) {
            float fAddEnd = addEnd(fCalculateChildStartForFill, this.currentKeylineState.itemSize / 2.0f);
            KeylineRange surroundingKeylineRange = getSurroundingKeylineRange(this.currentKeylineState.keylines, fAddEnd, false);
            float fCalculateChildOffsetCenterForLocation = calculateChildOffsetCenterForLocation(fAddEnd, surroundingKeylineRange);
            if (isLocOffsetOutOfFillBoundsEnd(fCalculateChildOffsetCenterForLocation, surroundingKeylineRange)) {
                return;
            }
            fCalculateChildStartForFill = addEnd(fCalculateChildStartForFill, this.currentKeylineState.itemSize);
            if (!isLocOffsetOutOfFillBoundsStart(fCalculateChildOffsetCenterForLocation, surroundingKeylineRange)) {
                View viewForPosition = recycler.getViewForPosition(i2);
                float f2 = this.currentKeylineState.itemSize / 2.0f;
                addView(viewForPosition, -1);
                measureChildWithMargins(viewForPosition, 0, 0);
                this.orientationHelper.layoutDecoratedWithMargins(viewForPosition, (int) (fCalculateChildOffsetCenterForLocation - f2), (int) (fCalculateChildOffsetCenterForLocation + f2));
                updateChildMaskForLocation(viewForPosition, fAddEnd, surroundingKeylineRange);
            }
            i2++;
        }
    }

    public final void addViewsStart(RecyclerView.Recycler recycler, int i2) {
        float fCalculateChildStartForFill = calculateChildStartForFill(i2);
        while (i2 >= 0) {
            float fAddEnd = addEnd(fCalculateChildStartForFill, this.currentKeylineState.itemSize / 2.0f);
            KeylineRange surroundingKeylineRange = getSurroundingKeylineRange(this.currentKeylineState.keylines, fAddEnd, false);
            float fCalculateChildOffsetCenterForLocation = calculateChildOffsetCenterForLocation(fAddEnd, surroundingKeylineRange);
            if (isLocOffsetOutOfFillBoundsStart(fCalculateChildOffsetCenterForLocation, surroundingKeylineRange)) {
                return;
            }
            float f2 = this.currentKeylineState.itemSize;
            fCalculateChildStartForFill = isLayoutRtl() ? fCalculateChildStartForFill + f2 : fCalculateChildStartForFill - f2;
            if (!isLocOffsetOutOfFillBoundsEnd(fCalculateChildOffsetCenterForLocation, surroundingKeylineRange)) {
                View viewForPosition = recycler.getViewForPosition(i2);
                float f3 = this.currentKeylineState.itemSize / 2.0f;
                addView(viewForPosition, 0);
                measureChildWithMargins(viewForPosition, 0, 0);
                this.orientationHelper.layoutDecoratedWithMargins(viewForPosition, (int) (fCalculateChildOffsetCenterForLocation - f3), (int) (fCalculateChildOffsetCenterForLocation + f3));
                updateChildMaskForLocation(viewForPosition, fAddEnd, surroundingKeylineRange);
            }
            i2--;
        }
    }

    public final float calculateChildOffsetCenterForLocation(float f2, KeylineRange keylineRange) {
        KeylineState.Keyline keyline = keylineRange.leftOrTop;
        float f3 = keyline.locOffset;
        KeylineState.Keyline keyline2 = keylineRange.rightOrBottom;
        float fLerp = AnimationUtils.lerp(f3, keyline2.locOffset, keyline.loc, keyline2.loc, f2);
        if (keyline2 != this.currentKeylineState.getFirstKeyline() && keylineRange.leftOrTop != this.currentKeylineState.getLastKeyline()) {
            return fLerp;
        }
        return V$$ExternalSyntheticOutline0.m(1.0f, keyline2.mask, f2 - keyline2.loc, fLerp);
    }

    public final float calculateChildStartForFill(int i2) {
        return addEnd(this.orientationHelper.getParentStart() - this.scrollOffset, this.currentKeylineState.itemSize * i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollHorizontally() {
        return isHorizontal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        return !isHorizontal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollExtent(@NonNull RecyclerView.State state) {
        if (getChildCount() == 0 || this.keylineStateList == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getWidth() * (this.keylineStateList.defaultState.itemSize / computeHorizontalScrollRange(state)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollOffset(@NonNull RecyclerView.State state) {
        return this.scrollOffset;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeHorizontalScrollRange(@NonNull RecyclerView.State state) {
        return this.maxScroll - this.minScroll;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller.ScrollVectorProvider
    @Nullable
    public final PointF computeScrollVectorForPosition(int i2) {
        if (this.keylineStateList == null) {
            return null;
        }
        int scrollOffsetForPosition = getScrollOffsetForPosition(getKeylineStateForPosition(i2), i2) - this.scrollOffset;
        return isHorizontal() ? new PointF(scrollOffsetForPosition, 0.0f) : new PointF(0.0f, scrollOffsetForPosition);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(@NonNull RecyclerView.State state) {
        if (getChildCount() == 0 || this.keylineStateList == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getHeight() * (this.keylineStateList.defaultState.itemSize / computeVerticalScrollRange(state)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollOffset(@NonNull RecyclerView.State state) {
        return this.scrollOffset;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollRange(@NonNull RecyclerView.State state) {
        return this.maxScroll - this.minScroll;
    }

    public final void fill(RecyclerView.Recycler recycler, RecyclerView.State state) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            Rect rect = new Rect();
            super.getDecoratedBoundsWithMargins(childAt, rect);
            float fCenterX = isHorizontal() ? rect.centerX() : rect.centerY();
            if (!isLocOffsetOutOfFillBoundsStart(fCenterX, getSurroundingKeylineRange(this.currentKeylineState.keylines, fCenterX, true))) {
                break;
            } else {
                removeAndRecycleView(childAt, recycler);
            }
        }
        while (getChildCount() - 1 >= 0) {
            View childAt2 = getChildAt(getChildCount() - 1);
            Rect rect2 = new Rect();
            super.getDecoratedBoundsWithMargins(childAt2, rect2);
            float fCenterX2 = isHorizontal() ? rect2.centerX() : rect2.centerY();
            if (!isLocOffsetOutOfFillBoundsEnd(fCenterX2, getSurroundingKeylineRange(this.currentKeylineState.keylines, fCenterX2, true))) {
                break;
            } else {
                removeAndRecycleView(childAt2, recycler);
            }
        }
        if (getChildCount() == 0) {
            addViewsStart(recycler, this.currentFillStartPosition - 1);
            addViewsEnd(this.currentFillStartPosition, recycler, state);
        } else {
            int position = getPosition(getChildAt(0));
            int position2 = getPosition(getChildAt(getChildCount() - 1));
            addViewsStart(recycler, position - 1);
            addViewsEnd(position2 + 1, recycler, state);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new RecyclerView.LayoutParams(-2, -2);
    }

    public final int getContainerSize() {
        return isHorizontal() ? getWidth() : getHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void getDecoratedBoundsWithMargins(@NonNull View view, @NonNull Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float fCenterY = rect.centerY();
        if (isHorizontal()) {
            fCenterY = rect.centerX();
        }
        KeylineRange surroundingKeylineRange = getSurroundingKeylineRange(this.currentKeylineState.keylines, fCenterY, true);
        KeylineState.Keyline keyline = surroundingKeylineRange.leftOrTop;
        float f2 = keyline.maskedItemSize;
        KeylineState.Keyline keyline2 = surroundingKeylineRange.rightOrBottom;
        float fLerp = AnimationUtils.lerp(f2, keyline2.maskedItemSize, keyline.locOffset, keyline2.locOffset, fCenterY);
        float fWidth = isHorizontal() ? (rect.width() - fLerp) / 2.0f : 0.0f;
        float fHeight = isHorizontal() ? 0.0f : (rect.height() - fLerp) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    public final KeylineState getKeylineStateForPosition(int i2) {
        KeylineState keylineState;
        HashMap map = this.keylineStatePositionMap;
        return (map == null || (keylineState = (KeylineState) map.get(Integer.valueOf(MathUtils.clamp(i2, 0, Math.max(0, getItemCount() + (-1)))))) == null) ? this.keylineStateList.defaultState : keylineState;
    }

    public final int getScrollOffsetForPosition(KeylineState keylineState, int i2) {
        if (!isLayoutRtl()) {
            return (int) ((keylineState.itemSize / 2.0f) + ((i2 * keylineState.itemSize) - keylineState.getFirstFocalKeyline().loc));
        }
        float containerSize = getContainerSize() - keylineState.getLastFocalKeyline().loc;
        float f2 = keylineState.itemSize;
        return (int) ((containerSize - (i2 * f2)) - (f2 / 2.0f));
    }

    public final int getSmallestScrollOffsetToFocalKeyline(@NonNull KeylineState keylineState, int i2) {
        int i3 = Integer.MAX_VALUE;
        for (KeylineState.Keyline keyline : keylineState.keylines.subList(keylineState.firstFocalKeylineIndex, keylineState.lastFocalKeylineIndex + 1)) {
            float f2 = keylineState.itemSize;
            float f3 = (f2 / 2.0f) + (i2 * f2);
            int containerSize = (isLayoutRtl() ? (int) ((getContainerSize() - keyline.loc) - f3) : (int) (f3 - keyline.loc)) - this.scrollOffset;
            if (Math.abs(i3) > Math.abs(containerSize)) {
                i3 = containerSize;
            }
        }
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean isAutoMeasureEnabled() {
        return true;
    }

    public final boolean isHorizontal() {
        return this.orientationHelper.orientation == 0;
    }

    public final boolean isLayoutRtl() {
        return isHorizontal() && getLayoutDirection() == 1;
    }

    public final boolean isLocOffsetOutOfFillBoundsEnd(float f2, KeylineRange keylineRange) {
        KeylineState.Keyline keyline = keylineRange.leftOrTop;
        float f3 = keyline.maskedItemSize;
        KeylineState.Keyline keyline2 = keylineRange.rightOrBottom;
        float fLerp = AnimationUtils.lerp(f3, keyline2.maskedItemSize, keyline.locOffset, keyline2.locOffset, f2) / 2.0f;
        float f4 = isLayoutRtl() ? f2 + fLerp : f2 - fLerp;
        if (isLayoutRtl()) {
            return f4 < 0.0f;
        }
        return f4 > ((float) getContainerSize());
    }

    public final boolean isLocOffsetOutOfFillBoundsStart(float f2, KeylineRange keylineRange) {
        KeylineState.Keyline keyline = keylineRange.leftOrTop;
        float f3 = keyline.maskedItemSize;
        KeylineState.Keyline keyline2 = keylineRange.rightOrBottom;
        float fAddEnd = addEnd(f2, AnimationUtils.lerp(f3, keyline2.maskedItemSize, keyline.locOffset, keyline2.locOffset, f2) / 2.0f);
        if (isLayoutRtl()) {
            return fAddEnd > ((float) getContainerSize());
        }
        return fAddEnd < 0.0f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void measureChildWithMargins(@NonNull View view, int i2, int i3) {
        if (!(view instanceof Maskable)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        int i4 = rect.left + rect.right + i2;
        int i5 = rect.top + rect.bottom + i3;
        KeylineStateList keylineStateList = this.keylineStateList;
        view.measure(RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i4, (int) ((keylineStateList == null || this.orientationHelper.orientation != 0) ? ((ViewGroup.MarginLayoutParams) layoutParams).width : keylineStateList.defaultState.itemSize), isHorizontal()), RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i5, (int) ((keylineStateList == null || this.orientationHelper.orientation != 1) ? ((ViewGroup.MarginLayoutParams) layoutParams).height : keylineStateList.defaultState.itemSize), canScrollVertically()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        Context context = recyclerView.getContext();
        MultiBrowseCarouselStrategy multiBrowseCarouselStrategy = this.carouselStrategy;
        float smallSizeMin = multiBrowseCarouselStrategy.smallSizeMin;
        if (smallSizeMin <= 0.0f) {
            smallSizeMin = CarouselStrategyHelper.getSmallSizeMin(context);
        }
        multiBrowseCarouselStrategy.smallSizeMin = smallSizeMin;
        float smallSizeMax = multiBrowseCarouselStrategy.smallSizeMax;
        if (smallSizeMax <= 0.0f) {
            smallSizeMax = CarouselStrategyHelper.getSmallSizeMax(context);
        }
        multiBrowseCarouselStrategy.smallSizeMax = smallSizeMax;
        refreshKeylineState();
        recyclerView.addOnLayoutChangeListener(this.recyclerViewSizeChangeListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        recyclerView.removeOnLayoutChangeListener(this.recyclerViewSizeChangeListener);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0025  */
    /* JADX WARN: Code duplicated, block: B:19:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x0033  */
    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    @Nullable
    public final View onFocusSearchFailed(@NonNull View view, int i2, @NonNull RecyclerView.Recycler recycler, @NonNull RecyclerView.State state) {
        byte b2;
        if (getChildCount() == 0) {
            return null;
        }
        int i3 = this.orientationHelper.orientation;
        if (i2 == 1) {
            b2 = -1;
        } else if (i2 == 2) {
            b2 = 1;
        } else if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 == 130 && i3 == 1) {
                        b2 = 1;
                    } else {
                        b2 = -2147483648;
                    }
                } else if (i3 != 0) {
                    b2 = -2147483648;
                } else if (isLayoutRtl()) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
            } else if (i3 == 1) {
                b2 = -1;
            } else {
                b2 = -2147483648;
            }
        } else if (i3 != 0) {
            b2 = -2147483648;
        } else if (isLayoutRtl()) {
            b2 = 1;
        } else {
            b2 = -1;
        }
        if (b2 == -2147483648) {
            return null;
        }
        if (b2 == -1) {
            if (getPosition(view) == 0) {
                return null;
            }
            addViewAtPosition(recycler, getPosition(getChildAt(0)) - 1, 0);
            return getChildAt(isLayoutRtl() ? getChildCount() - 1 : 0);
        }
        if (getPosition(view) == getItemCount() - 1) {
            return null;
        }
        addViewAtPosition(recycler, getPosition(getChildAt(getChildCount() - 1)) + 1, -1);
        return getChildAt(isLayoutRtl() ? 0 : getChildCount() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsAdded(@NonNull RecyclerView recyclerView, int i2, int i3) {
        super.onItemsAdded(recyclerView, i2, i3);
        updateItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsChanged(@NonNull RecyclerView recyclerView) {
        super.onItemsChanged(recyclerView);
        updateItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onItemsRemoved(@NonNull RecyclerView recyclerView, int i2, int i3) {
        super.onItemsRemoved(recyclerView, i2, i3);
        updateItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (state.getItemCount() <= 0 || getContainerSize() <= 0.0f) {
            removeAndRecycleAllViews(recycler);
            this.currentFillStartPosition = 0;
            return;
        }
        boolean zIsLayoutRtl = isLayoutRtl();
        KeylineStateList keylineStateList = this.keylineStateList;
        int i2 = 1;
        boolean z2 = keylineStateList == null;
        if (z2 || keylineStateList.defaultState.carouselSize != getContainerSize()) {
            recalculateKeylineStateList(recycler);
        }
        KeylineStateList keylineStateList2 = this.keylineStateList;
        boolean zIsLayoutRtl2 = isLayoutRtl();
        KeylineState endState = zIsLayoutRtl2 ? keylineStateList2.getEndState() : keylineStateList2.getStartState();
        float f2 = (zIsLayoutRtl2 ? endState.getLastFocalKeyline() : endState.getFirstFocalKeyline()).loc;
        float f3 = endState.itemSize / 2.0f;
        int parentStart = (int) (this.orientationHelper.getParentStart() - (isLayoutRtl() ? f2 + f3 : f2 - f3));
        KeylineStateList keylineStateList3 = this.keylineStateList;
        boolean zIsLayoutRtl3 = isLayoutRtl();
        KeylineState startState = zIsLayoutRtl3 ? keylineStateList3.getStartState() : keylineStateList3.getEndState();
        KeylineState.Keyline firstFocalKeyline = zIsLayoutRtl3 ? startState.getFirstFocalKeyline() : startState.getLastFocalKeyline();
        int itemCount = (int) ((((zIsLayoutRtl3 ? -1 : 1) * firstFocalKeyline.maskedItemSize) / 2.0f) + ((((state.getItemCount() - 1) * startState.itemSize) * (zIsLayoutRtl3 ? -1.0f : 1.0f)) - (firstFocalKeyline.loc - this.orientationHelper.getParentStart())));
        int iMin = zIsLayoutRtl3 ? Math.min(0, itemCount) : Math.max(0, itemCount);
        this.minScroll = zIsLayoutRtl ? iMin : parentStart;
        if (zIsLayoutRtl) {
            iMin = parentStart;
        }
        this.maxScroll = iMin;
        if (z2) {
            this.scrollOffset = parentStart;
            KeylineStateList keylineStateList4 = this.keylineStateList;
            int itemCount2 = getItemCount();
            int i3 = this.minScroll;
            int i4 = this.maxScroll;
            boolean zIsLayoutRtl4 = isLayoutRtl();
            List<KeylineState> list = keylineStateList4.startStateSteps;
            List<KeylineState> list2 = keylineStateList4.endStateSteps;
            float f4 = keylineStateList4.defaultState.itemSize;
            HashMap map = new HashMap();
            int i5 = 0;
            int i6 = 0;
            while (i5 < itemCount2) {
                int i7 = zIsLayoutRtl4 ? (itemCount2 - i5) - i2 : i5;
                int i8 = i2;
                if (i7 * f4 * (zIsLayoutRtl4 ? -1 : i8) > i4 - keylineStateList4.endShiftRange || i5 >= itemCount2 - list2.size()) {
                    map.put(Integer.valueOf(i7), list2.get(MathUtils.clamp(i6, 0, list2.size() - 1)));
                    i6++;
                }
                i5++;
                i2 = i8;
            }
            int i9 = i2;
            int i10 = 0;
            for (int i11 = itemCount2 - 1; i11 >= 0; i11--) {
                int i12 = zIsLayoutRtl4 ? (itemCount2 - i11) - 1 : i11;
                if (i12 * f4 * (zIsLayoutRtl4 ? -1 : i9) < i3 + keylineStateList4.startShiftRange || i11 < list.size()) {
                    map.put(Integer.valueOf(i12), list.get(MathUtils.clamp(i10, 0, list.size() - 1)));
                    i10++;
                }
            }
            this.keylineStatePositionMap = map;
            int i13 = this.currentEstimatedPosition;
            if (i13 != -1) {
                this.scrollOffset = getScrollOffsetForPosition(getKeylineStateForPosition(i13), i13);
            }
        }
        int i14 = this.scrollOffset;
        this.scrollOffset = i14 + calculateShouldScrollBy(0, i14, this.minScroll, this.maxScroll);
        this.currentFillStartPosition = MathUtils.clamp(this.currentFillStartPosition, 0, state.getItemCount());
        updateCurrentKeylineStateForScrollOffset(this.keylineStateList);
        detachAndScrapAttachedViews(recycler);
        fill(recycler, state);
        this.lastItemCount = getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        if (getChildCount() == 0) {
            this.currentFillStartPosition = 0;
        } else {
            this.currentFillStartPosition = getPosition(getChildAt(0));
        }
    }

    public final void recalculateKeylineStateList(RecyclerView.Recycler recycler) {
        int i2;
        int paddingTop;
        int i3;
        int i4;
        int paddingBottom = 0;
        View viewForPosition = recycler.getViewForPosition(0);
        measureChildWithMargins(viewForPosition, 0, 0);
        KeylineState keylineStateOnFirstChildMeasuredWithMargins = this.carouselStrategy.onFirstChildMeasuredWithMargins(this, viewForPosition);
        if (isLayoutRtl()) {
            keylineStateOnFirstChildMeasuredWithMargins = KeylineState.reverse(keylineStateOnFirstChildMeasuredWithMargins, getContainerSize());
        }
        KeylineState keylineState = keylineStateOnFirstChildMeasuredWithMargins;
        if (getChildCount() > 0) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) getChildAt(0).getLayoutParams();
            if (this.orientationHelper.orientation == 0) {
                i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
                i4 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            } else {
                i3 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
                i4 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            }
            i2 = i3 + i4;
        } else {
            i2 = 0;
        }
        float f2 = i2;
        if (getClipToPadding()) {
            paddingTop = 0;
        } else {
            paddingTop = this.orientationHelper.orientation == 1 ? getPaddingTop() : getPaddingLeft();
        }
        float f3 = paddingTop;
        if (!getClipToPadding()) {
            paddingBottom = this.orientationHelper.orientation == 1 ? getPaddingBottom() : getPaddingRight();
        }
        this.carouselStrategy.getClass();
        this.keylineStateList = KeylineStateList.from(this, keylineState, f2, f3, paddingBottom, CarouselStrategy.StrategyType.CONTAINED);
    }

    public final void refreshKeylineState() {
        this.keylineStateList = null;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean requestChildRectangleOnScreen(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z2, boolean z3) {
        if (this.keylineStateList == null) {
            return false;
        }
        int smallestScrollOffsetToFocalKeyline = getSmallestScrollOffsetToFocalKeyline(getKeylineStateForPosition(getPosition(view)), getPosition(view));
        if (smallestScrollOffsetToFocalKeyline == 0) {
            return false;
        }
        int smallestScrollOffsetToFocalKeyline2 = getSmallestScrollOffsetToFocalKeyline(this.keylineStateList.getShiftedState(this.scrollOffset + calculateShouldScrollBy(smallestScrollOffsetToFocalKeyline, this.scrollOffset, this.minScroll, this.maxScroll), this.minScroll, this.maxScroll), getPosition(view));
        if (isHorizontal()) {
            recyclerView.scrollBy(smallestScrollOffsetToFocalKeyline2, 0);
            return true;
        }
        recyclerView.scrollBy(0, smallestScrollOffsetToFocalKeyline2);
        return true;
    }

    public final int scrollBy$1(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() != 0 && i2 != 0) {
            if (this.keylineStateList == null) {
                recalculateKeylineStateList(recycler);
            }
            int itemCount = getItemCount();
            KeylineStateList keylineStateList = this.keylineStateList;
            if (itemCount > (isLayoutRtl() ? keylineStateList.getEndState() : keylineStateList.getStartState()).totalVisibleFocalItems) {
                int iCalculateShouldScrollBy = calculateShouldScrollBy(i2, this.scrollOffset, this.minScroll, this.maxScroll);
                this.scrollOffset += iCalculateShouldScrollBy;
                updateCurrentKeylineStateForScrollOffset(this.keylineStateList);
                float f2 = this.currentKeylineState.itemSize / 2.0f;
                float fCalculateChildStartForFill = calculateChildStartForFill(getPosition(getChildAt(0)));
                Rect rect = new Rect();
                float f3 = isLayoutRtl() ? this.currentKeylineState.getLastFocalKeyline().locOffset : this.currentKeylineState.getFirstFocalKeyline().locOffset;
                float f4 = Float.MAX_VALUE;
                for (int i3 = 0; i3 < getChildCount(); i3++) {
                    View childAt = getChildAt(i3);
                    float fAddEnd = addEnd(fCalculateChildStartForFill, f2);
                    KeylineRange surroundingKeylineRange = getSurroundingKeylineRange(this.currentKeylineState.keylines, fAddEnd, false);
                    float fCalculateChildOffsetCenterForLocation = calculateChildOffsetCenterForLocation(fAddEnd, surroundingKeylineRange);
                    super.getDecoratedBoundsWithMargins(childAt, rect);
                    updateChildMaskForLocation(childAt, fAddEnd, surroundingKeylineRange);
                    this.orientationHelper.offsetChild(childAt, rect, f2, fCalculateChildOffsetCenterForLocation);
                    float fAbs = Math.abs(f3 - fCalculateChildOffsetCenterForLocation);
                    if (fAbs < f4) {
                        this.currentEstimatedPosition = getPosition(childAt);
                        f4 = fAbs;
                    }
                    fCalculateChildStartForFill = addEnd(fCalculateChildStartForFill, this.currentKeylineState.itemSize);
                }
                fill(recycler, state);
                return iCalculateShouldScrollBy;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollHorizontallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (isHorizontal()) {
            return scrollBy$1(i2, recycler, state);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i2) {
        this.currentEstimatedPosition = i2;
        if (this.keylineStateList == null) {
            return;
        }
        this.scrollOffset = getScrollOffsetForPosition(getKeylineStateForPosition(i2), i2);
        this.currentFillStartPosition = MathUtils.clamp(i2, 0, Math.max(0, getItemCount() - 1));
        updateCurrentKeylineStateForScrollOffset(this.keylineStateList);
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int scrollVerticallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (canScrollVertically()) {
            return scrollBy$1(i2, recycler, state);
        }
        return 0;
    }

    public final void setOrientation(int i2) {
        if (i2 != 0 && i2 != 1) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "invalid orientation:"));
        }
        assertNotInLayoutOrScroll(null);
        CarouselOrientationHelper carouselOrientationHelper = this.orientationHelper;
        if (carouselOrientationHelper == null || i2 != carouselOrientationHelper.orientation) {
            this.orientationHelper = CarouselOrientationHelper.createOrientationHelper(this, i2);
            refreshKeylineState();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i2) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext()) { // from class: com.google.android.material.carousel.CarouselLayoutManager.1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDxToMakeVisible(View view, int i3) {
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                if (carouselLayoutManager.keylineStateList == null || !carouselLayoutManager.isHorizontal()) {
                    return 0;
                }
                int position = carouselLayoutManager.getPosition(view);
                return (int) (carouselLayoutManager.scrollOffset - carouselLayoutManager.getScrollOffsetForPosition(carouselLayoutManager.getKeylineStateForPosition(position), position));
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateDyToMakeVisible(View view, int i3) {
                CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
                if (carouselLayoutManager.keylineStateList == null || carouselLayoutManager.isHorizontal()) {
                    return 0;
                }
                int position = carouselLayoutManager.getPosition(view);
                return (int) (carouselLayoutManager.scrollOffset - carouselLayoutManager.getScrollOffsetForPosition(carouselLayoutManager.getKeylineStateForPosition(position), position));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            @Nullable
            public final PointF computeScrollVectorForPosition(int i3) {
                return CarouselLayoutManager.this.computeScrollVectorForPosition(i3);
            }
        };
        linearSmoothScroller.setTargetPosition(i2);
        startSmoothScroll(linearSmoothScroller);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateChildMaskForLocation(View view, float f2, KeylineRange keylineRange) {
        if (view instanceof Maskable) {
            KeylineState.Keyline keyline = keylineRange.leftOrTop;
            float f3 = keyline.mask;
            KeylineState.Keyline keyline2 = keylineRange.rightOrBottom;
            float fLerp = AnimationUtils.lerp(f3, keyline2.mask, keyline.loc, keyline2.loc, f2);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF maskRect = this.orientationHelper.getMaskRect(height, width, AnimationUtils.lerp(0.0f, height / 2.0f, 0.0f, 1.0f, fLerp), AnimationUtils.lerp(0.0f, width / 2.0f, 0.0f, 1.0f, fLerp));
            float fCalculateChildOffsetCenterForLocation = calculateChildOffsetCenterForLocation(f2, keylineRange);
            RectF rectF = new RectF(fCalculateChildOffsetCenterForLocation - (maskRect.width() / 2.0f), fCalculateChildOffsetCenterForLocation - (maskRect.height() / 2.0f), (maskRect.width() / 2.0f) + fCalculateChildOffsetCenterForLocation, (maskRect.height() / 2.0f) + fCalculateChildOffsetCenterForLocation);
            RectF rectF2 = new RectF(this.orientationHelper.getParentLeft(), this.orientationHelper.getParentTop(), this.orientationHelper.getParentRight(), this.orientationHelper.getParentBottom());
            this.carouselStrategy.getClass();
            CarouselStrategy.StrategyType strategyType = CarouselStrategy.StrategyType.CONTAINED;
            this.orientationHelper.containMaskWithinBounds(maskRect, rectF, rectF2);
            this.orientationHelper.moveMaskOnEdgeOutsideBounds(maskRect, rectF, rectF2);
            ((Maskable) view).setMaskRectF(maskRect);
        }
    }

    public final void updateCurrentKeylineStateForScrollOffset(@NonNull KeylineStateList keylineStateList) {
        int i2 = this.maxScroll;
        int i3 = this.minScroll;
        if (i2 <= i3) {
            this.currentKeylineState = isLayoutRtl() ? keylineStateList.getEndState() : keylineStateList.getStartState();
        } else {
            this.currentKeylineState = keylineStateList.getShiftedState(this.scrollOffset, i3, i2);
        }
        List<KeylineState.Keyline> list = this.currentKeylineState.keylines;
        DebugItemDecoration debugItemDecoration = this.debugItemDecoration;
        debugItemDecoration.getClass();
        debugItemDecoration.keylines = Collections.unmodifiableList(list);
    }

    public final void updateItemCount() {
        int itemCount = getItemCount();
        int i2 = this.lastItemCount;
        if (itemCount == i2 || this.keylineStateList == null) {
            return;
        }
        MultiBrowseCarouselStrategy multiBrowseCarouselStrategy = this.carouselStrategy;
        if ((i2 < multiBrowseCarouselStrategy.keylineCount && getItemCount() >= multiBrowseCarouselStrategy.keylineCount) || (i2 >= multiBrowseCarouselStrategy.keylineCount && getItemCount() < multiBrowseCarouselStrategy.keylineCount)) {
            refreshKeylineState();
        }
        this.lastItemCount = itemCount;
    }
}
