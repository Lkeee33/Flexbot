package io.ktor.util;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttributesJvm.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/util/HashMapAttributes;", "Lio/ktor/util/AttributesJvmBase;", "<init>", "()V", "ktor-utils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HashMapAttributes extends AttributesJvmBase {
    public final HashMap map = new HashMap();

    @Override // io.ktor.util.Attributes
    public final <T> T computeIfAbsent(AttributeKey<T> key, Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(block, "block");
        HashMap map = this.map;
        T t2 = (T) map.get(key);
        if (t2 != null) {
            return t2;
        }
        T tInvoke = block.invoke();
        Object objPut = map.put(key, tInvoke);
        if (objPut != null) {
            tInvoke = (T) objPut;
        }
        Intrinsics.checkNotNull(tInvoke, "null cannot be cast to non-null type T of io.ktor.util.HashMapAttributes.computeIfAbsent");
        return tInvoke;
    }

    @Override // io.ktor.util.AttributesJvmBase
    public final Map<AttributeKey<?>, Object> getMap() {
        return this.map;
    }
}
