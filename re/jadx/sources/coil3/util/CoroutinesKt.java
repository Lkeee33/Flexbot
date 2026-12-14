package coil3.util;

import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: coroutines.kt */
/* JADX INFO: loaded from: classes22.dex */
public final class CoroutinesKt {
    public static final <T> T getCompletedOrNull(Deferred<? extends T> deferred) {
        try {
            return deferred.getCompleted();
        } catch (Throwable unused) {
            return null;
        }
    }
}
