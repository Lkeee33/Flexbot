package okhttp3.internal.platform.android;

import java.lang.reflect.Method;
import kotlin.Metadata;

/* JADX INFO: compiled from: CloseGuard.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class CloseGuard {
    public static final Companion Companion = new Companion(0);
    public final Method getMethod;
    public final Method openMethod;
    public final Method warnIfOpenMethod;

    /* JADX INFO: compiled from: CloseGuard.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lokhttp3/internal/platform/android/CloseGuard$Companion;", "", "<init>", "()V", "okhttp"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }
    }

    public CloseGuard(Method method, Method method2, Method method3) {
        this.getMethod = method;
        this.openMethod = method2;
        this.warnIfOpenMethod = method3;
    }
}
