package io.fotoapparat.parameter;

import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: FpsRange.kt */
/* JADX INFO: loaded from: classes19.dex */
public final class FpsRange implements Parameter, ClosedRange<Integer> {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FpsRange.class), "isFixed", "isFixed()Z"))};
    public final /* synthetic */ IntRange $$delegate_0;
    public final Lazy isFixed$delegate = LazyKt.lazy(new Function0<Boolean>() { // from class: io.fotoapparat.parameter.FpsRange.isFixed.2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            FpsRange fpsRange = FpsRange.this;
            return Boolean.valueOf(fpsRange.max == fpsRange.min);
        }
    });
    public final int max;
    public final int min;

    public FpsRange(int i2, int i3) {
        this.$$delegate_0 = new IntRange(i2, i3, 1);
        this.min = i2;
        this.max = i3;
    }

    public static FpsRange copy$default(FpsRange fpsRange, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = fpsRange.min;
        }
        if ((i4 & 2) != 0) {
            i3 = fpsRange.max;
        }
        fpsRange.getClass();
        return new FpsRange(i2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.ClosedRange
    public final boolean contains(Comparable comparable) {
        return this.$$delegate_0.contains(((Number) comparable).intValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FpsRange)) {
            return false;
        }
        FpsRange fpsRange = (FpsRange) obj;
        return this.min == fpsRange.min && this.max == fpsRange.max;
    }

    @Override // kotlin.ranges.ClosedRange
    public final Comparable getEndInclusive() {
        return Integer.valueOf(this.$$delegate_0.last);
    }

    @Override // kotlin.ranges.ClosedRange
    public final Comparable getStart() {
        return Integer.valueOf(this.$$delegate_0.first);
    }

    public final int hashCode() {
        return (this.min * 31) + this.max;
    }

    @Override // kotlin.ranges.ClosedRange
    public final boolean isEmpty() {
        return this.$$delegate_0.isEmpty();
    }

    public final boolean isFixed() {
        KProperty kProperty = $$delegatedProperties[0];
        return ((Boolean) this.isFixed$delegate.getValue()).booleanValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FpsRange(min=");
        sb.append(this.min);
        sb.append(", max=");
        return ExifInterface$$ExternalSyntheticOutline0.m(CrashDetailKeys.CLOSED_PARENTHESIS, this.max, sb);
    }
}
