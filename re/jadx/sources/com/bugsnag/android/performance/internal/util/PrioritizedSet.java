package com.bugsnag.android.performance.internal.util;

import androidx.annotation.RestrictTo;
import androidx.exifinterface.media.ExifInterface;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Prioritized.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004RB\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00052\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00058\u0000@BX\u0081\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\f\u0010\u0004\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/bugsnag/android/performance/internal/util/PrioritizedSet;", ExifInterface.GPS_DIRECTION_TRUE, "", "<init>", "()V", "", "Lcom/bugsnag/android/performance/internal/util/Prioritized;", "<set-?>", "values", "[Lcom/bugsnag/android/performance/internal/util/Prioritized;", "getValues", "()[Lcom/bugsnag/android/performance/internal/util/Prioritized;", "getValues$annotations", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class PrioritizedSet<T> {
    public final ReentrantLock lock;
    public volatile Prioritized<T>[] values;

    public PrioritizedSet() {
        this(new Prioritized[0]);
    }

    public PrioritizedSet(Prioritized<T>[] prioritizedArr) {
        this.values = prioritizedArr;
        this.lock = new ReentrantLock();
    }

    public static /* synthetic */ void getValues$annotations() {
    }

    public final void addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            Object[] objArrCopyOf = Arrays.copyOf(this.values, this.values.length + elements.size());
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            Prioritized<T>[] prioritizedArr = (Prioritized[]) objArrCopyOf;
            int length = this.values.length;
            Iterator it = elements.iterator();
            while (true) {
                int i2 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Prioritized<T> prioritized = (Prioritized) it.next();
                Prioritized<T>[] prioritizedArr2 = this.values;
                int length2 = prioritizedArr2.length;
                while (true) {
                    if (i2 >= length2) {
                        prioritizedArr[length] = prioritized;
                        length++;
                        break;
                    } else if (Intrinsics.areEqual(prioritizedArr2[i2].value, prioritized.value)) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            if (length == this.values.length) {
                return;
            }
            if (length == prioritizedArr.length) {
                ArraysKt___ArraysJvmKt.sort((Object[]) prioritizedArr);
                this.values = prioritizedArr;
            } else {
                ArraysKt___ArraysJvmKt.sort((Object[]) prioritizedArr, 0, length);
                Object[] objArrCopyOf2 = Arrays.copyOf(prioritizedArr, length);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "copyOf(this, newSize)");
                this.values = (Prioritized[]) objArrCopyOf2;
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}
