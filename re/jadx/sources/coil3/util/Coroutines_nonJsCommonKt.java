package coil3.util;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: coroutines.nonJsCommon.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class Coroutines_nonJsCommonKt {
    public static final CoroutineDispatcher ioCoroutineDispatcher() {
        return Dispatchers.getIO();
    }
}
