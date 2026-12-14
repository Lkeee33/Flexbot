package com.scandit.datacapture.core.internal.module.source;

import android.util.Range;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes19.dex */
public abstract class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Comparator f6439a = new O$$ExternalSyntheticLambda0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Comparator f6440b = new O$$ExternalSyntheticLambda1();

    public static final int a(Range range, Range range2) {
        Object upper = range.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
        int iIntValue = ((Number) upper).intValue();
        Object upper2 = range2.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper2, "getUpper(...)");
        if (iIntValue > ((Number) upper2).intValue()) {
            return -1;
        }
        Object upper3 = range.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper3, "getUpper(...)");
        int iIntValue2 = ((Number) upper3).intValue();
        Object upper4 = range2.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper4, "getUpper(...)");
        if (iIntValue2 < ((Number) upper4).intValue()) {
            return 1;
        }
        Object lower = range.getLower();
        Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
        int iIntValue3 = ((Number) lower).intValue();
        Object lower2 = range2.getLower();
        Intrinsics.checkNotNullExpressionValue(lower2, "getLower(...)");
        if (iIntValue3 > ((Number) lower2).intValue()) {
            return -1;
        }
        Object lower3 = range.getLower();
        Intrinsics.checkNotNullExpressionValue(lower3, "getLower(...)");
        int iIntValue4 = ((Number) lower3).intValue();
        Object lower4 = range2.getLower();
        Intrinsics.checkNotNullExpressionValue(lower4, "getLower(...)");
        return iIntValue4 < ((Number) lower4).intValue() ? 1 : 0;
    }

    public static final Range a(Range[] frameRateRanges, float f2) {
        Object next;
        Intrinsics.checkNotNullParameter(frameRateRanges, "frameRateRanges");
        ArrayList arrayList = new ArrayList();
        int length = frameRateRanges.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            Range range = frameRateRanges[i2];
            Integer num = (Integer) range.getUpper();
            if ((num != null ? Float.valueOf(num.intValue()) : null).floatValue() <= f2) {
                arrayList.add(range);
            }
            i2++;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Integer num2 = (Integer) ((Range) next).getUpper();
                do {
                    Object next2 = it.next();
                    Integer num3 = (Integer) ((Range) next2).getUpper();
                    if (num2.compareTo(num3) < 0) {
                        next = next2;
                        num2 = num3;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Range range2 = (Range) next;
        Integer num4 = range2 != null ? (Integer) range2.getUpper() : null;
        if (num4 != null) {
            return new Range(num4, num4);
        }
        return null;
    }

    public static final int b(Range range, Range range2) {
        Object upper = range.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper, "getUpper(...)");
        int iIntValue = ((Number) upper).intValue();
        Object upper2 = range2.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper2, "getUpper(...)");
        if (iIntValue > ((Number) upper2).intValue()) {
            return -1;
        }
        Object upper3 = range.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper3, "getUpper(...)");
        int iIntValue2 = ((Number) upper3).intValue();
        Object upper4 = range2.getUpper();
        Intrinsics.checkNotNullExpressionValue(upper4, "getUpper(...)");
        if (iIntValue2 < ((Number) upper4).intValue()) {
            return 1;
        }
        Object lower = range.getLower();
        Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
        int iIntValue3 = ((Number) lower).intValue();
        Object lower2 = range2.getLower();
        Intrinsics.checkNotNullExpressionValue(lower2, "getLower(...)");
        if (iIntValue3 < ((Number) lower2).intValue()) {
            return -1;
        }
        Object lower3 = range.getLower();
        Intrinsics.checkNotNullExpressionValue(lower3, "getLower(...)");
        int iIntValue4 = ((Number) lower3).intValue();
        Object lower4 = range2.getLower();
        Intrinsics.checkNotNullExpressionValue(lower4, "getLower(...)");
        return iIntValue4 > ((Number) lower4).intValue() ? 1 : 0;
    }

    public static final Range b(Range[] frameRateRanges, float f2) {
        Intrinsics.checkNotNullParameter(frameRateRanges, "frameRateRanges");
        ArrayList arrayList = new ArrayList();
        for (Range range : frameRateRanges) {
            Integer num = (Integer) range.getUpper();
            if ((num != null ? Float.valueOf(num.intValue()) : null).floatValue() <= f2) {
                arrayList.add(range);
            }
        }
        return (Range) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList, f6439a));
    }

    public static final Range c(Range[] frameRateRanges, float f2) {
        Intrinsics.checkNotNullParameter(frameRateRanges, "frameRateRanges");
        ArrayList arrayList = new ArrayList();
        for (Range range : frameRateRanges) {
            Integer num = (Integer) range.getUpper();
            if ((num != null ? Float.valueOf(num.intValue()) : null).floatValue() <= f2) {
                arrayList.add(range);
            }
        }
        return (Range) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList, f6440b));
    }
}
