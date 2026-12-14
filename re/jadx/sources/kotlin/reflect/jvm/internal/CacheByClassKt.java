package kotlin.reflect.jvm.internal;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CacheByClass.kt */
/* JADX INFO: loaded from: classes20.dex */
public final class CacheByClassKt {
    private static final boolean useClassValue = false;

    static {
        Object objM21538constructorimpl;
        try {
            Result.Companion companion = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM21538constructorimpl = Result.m21538constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m21545isSuccessimpl(objM21538constructorimpl)) {
            objM21538constructorimpl = Boolean.TRUE;
        }
        Object objM21538constructorimpl2 = Result.m21538constructorimpl(objM21538constructorimpl);
        Boolean bool = Boolean.FALSE;
        if (Result.m21544isFailureimpl(objM21538constructorimpl2)) {
            objM21538constructorimpl2 = bool;
        }
        ((Boolean) objM21538constructorimpl2).getClass();
    }

    public static final <V> CacheByClass<V> createCache(Function1<? super Class<?>, ? extends V> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        return new ConcurrentHashMapCache(compute);
    }
}
