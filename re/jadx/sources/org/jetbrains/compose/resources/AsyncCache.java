package org.jetbrains.compose.resources;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ResourceCaches.kt */
/* JADX INFO: loaded from: classes21.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lorg/jetbrains/compose/resources/AsyncCache;", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "<init>", "()V", "library_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AsyncCache<K, V> {
    public static final int $stable = 8;
    public final Mutex mutex = MutexKt.Mutex$default(false, 1, null);
    public final LinkedHashMap cache = new LinkedHashMap();

    public AsyncCache() {
        ResourceCaches.INSTANCE.getClass();
        ResourceCaches.registerCache$library_release(this);
    }
}
