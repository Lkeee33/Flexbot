package kotlinx.coroutines.internal;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class LimitedDispatcherKt {
    public static final void checkParallelism(int i2) {
        if (i2 < 1) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i2, "Expected positive parallelism level, but got ").toString());
        }
    }

    public static final CoroutineDispatcher namedOrThis(CoroutineDispatcher coroutineDispatcher, String str) {
        return str != null ? new NamedDispatcher(coroutineDispatcher, str) : coroutineDispatcher;
    }
}
