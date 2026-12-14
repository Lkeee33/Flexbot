package kotlin.collections;

import java.util.Iterator;

/* JADX INFO: compiled from: Grouping.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface Grouping<T, K> {
    K keyOf(T t2);

    Iterator<T> sourceIterator();
}
