package app.cash.sqldelight;

/* JADX INFO: compiled from: ColumnAdapter.kt */
/* JADX INFO: loaded from: classes22.dex */
public interface ColumnAdapter<T, S> {
    T decode(S s2);

    S encode(T t2);
}
