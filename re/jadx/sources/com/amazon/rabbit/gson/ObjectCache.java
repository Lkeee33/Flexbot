package com.amazon.rabbit.gson;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.client.metrics.thirdparty.configuration.MetricsConfigurationConstants;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ObjectCache.kt */
/* JADX INFO: loaded from: classes15.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\n\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0017B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\f\u001a\u00028\u0000\"\b\b\u0001\u0010\r*\u00020\u00022\u0006\u0010\u000e\u001a\u0002H\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0002\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/gson/ObjectCache;", ExifInterface.GPS_DIRECTION_TRUE, "", "capacity", "", "<init>", "(I)V", "referenceQueue", "Ljava/lang/ref/ReferenceQueue;", "cache", "com/amazon/rabbit/gson/ObjectCache$cache$1", "Lcom/amazon/rabbit/gson/ObjectCache$cache$1;", "get", "KeyT", "key", "factory", "Lkotlin/Function1;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "purge", "", MetricsConfigurationConstants.SIZE_KEY, "getSize", "()I", "CacheReference", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ObjectCache<T> {
    public static final int $stable = 8;
    private final ObjectCache$cache$1 cache;
    private final ReferenceQueue<T> referenceQueue;

    /* JADX INFO: compiled from: ObjectCache.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/gson/ObjectCache$CacheReference;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/ref/WeakReference;", "key", "", "value", "queue", "Ljava/lang/ref/ReferenceQueue;", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/ref/ReferenceQueue;)V", "getKey", "()Ljava/lang/Object;", "RabbitPlatform-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CacheReference<T> extends WeakReference<T> {
        private final Object key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CacheReference(Object key, T t2, ReferenceQueue<T> queue) {
            super(t2, queue);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(queue, "queue");
            this.key = key;
        }

        public final Object getKey() {
            return this.key;
        }
    }

    public ObjectCache() {
        this(0, 1, null);
    }

    public ObjectCache(int i2) {
        this.referenceQueue = new ReferenceQueue<>();
        this.cache = new ObjectCache$cache$1(i2);
    }

    public /* synthetic */ ObjectCache(int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? Integer.MAX_VALUE : i2);
    }

    public final <KeyT> T get(KeyT key, Function1<? super KeyT, ? extends T> factory) {
        T t2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Reference<? extends T> referencePoll = this.referenceQueue.poll();
        if (referencePoll != null) {
            this.cache.remove(((CacheReference) referencePoll).getKey());
        }
        WeakReference<T> weakReference = this.cache.get(key);
        if (weakReference != null && (t2 = weakReference.get()) != null) {
            return t2;
        }
        T tInvoke = factory.invoke(key);
        this.cache.put(key, new CacheReference(key, tInvoke, this.referenceQueue));
        return tInvoke;
    }

    public final int getSize() {
        return this.cache.size();
    }

    public final void purge() {
        while (true) {
            Reference<? extends T> referencePoll = this.referenceQueue.poll();
            if (referencePoll == null) {
                return;
            } else {
                this.cache.remove(((CacheReference) referencePoll).getKey());
            }
        }
    }
}
