package org.jetbrains.kotlinx.multik.ndarray.data;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiIndexProgression.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class MultiIndexProgression {
    public final int[] first;
    public final int[] last;
    public final Lazy reverse$delegate;
    public final int step;

    public MultiIndexProgression(int[] first, int[] last, int i2) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(last, "last");
        this.first = first;
        this.last = last;
        this.step = i2;
        if (i2 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i2 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        if (first.length != last.length) {
            throw new IllegalArgumentException("Sizes first and last must be identical.");
        }
        this.reverse$delegate = LazyKt.lazy(new Function0<MultiIndexProgression>() { // from class: org.jetbrains.kotlinx.multik.ndarray.data.MultiIndexProgression$reverse$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final MultiIndexProgression invoke() {
                MultiIndexProgression multiIndexProgression = this.this$0;
                return MultiIndexProgressionKt.downTo(multiIndexProgression.last, multiIndexProgression.first);
            }
        });
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof MultiIndexProgression)) {
            return false;
        }
        MultiIndexProgression multiIndexProgression = (MultiIndexProgression) obj;
        return Arrays.equals(this.first, multiIndexProgression.first) && Arrays.equals(this.last, multiIndexProgression.last);
    }

    public final int hashCode() {
        return ArraysKt___ArraysJvmKt.plus(this.first, this.last).hashCode();
    }

    public final MultiIndexIterator iterator() {
        return new MultiIndexIterator(this.first, this.last, this.step);
    }

    public final String toString() {
        return ArraysKt___ArraysKt.joinToString$default(this.first, (CharSequence) null, (CharSequence) "(", (CharSequence) CrashDetailKeys.CLOSED_PARENTHESIS, 0, (CharSequence) null, (Function1) null, 57, (Object) null) + ".." + ArraysKt___ArraysKt.joinToString$default(this.last, (CharSequence) null, (CharSequence) "(", (CharSequence) CrashDetailKeys.CLOSED_PARENTHESIS, 0, (CharSequence) null, (Function1) null, 57, (Object) null);
    }
}
