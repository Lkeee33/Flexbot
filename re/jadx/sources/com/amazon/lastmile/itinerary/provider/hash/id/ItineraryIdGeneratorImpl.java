package com.amazon.lastmile.itinerary.provider.hash.id;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ItineraryIdGeneratorImpl.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/amazon/lastmile/itinerary/provider/hash/id/ItineraryIdGeneratorImpl;", "Lcom/amazon/lastmile/itinerary/provider/hash/id/ItineraryIdGenerator;", "<init>", "()V", "next", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "itinerary-provider-service-impl-provider.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ItineraryIdGeneratorImpl implements ItineraryIdGenerator {
    @Override // com.amazon.lastmile.itinerary.provider.hash.id.ItineraryIdGenerator
    public UUID next() {
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        return uuidRandomUUID;
    }
}
