package com.amazon.rabbitkirchhoff.utils;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt__RangesKt;

/* JADX INFO: compiled from: ValidationUtils.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u0005H\u0000¢\u0006\u0002\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001*\u00020\u0001H\u0000¢\u0006\u0002\u0010\u0002\u001a1\u0010\b\u001a\u0004\u0018\u0001H\t\"\u000e\b\u0000\u0010\t*\b\u0012\u0004\u0012\u0002H\t0\n*\u0002H\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\t0\fH\u0000¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"takeIfPercentage", "", "(F)Ljava/lang/Float;", "takePositivePercentage", "takeIfPositiveInt", "", "(I)Ljava/lang/Integer;", "takeIfPositiveFloat", "takeIfInRange", ExifInterface.GPS_DIRECTION_TRUE, "", "range", "Lkotlin/ranges/ClosedRange;", "(Ljava/lang/Comparable;Lkotlin/ranges/ClosedRange;)Ljava/lang/Comparable;", "LastMileOnboardSensorML-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ValidationUtilsKt {
    public static final <T extends Comparable<? super T>> T takeIfInRange(T t2, ClosedRange<T> range) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.contains(t2)) {
            return t2;
        }
        return null;
    }

    public static final Float takeIfPercentage(float f2) {
        return (Float) takeIfInRange(Float.valueOf(f2), RangesKt__RangesKt.rangeTo(0.0f, 1.0f));
    }

    public static final Float takeIfPositiveFloat(float f2) {
        Float fValueOf = Float.valueOf(f2);
        float fFloatValue = fValueOf.floatValue();
        if (Math.abs(fFloatValue) > Float.MAX_VALUE || fFloatValue <= 0.0f) {
            return null;
        }
        return fValueOf;
    }

    public static final Integer takeIfPositiveInt(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        if (numValueOf.intValue() > 0) {
            return numValueOf;
        }
        return null;
    }

    public static final Float takePositivePercentage(float f2) {
        Float fTakeIfPercentage = takeIfPercentage(f2);
        if (fTakeIfPercentage != null) {
            return takeIfPositiveFloat(fTakeIfPercentage.floatValue());
        }
        return null;
    }
}
