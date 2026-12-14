package com.amazon.lastmile.mobile.services.rpc;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceRegistryException.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\tB\u001d\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u0082\u0001\u0001\n¨\u0006\u000b"}, d2 = {"Lcom/amazon/lastmile/mobile/services/rpc/ServiceRegistryException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "NotFound", "Lcom/amazon/lastmile/mobile/services/rpc/ServiceRegistryException$NotFound;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class ServiceRegistryException extends Exception {

    /* JADX INFO: compiled from: ServiceRegistryException.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/amazon/lastmile/mobile/services/rpc/ServiceRegistryException$NotFound;", "Lcom/amazon/lastmile/mobile/services/rpc/ServiceRegistryException;", "endpointIdentifier", "Ljava/util/UUID;", "Lcom/amazon/lastmile/mobile/network/EndpointIdentifier;", "cause", "", "<init>", "(Ljava/util/UUID;Ljava/lang/Throwable;)V", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NotFound extends ServiceRegistryException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotFound(UUID endpointIdentifier, Throwable th) {
            super("Service layer not found for: " + endpointIdentifier, th, null);
            Intrinsics.checkNotNullParameter(endpointIdentifier, "endpointIdentifier");
        }

        public /* synthetic */ NotFound(UUID uuid, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(uuid, (i2 & 2) != 0 ? null : th);
        }
    }

    private ServiceRegistryException(String str, Throwable th) {
        super(str, th);
    }

    public /* synthetic */ ServiceRegistryException(String str, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : th, null);
    }

    public /* synthetic */ ServiceRegistryException(String str, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, th);
    }
}
