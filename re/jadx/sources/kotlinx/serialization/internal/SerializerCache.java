package kotlinx.serialization.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: Platform.common.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface SerializerCache<T> {
    static boolean access$isStored$jd(SerializerCache serializerCache, KClass key) {
        serializerCache.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        return false;
    }

    KSerializer<T> get(KClass<Object> kClass);
}
