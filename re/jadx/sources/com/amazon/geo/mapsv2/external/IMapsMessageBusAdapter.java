package com.amazon.geo.mapsv2.external;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: compiled from: MapsMessageBusAdapter.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/geo/mapsv2/external/IMapsMessageBusAdapter;", "", "enqueue", "Lcom/amazon/geo/mapsv2/external/MapsMessageId;", "message", "Lcom/amazon/geo/mapsv2/external/MapsMessage;", "(Lcom/amazon/geo/mapsv2/external/MapsMessage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enqueueAsync", "Lcom/amazon/geo/mapsv2/external/IMapsDeferredMessageIdAdapter;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "Astrogator_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface IMapsMessageBusAdapter {

    /* JADX INFO: compiled from: MapsMessageBusAdapter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static IMapsDeferredMessageIdAdapter enqueueAsync(IMapsMessageBusAdapter iMapsMessageBusAdapter, MapsMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            return IMapsMessageBusAdapter.super.enqueueAsync(message);
        }
    }

    Object enqueue(MapsMessage mapsMessage, Continuation<? super MapsMessageId> continuation);

    default IMapsDeferredMessageIdAdapter enqueueAsync(MapsMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return enqueueAsync(message, GlobalScope.INSTANCE);
    }

    IMapsDeferredMessageIdAdapter enqueueAsync(MapsMessage message, CoroutineScope scope);
}
