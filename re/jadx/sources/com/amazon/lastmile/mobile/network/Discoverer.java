package com.amazon.lastmile.mobile.network;

import androidx.exifinterface.media.ExifInterface;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Discoverer.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002JB\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\fH&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/network/Discoverer;", ExifInterface.GPS_DIRECTION_TRUE, "", "advertisements", "Lkotlinx/coroutines/flow/Flow;", "Lcom/amazon/lastmile/mobile/network/Advertisement;", "endpointIdentifier", "Ljava/util/UUID;", "Lcom/amazon/lastmile/mobile/network/EndpointIdentifier;", "secondaryIdentifier", "", "filter", "Lkotlin/Function1;", "", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface Discoverer<T> {

    /* JADX INFO: compiled from: Discoverer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Flow advertisements$default(Discoverer discoverer, UUID uuid, String str, Function1 function1, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: advertisements");
        }
        if ((i2 & 1) != 0) {
            uuid = null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        if ((i2 & 4) != 0) {
            function1 = new Discoverer$$ExternalSyntheticLambda0(0);
        }
        return discoverer.advertisements(uuid, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static boolean advertisements$lambda$0(Object obj) {
        return true;
    }

    Flow<Advertisement> advertisements(UUID endpointIdentifier, String secondaryIdentifier, Function1<? super T, Boolean> filter);
}
