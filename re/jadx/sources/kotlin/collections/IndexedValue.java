package kotlin.collections;

import com.amazon.rabbit.android.minerva.MinervaWrapper$$ExternalSyntheticLambda4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IndexedValue.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class IndexedValue<T> {
    public final int index;
    public final T value;

    public IndexedValue(int i2, T t2) {
        this.index = i2;
        this.value = t2;
    }

    public static IndexedValue copy$default(IndexedValue indexedValue, int i2, Object obj, int i3, Object obj2) {
        if ((i3 & 1) != 0) {
            i2 = indexedValue.index;
        }
        if ((i3 & 2) != 0) {
            obj = indexedValue.value;
        }
        indexedValue.getClass();
        return new IndexedValue(i2, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndexedValue)) {
            return false;
        }
        IndexedValue indexedValue = (IndexedValue) obj;
        return this.index == indexedValue.index && Intrinsics.areEqual(this.value, indexedValue.value);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.index) * 31;
        T t2 = this.value;
        return iHashCode + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IndexedValue(index=");
        sb.append(this.index);
        sb.append(", value=");
        return MinervaWrapper$$ExternalSyntheticLambda4.m(sb, this.value, ')');
    }
}
