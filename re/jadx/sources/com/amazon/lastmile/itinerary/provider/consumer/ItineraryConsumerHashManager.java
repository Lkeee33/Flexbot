package com.amazon.lastmile.itinerary.provider.consumer;

import com.amazon.lastmile.itinerary.provider.hash.ItineraryHash;
import com.amazon.mobile.attestation.AttestationMetricValue;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ItineraryConsumerHashManager.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0018\u00010\u0010j\u0004\u0018\u0001`\u0011H¦@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u0014R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0006¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/itinerary/provider/consumer/ItineraryConsumerHashManager;", "", "consumerItineraryHash", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/amazon/lastmile/itinerary/provider/hash/ItineraryHash;", "getConsumerItineraryHash", "()Lkotlinx/coroutines/flow/StateFlow;", "pendingAck", "", "getPendingAck", "sent", "", "itineraryHash", "(Lcom/amazon/lastmile/itinerary/provider/hash/ItineraryHash;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "received", "itineraryId", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AttestationMetricValue.FLOW_RESET, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "itinerary-provider-service-impl-provider.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ItineraryConsumerHashManager {
    StateFlow<ItineraryHash> getConsumerItineraryHash();

    StateFlow<Boolean> getPendingAck();

    Object received(UUID uuid, Continuation<? super Unit> continuation);

    Object reset(Continuation<? super Unit> continuation);

    Object sent(ItineraryHash itineraryHash, Continuation<? super Unit> continuation);
}
