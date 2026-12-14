package kotlin.sequences;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface DropTakeSequence<T> extends Sequence<T> {
    Sequence<T> drop(int i2);

    Sequence<T> take(int i2);
}
