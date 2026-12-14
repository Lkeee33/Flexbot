package com.amazon.lastmile.mobile.services.rpc;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndpointContextElement.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u0003\"\u001d\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003*\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"asCoroutineContext", "Lkotlin/coroutines/CoroutineContext;", "Ljava/util/UUID;", "Lcom/amazon/lastmile/mobile/network/EndpointIdentifier;", "endpointIdentifier", "getEndpointIdentifier", "(Lkotlin/coroutines/CoroutineContext;)Ljava/util/UUID;", "impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class EndpointContextElementKt {
    public static final CoroutineContext asCoroutineContext(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<this>");
        return new EndpointContextElement(uuid);
    }

    public static final UUID getEndpointIdentifier(CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "<this>");
        EndpointContextElement endpointContextElement = (EndpointContextElement) coroutineContext.get(EndpointContextElement.INSTANCE);
        if (endpointContextElement != null) {
            return endpointContextElement.getEndpointIdentifier();
        }
        return null;
    }
}
