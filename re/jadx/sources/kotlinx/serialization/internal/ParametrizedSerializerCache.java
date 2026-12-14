package kotlinx.serialization.internal;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: Platform.common.kt */
/* JADX INFO: loaded from: classes20.dex */
public interface ParametrizedSerializerCache<T> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: get-gIAlu-s$default, reason: not valid java name */
    static /* synthetic */ Object m22996getgIAlus$default(ParametrizedSerializerCache parametrizedSerializerCache, KClass kClass, List list, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get-gIAlu-s");
        }
        if ((i2 & 2) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        return parametrizedSerializerCache.mo22991getgIAlus(kClass, list);
    }

    /* JADX INFO: renamed from: get-gIAlu-s */
    Object mo22991getgIAlus(KClass<Object> kClass, List<? extends KType> list);
}
