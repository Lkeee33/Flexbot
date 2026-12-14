package org.jetbrains.kotlinx.multik.ndarray.data;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MultiIndexProgression.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class MultiIndexProgressionKt {
    public static final MultiIndexProgression downTo(int[] iArr, int[] to) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        return new MultiIndexProgression(iArr, to, -1);
    }

    public static final void forEach(MultiIndexProgression multiIndexProgression, Function1<? super int[], Unit> operation) {
        Intrinsics.checkNotNullParameter(multiIndexProgression, "<this>");
        Intrinsics.checkNotNullParameter(operation, "operation");
        MultiIndexIterator it = multiIndexProgression.iterator();
        while (it.hasNext) {
            operation.invoke((int[]) it.next());
        }
    }

    public static final MultiIndexProgression rangeTo(int[] iArr, int[] other) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        return new MultiIndexProgression(iArr, other, 1);
    }

    public static final MultiIndexProgression step(MultiIndexProgression multiIndexProgression, int i2) {
        Intrinsics.checkNotNullParameter(multiIndexProgression, "<this>");
        return new MultiIndexProgression(multiIndexProgression.first, multiIndexProgression.last, i2);
    }
}
