package com.amazon.rabbit.android.geofence.geofenceshown;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GeofenceShownCache.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\r\u001a\u00020\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/geofence/geofenceshown/GeofenceShownCache;", "", "<init>", "()V", "cache", "", "", "getCache", "()Ljava/util/Set;", "add", "", "key", "contains", "clear", "", "RabbitAndroidGeofence-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GeofenceShownCache {
    public static final GeofenceShownCache INSTANCE = new GeofenceShownCache();
    private static final Set<String> cache = new LinkedHashSet();

    private GeofenceShownCache() {
    }

    public final boolean add(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return cache.add(key);
    }

    public final void clear() {
        cache.clear();
    }

    public final boolean contains(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return cache.contains(key);
    }

    public final Set<String> getCache() {
        return cache;
    }
}
