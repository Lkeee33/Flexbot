package com.bugsnag.android;

import a.F$$ExternalSyntheticOutline0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: Metadata.kt */
/* JADX INFO: loaded from: classes27.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/Metadata;", "Lcom/bugsnag/android/JsonStream$Streamable;", "", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Metadata implements JsonStream.Streamable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0);
    public final ObjectJsonStreamer jsonStreamer;
    public final Map<String, Map<String, Object>> store;

    /* JADX INFO: compiled from: Metadata.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/Metadata$Companion;", "", "<init>", "()V", "bugsnag-android-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i2) {
            this();
        }

        public static ConcurrentHashMap mergeMaps$bugsnag_android_core_release(List list) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((Map) it.next()).keySet());
            }
            Set<String> set = CollectionsKt___CollectionsKt.toSet(arrayList);
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Map map = (Map) it2.next();
                for (String str : set) {
                    Object obj = concurrentHashMap.get(str);
                    Object obj2 = map.get(str);
                    if (obj2 != null) {
                        if ((obj instanceof Map) && (obj2 instanceof Map)) {
                            concurrentHashMap.put(str, mergeMaps$bugsnag_android_core_release(CollectionsKt__CollectionsKt.listOf((Object[]) new Map[]{(Map) obj, (Map) obj2})));
                        } else {
                            concurrentHashMap.put(str, obj2);
                        }
                    } else if (obj != null) {
                        concurrentHashMap.put(str, obj);
                    }
                }
            }
            return concurrentHashMap;
        }
    }

    public Metadata() {
        this(0);
    }

    public /* synthetic */ Metadata(int i2) {
        this(new ConcurrentHashMap());
    }

    public Metadata(Map<String, Map<String, Object>> map) {
        this.store = map;
        this.jsonStreamer = new ObjectJsonStreamer();
    }

    public static Metadata copy$default(Metadata metadata, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = metadata.store;
        }
        metadata.getClass();
        return new Metadata((Map<String, Map<String, Object>>) map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addMetadata(String str, String str2, Object obj) {
        Map<String, Map<String, Object>> map = this.store;
        if (obj == null) {
            Map<String, Object> map2 = map.get(str);
            if (map2 != null) {
                map2.remove(str2);
            }
            if (map2 == null || map2.isEmpty()) {
                map.remove(str);
                return;
            }
            return;
        }
        Map<String, Object> concurrentHashMap = map.get(str);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
        }
        map.put(str, concurrentHashMap);
        Object obj2 = concurrentHashMap.get(str2);
        if (obj2 != null && (obj instanceof Map)) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Map[]{obj2, obj});
            INSTANCE.getClass();
            obj = Companion.mergeMaps$bugsnag_android_core_release(listListOf);
        }
        concurrentHashMap.put(str2, obj);
    }

    public final void addMetadata(String str, Map<String, ? extends Object> map) {
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            addMetadata(str, (String) entry.getKey(), entry.getValue());
        }
    }

    public final Metadata copy() {
        Metadata metadata = new Metadata(toMap());
        metadata.jsonStreamer.redactedKeys = CollectionsKt___CollectionsKt.toSet(this.jsonStreamer.redactedKeys);
        return metadata;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Metadata) && kotlin.jvm.internal.Intrinsics.areEqual(this.store, ((Metadata) obj).store);
    }

    public final int hashCode() {
        return this.store.hashCode();
    }

    public final ConcurrentHashMap toMap() {
        Map<String, Map<String, Object>> map = this.store;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(map);
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            concurrentHashMap.put(entry.getKey(), new ConcurrentHashMap((Map) entry.getValue()));
        }
        return concurrentHashMap;
    }

    @Override // com.bugsnag.android.JsonStream.Streamable
    public final void toStream(JsonStream jsonStream) throws IOException {
        this.jsonStreamer.objectToStream(this.store, jsonStream, true);
    }

    public final String toString() {
        return F$$ExternalSyntheticOutline0.m(new StringBuilder("Metadata(store="), (Map) this.store, ')');
    }
}
