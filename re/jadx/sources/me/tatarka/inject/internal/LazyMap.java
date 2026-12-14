package me.tatarka.inject.internal;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LazyMap.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lme/tatarka/inject/internal/LazyMap;", "", "<init>", "()V", "kotlin-inject-runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LazyMap {
    public final ConcurrentHashMap<String, Object> map = new ConcurrentHashMap<>();

    public final <T> T get(String key, Function0<? extends T> init) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(init, "init");
        T t2 = (T) this.map.get(key);
        T t3 = null;
        if (t2 != null) {
            if (t2 == LazyMapKt.NULL) {
                return null;
            }
            return t2;
        }
        synchronized (this.map) {
            try {
                Object obj = this.map.get(key);
                if (obj == null) {
                    Object objInvoke = init.invoke();
                    if (objInvoke == null) {
                        objInvoke = LazyMapKt.NULL;
                    }
                    obj = objInvoke;
                    this.map.put(key, obj);
                }
                if (obj != LazyMapKt.NULL) {
                    t3 = (T) obj;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t3;
    }
}
