package kotlinx.coroutines;

/* JADX INFO: compiled from: MultithreadedDispatchers.common.kt */
/* JADX INFO: loaded from: classes20.dex */
public final /* synthetic */ class ThreadPoolDispatcherKt__MultithreadedDispatchers_commonKt {
    public static final ExecutorCoroutineDispatcher newSingleThreadContext(String str) {
        return ThreadPoolDispatcherKt.newFixedThreadPoolContext(1, str);
    }
}
