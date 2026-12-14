package kotlinx.coroutines;

/* JADX INFO: compiled from: CompletableDeferred.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface CompletableDeferred<T> extends Deferred<T> {
    boolean complete(T t2);

    boolean completeExceptionally(Throwable th);
}
