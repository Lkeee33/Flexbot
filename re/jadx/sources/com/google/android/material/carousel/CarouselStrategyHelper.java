package com.google.android.material.carousel;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.material.R$dimen;

/* JADX INFO: loaded from: classes12.dex */
public final class CarouselStrategyHelper {
    private CarouselStrategyHelper() {
    }

    public static float addEnd(float f2, float f3, int i2) {
        return (Math.max(0, i2 - 1) * f3) + f2;
    }

    public static float addStart(float f2, float f3, int i2) {
        return i2 > 0 ? (f3 / 2.0f) + f2 : f2;
    }

    public static KeylineState createCenterAlignedKeylineState(@NonNull Context context, float f2, int i2, @NonNull Arrangement arrangement) {
        float f3;
        KeylineState.Builder builder;
        float f4;
        float fMin = Math.min(getExtraSmallSize(context) + f2, arrangement.largeSize);
        float f5 = fMin / 2.0f;
        float f6 = 0.0f - f5;
        float fAddStart = addStart(0.0f, arrangement.smallSize, arrangement.smallCount);
        float fUpdateCurPosition = updateCurPosition(0.0f, addEnd(fAddStart, arrangement.smallSize, (int) Math.floor(arrangement.smallCount / 2.0f)), arrangement.smallSize, arrangement.smallCount);
        float fAddStart2 = addStart(fUpdateCurPosition, arrangement.mediumSize, arrangement.mediumCount);
        float fUpdateCurPosition2 = updateCurPosition(fUpdateCurPosition, addEnd(fAddStart2, arrangement.mediumSize, (int) Math.floor(arrangement.mediumCount / 2.0f)), arrangement.mediumSize, arrangement.mediumCount);
        float f7 = arrangement.largeSize;
        int i3 = arrangement.largeCount;
        float fAddStart3 = addStart(fUpdateCurPosition2, f7, i3);
        float fUpdateCurPosition3 = updateCurPosition(fUpdateCurPosition2, addEnd(fAddStart3, arrangement.largeSize, i3), arrangement.largeSize, i3);
        float fAddStart4 = addStart(fUpdateCurPosition3, arrangement.mediumSize, arrangement.mediumCount);
        float fAddStart5 = addStart(updateCurPosition(fUpdateCurPosition3, addEnd(fAddStart4, arrangement.mediumSize, (int) Math.ceil(arrangement.mediumCount / 2.0f)), arrangement.mediumSize, arrangement.mediumCount), arrangement.smallSize, arrangement.smallCount);
        float f8 = f5 + i2;
        float childMaskPercentage = CarouselStrategy.getChildMaskPercentage(fMin, arrangement.largeSize, f2);
        float childMaskPercentage2 = CarouselStrategy.getChildMaskPercentage(arrangement.smallSize, arrangement.largeSize, f2);
        float childMaskPercentage3 = CarouselStrategy.getChildMaskPercentage(arrangement.mediumSize, arrangement.largeSize, f2);
        KeylineState.Builder builder2 = new KeylineState.Builder(arrangement.largeSize, i2);
        builder2.addKeyline(f6, childMaskPercentage, fMin, false, true);
        int i4 = arrangement.smallCount;
        if (i4 > 0) {
            builder2.addKeylineRange(fAddStart, childMaskPercentage2, arrangement.smallSize, (int) Math.floor(i4 / 2.0f), false);
            f3 = childMaskPercentage2;
            builder = builder2;
        } else {
            f3 = childMaskPercentage2;
            builder = builder2;
        }
        int i5 = arrangement.mediumCount;
        if (i5 > 0) {
            builder.addKeylineRange(fAddStart2, childMaskPercentage3, arrangement.mediumSize, (int) Math.floor(i5 / 2.0f), false);
            f4 = childMaskPercentage3;
        } else {
            f4 = childMaskPercentage3;
        }
        builder.addKeylineRange(fAddStart3, 0.0f, arrangement.largeSize, arrangement.largeCount, true);
        int i6 = arrangement.mediumCount;
        if (i6 > 0) {
            builder.addKeylineRange(fAddStart4, f4, arrangement.mediumSize, (int) Math.ceil(i6 / 2.0f), false);
        }
        int i7 = arrangement.smallCount;
        if (i7 > 0) {
            builder.addKeylineRange(fAddStart5, f3, arrangement.smallSize, (int) Math.ceil(i7 / 2.0f), false);
        }
        builder.addKeyline(f8, childMaskPercentage, fMin, false, true);
        return builder.build();
    }

    public static KeylineState createKeylineState(@NonNull Context context, float f2, int i2, @NonNull Arrangement arrangement, int i3) {
        return i3 == 1 ? createCenterAlignedKeylineState(context, f2, i2, arrangement) : createLeftAlignedKeylineState(context, f2, i2, arrangement);
    }

    public static KeylineState createLeftAlignedKeylineState(@NonNull Context context, float f2, int i2, @NonNull Arrangement arrangement) {
        float fMin = Math.min(getExtraSmallSize(context) + f2, arrangement.largeSize);
        float f3 = fMin / 2.0f;
        float f4 = 0.0f - f3;
        float f5 = arrangement.largeSize;
        int i3 = arrangement.largeCount;
        float fAddStart = addStart(0.0f, f5, i3);
        float fUpdateCurPosition = updateCurPosition(0.0f, addEnd(fAddStart, arrangement.largeSize, i3), arrangement.largeSize, i3);
        float fAddStart2 = addStart(fUpdateCurPosition, arrangement.mediumSize, arrangement.mediumCount);
        float fAddStart3 = addStart(updateCurPosition(fUpdateCurPosition, fAddStart2, arrangement.mediumSize, arrangement.mediumCount), arrangement.smallSize, arrangement.smallCount);
        float f6 = f3 + i2;
        float childMaskPercentage = CarouselStrategy.getChildMaskPercentage(fMin, arrangement.largeSize, f2);
        float childMaskPercentage2 = CarouselStrategy.getChildMaskPercentage(arrangement.smallSize, arrangement.largeSize, f2);
        float childMaskPercentage3 = CarouselStrategy.getChildMaskPercentage(arrangement.mediumSize, arrangement.largeSize, f2);
        KeylineState.Builder builder = new KeylineState.Builder(arrangement.largeSize, i2);
        builder.addKeyline(f4, childMaskPercentage, fMin, false, true);
        builder.addKeylineRange(fAddStart, 0.0f, arrangement.largeSize, arrangement.largeCount, true);
        if (arrangement.mediumCount > 0) {
            builder.addKeyline(fAddStart2, childMaskPercentage3, arrangement.mediumSize, false, false);
        }
        int i4 = arrangement.smallCount;
        if (i4 > 0) {
            builder.addKeylineRange(fAddStart3, childMaskPercentage2, arrangement.smallSize, i4, false);
        }
        builder.addKeyline(f6, childMaskPercentage, fMin, false, true);
        return builder.build();
    }

    public static float getExtraSmallSize(@NonNull Context context) {
        return context.getResources().getDimension(R$dimen.m3_carousel_gone_size);
    }

    public static float getSmallSizeMax(@NonNull Context context) {
        return context.getResources().getDimension(R$dimen.m3_carousel_small_item_size_max);
    }

    public static float getSmallSizeMin(@NonNull Context context) {
        return context.getResources().getDimension(R$dimen.m3_carousel_small_item_size_min);
    }

    public static int maxValue(int[] iArr) {
        int i2 = Integer.MIN_VALUE;
        for (int i3 : iArr) {
            if (i3 > i2) {
                i2 = i3;
            }
        }
        return i2;
    }

    public static float updateCurPosition(float f2, float f3, float f4, int i2) {
        return i2 > 0 ? (f4 / 2.0f) + f3 : f2;
    }
}
