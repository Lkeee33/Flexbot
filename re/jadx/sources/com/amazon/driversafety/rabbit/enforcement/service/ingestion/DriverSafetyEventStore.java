package com.amazon.driversafety.rabbit.enforcement.service.ingestion;

import com.amazon.driversafety.safetyenforcement.event.DriverSafetyStoredEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: DriverSafetyEventStore.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H¦@¢\u0006\u0002\u0010\tJ\u000e\u0010\u000b\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\u0005¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/service/ingestion/DriverSafetyEventStore;", "", "getEvents", "", "Lcom/amazon/driversafety/safetyenforcement/event/DriverSafetyStoredEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "store", "", "event", "(Lcom/amazon/driversafety/safetyenforcement/event/DriverSafetyStoredEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remove", "clearAll", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface DriverSafetyEventStore {
    Object clearAll(Continuation<? super Unit> continuation);

    Object getEvents(Continuation<? super List<DriverSafetyStoredEvent>> continuation);

    Object remove(DriverSafetyStoredEvent driverSafetyStoredEvent, Continuation<? super Unit> continuation);

    Object store(DriverSafetyStoredEvent driverSafetyStoredEvent, Continuation<? super Unit> continuation);
}
