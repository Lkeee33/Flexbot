package com.bugsnag.android.performance.internal.util;

import androidx.annotation.RestrictTo;
import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Prioritized.kt */
/* JADX INFO: loaded from: classes27.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Prioritized<T> implements Comparable<Prioritized<T>> {
    public final int priority;
    public final T value;

    public Prioritized(int i2, T t2) {
        this.priority = i2;
        this.value = t2;
    }

    public static Prioritized copy$default(Prioritized prioritized, int i2, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            i2 = prioritized.priority;
        }
        if ((i3 & 2) != 0) {
            obj = prioritized.value;
        }
        prioritized.getClass();
        return new Prioritized(i2, obj);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        Prioritized other = (Prioritized) obj;
        Intrinsics.checkNotNullParameter(other, "other");
        return other.priority - this.priority;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Prioritized)) {
            return false;
        }
        Prioritized prioritized = (Prioritized) obj;
        return this.priority == prioritized.priority && Intrinsics.areEqual(this.value, prioritized.value);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.priority) * 31;
        T t2 = this.value;
        return iHashCode + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Prioritized(priority=");
        sb.append(this.priority);
        sb.append(", value=");
        return MinervaWrapper$$ExternalSyntheticLambda4.m(sb, this.value, ')');
    }
}
