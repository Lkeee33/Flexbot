package software.amazon.app.platform.scope.coroutine;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: IoDispatcher.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class IoDispatcherKt {
    private static final CoroutineDispatcher ioDispatcher = Dispatchers.getIO();

    public static final CoroutineDispatcher getIoDispatcher() {
        return ioDispatcher;
    }
}
