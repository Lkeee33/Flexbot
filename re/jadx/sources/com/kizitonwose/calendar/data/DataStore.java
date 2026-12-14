package com.kizitonwose.calendar.data;

import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DataStore.kt */
/* JADX INFO: loaded from: classes16.dex */
public final class DataStore<V> extends HashMap<Integer, V> {
    public final Lambda create;

    /* JADX WARN: Multi-variable type inference failed */
    public DataStore(Function1<? super Integer, ? extends V> create) {
        Intrinsics.checkNotNullParameter(create, "create");
        this.create = (Lambda) create;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof Integer) {
            return super.containsKey((Integer) obj);
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        if (!(obj instanceof Integer)) {
            return null;
        }
        int iIntValue = ((Number) obj).intValue();
        V v2 = (V) super.get(Integer.valueOf(iIntValue));
        if (v2 != null) {
            return v2;
        }
        V v3 = (V) this.create.invoke(Integer.valueOf(iIntValue));
        put(Integer.valueOf(iIntValue), v3);
        return v3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof Integer) ? obj2 : super.getOrDefault((Integer) obj, obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ V remove(Object obj) {
        if (obj instanceof Integer) {
            return (V) super.remove((Integer) obj);
        }
        return null;
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (obj instanceof Integer) {
            return super.remove((Integer) obj, obj2);
        }
        return false;
    }
}
