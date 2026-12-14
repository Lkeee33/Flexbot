package com.amazon.driversafety.rabbit.enforcement.service.ingestion;

import com.amazon.driversafety.safetyenforcement.event.DriverSafetyStoredEvent;
import com.amazon.rabbit.android.data.gateway.GatewayException;
import com.amazon.rabbit.android.data.gateway.NetworkFailureException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: PerpetuaRequestExecutor.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@¢\u0006\u0002\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/driversafety/rabbit/enforcement/service/ingestion/PerpetuaRequestExecutor;", "", "uploadEventToPerpetua", "", "event", "Lcom/amazon/driversafety/safetyenforcement/event/DriverSafetyStoredEvent;", "(Lcom/amazon/driversafety/safetyenforcement/event/DriverSafetyStoredEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "RabbitSafetyEnforcementIntegration-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PerpetuaRequestExecutor {
    Object uploadEventToPerpetua(DriverSafetyStoredEvent driverSafetyStoredEvent, Continuation<? super Unit> continuation) throws NetworkFailureException, GatewayException;
}
