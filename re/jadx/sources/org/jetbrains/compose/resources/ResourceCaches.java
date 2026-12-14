package org.jetbrains.compose.resources;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResourceCaches.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lorg/jetbrains/compose/resources/ResourceCaches;", "", "<init>", "()V", "", "Lorg/jetbrains/compose/resources/AsyncCache;", "caches", "Ljava/util/List;", "library_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResourceCaches {
    public static final ResourceCaches INSTANCE = new ResourceCaches();
    private static final List<AsyncCache<?, ?>> caches = new ArrayList();
    public static final int $stable = 8;

    private ResourceCaches() {
    }

    public static void registerCache$library_release(AsyncCache cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        caches.add(cache);
    }
}
