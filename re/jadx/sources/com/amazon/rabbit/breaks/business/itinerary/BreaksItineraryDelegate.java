package com.amazon.rabbit.breaks.business.itinerary;

import com.amazon.rabbit.breaks.data.itinerary.BreakItineraryEnrichment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: BreaksItineraryDelegate.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/breaks/business/itinerary/BreaksItineraryDelegate;", "", "startBreakEvent", "", "breakEnrichment", "Lcom/amazon/rabbit/breaks/data/itinerary/BreakItineraryEnrichment;", "breakType", "", "(Lcom/amazon/rabbit/breaks/data/itinerary/BreakItineraryEnrichment;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "endBreakEvent", "(Lcom/amazon/rabbit/breaks/data/itinerary/BreakItineraryEnrichment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitBreaks-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BreaksItineraryDelegate {
    Object endBreakEvent(BreakItineraryEnrichment breakItineraryEnrichment, Continuation<? super Unit> continuation);

    Object startBreakEvent(BreakItineraryEnrichment breakItineraryEnrichment, int i2, Continuation<? super Unit> continuation);
}
