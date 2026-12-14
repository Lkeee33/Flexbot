package com.amazon.rabbit.gson;

import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: ObjectCache.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010'\n\u0000*\u0001\u0000\b\n\u0018\u00002*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0001j\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003`\u0004J$\u0010\u0005\u001a\u00020\u00062\u001a\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\bH\u0014¨\u0006\t"}, d2 = {"com/amazon/rabbit/gson/ObjectCache$cache$1", "Ljava/util/LinkedHashMap;", "", "Ljava/lang/ref/WeakReference;", "Lkotlin/collections/LinkedHashMap;", "removeEldestEntry", "", "eldest", "", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ObjectCache$cache$1<T> extends LinkedHashMap<Object, WeakReference<T>> {
    final /* synthetic */ int $capacity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ObjectCache$cache$1(int i2) {
        super(16, 0.75f, true);
        this.$capacity = i2;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof WeakReference) {
            return containsValue((WeakReference<Object>) obj);
        }
        return false;
    }

    public /* bridge */ boolean containsValue(WeakReference<Object> weakReference) {
        return super.containsValue((Object) weakReference);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<Object, WeakReference<T>>> entrySet() {
        return (Set<Map.Entry<Object, WeakReference<T>>>) getEntries();
    }

    public /* bridge */ Set<Map.Entry<Object, WeakReference<Object>>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<Object> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<WeakReference<Object>> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (obj != null && (obj2 instanceof WeakReference)) {
            return remove(obj, (WeakReference<Object>) obj2);
        }
        return false;
    }

    public /* bridge */ boolean remove(Object obj, WeakReference<Object> weakReference) {
        return super.remove(obj, (Object) weakReference);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Object, WeakReference<T>> eldest) {
        return size() > this.$capacity;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<WeakReference<T>> values() {
        return (Collection<WeakReference<T>>) getValues();
    }
}
