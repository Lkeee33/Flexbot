package com.amazon.lastmile.mobile.services.rpc;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndpointContextElement.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/amazon/lastmile/mobile/services/rpc/EndpointContextElement;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "endpointIdentifier", "Ljava/util/UUID;", "Lcom/amazon/lastmile/mobile/network/EndpointIdentifier;", "<init>", "(Ljava/util/UUID;)V", "getEndpointIdentifier", "()Ljava/util/UUID;", "Key", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EndpointContextElement extends AbstractCoroutineContextElement {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final UUID endpointIdentifier;

    /* JADX INFO: renamed from: com.amazon.lastmile.mobile.services.rpc.EndpointContextElement$Key, reason: from kotlin metadata */
    /* JADX INFO: compiled from: EndpointContextElement.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/amazon/lastmile/mobile/services/rpc/EndpointContextElement$Key;", "Lkotlin/coroutines/CoroutineContext$Key;", "Lcom/amazon/lastmile/mobile/services/rpc/EndpointContextElement;", "<init>", "()V", "impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements CoroutineContext.Key<EndpointContextElement> {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EndpointContextElement(UUID endpointIdentifier) {
        super(INSTANCE);
        Intrinsics.checkNotNullParameter(endpointIdentifier, "endpointIdentifier");
        this.endpointIdentifier = endpointIdentifier;
    }

    public final UUID getEndpointIdentifier() {
        return this.endpointIdentifier;
    }
}
