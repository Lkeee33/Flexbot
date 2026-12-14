package coil3.network.internal;

import coil3.network.CacheStrategy;
import coil3.network.NetworkResponse;
import kotlin.Metadata;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcoil3/network/internal/DefaultCacheStrategy;", "Lcoil3/network/CacheStrategy;", "<init>", "()V", "coil-network-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultCacheStrategy implements CacheStrategy {
    @Override // coil3.network.CacheStrategy
    public final CacheStrategy.ReadResult read(NetworkResponse networkResponse) {
        return new CacheStrategy.ReadResult(networkResponse);
    }

    @Override // coil3.network.CacheStrategy
    public final CacheStrategy.WriteResult write(NetworkResponse networkResponse, NetworkResponse networkResponse2) {
        return (networkResponse2.code != 304 || networkResponse == null) ? new CacheStrategy.WriteResult(networkResponse2) : new CacheStrategy.WriteResult(NetworkResponse.copy$default(networkResponse2, 0, 0L, 0L, UtilsKt.plus(networkResponse.headers, networkResponse2.headers), null, null, 39, null));
    }
}
